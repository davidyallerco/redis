package net.yallerco.redis.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
//@PropertySource(value = "classpath:redis.properties")
@PropertySource(value = "classpath:redis.properties", ignoreResourceNotFound = true)
public class PropertiesConfig {

}
