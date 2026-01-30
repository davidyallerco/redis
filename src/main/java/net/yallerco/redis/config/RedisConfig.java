package net.yallerco.redis.config;

import java.util.Map;

import org.redisson.Redisson;
import org.redisson.api.RedissonClient;
import org.redisson.config.Config;
import org.redisson.spring.cache.CacheConfig;
import org.redisson.spring.cache.RedissonSpringCacheManager;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

import lombok.extern.slf4j.Slf4j;
import net.yallerco.redis.constantes.CacheConstants;

@Configuration
@EnableCaching
@EnableScheduling
@Slf4j
public class RedisConfig {
	
	@Value(value = "${cache.redis.address}")
	private String serverAddress;
	
	@Value(value = "${cache.redis.password}")
	private String serverPassword;
	
	
	/*
     * Con esta configuracion cargamos el cliente de redis al contenedor de spring
     */
	
	@Bean
	public RedissonClient redissonClient() {
		var config = new Config();
		config.useSingleServer()// en un ambiente productivo usar: config.useClusterServers()
		.setAddress(serverAddress)
		.setPassword(serverPassword);
		return Redisson.create(config);
	}
	
    /*
    * Con esta configuracion podemos habilitar las anotaciones de spring cache @Cacheable
     */
	
	@Bean
	public CacheManager cacheManager(RedissonClient redissonClient) {
//		var config = new HashMap<String, String>();
//		return new RedissonSpringCacheManager(redissonClient, String.valueOf(config));
		var configs = Map.of(
                CacheConstants.PAIS_CACHE_NAME, new CacheConfig(),
              CacheConstants.PERSONA_CACHE_NAME, new CacheConfig()
        );
        return new RedissonSpringCacheManager(redissonClient, configs);
	}
	
	//Borra toda esta lista de caches, y todas las entradas
	//Especifica el momento a ejecutar
	//Ejecute en otro hilo
	@CacheEvict(cacheNames = {
		CacheConstants.PAIS_CACHE_NAME,	
		CacheConstants.PERSONA_CACHE_NAME	
	}, allEntries = true)
	@Scheduled(cron = CacheConstants.SCHEDULED_RESET_CADA_NOCHE)
	@Async
	public void deleteCache() {
		log.info("Clean cache");
	}

}
