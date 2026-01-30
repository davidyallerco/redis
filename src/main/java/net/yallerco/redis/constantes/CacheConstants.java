package net.yallerco.redis.constantes;


public class CacheConstants {
	
  public static final String PAIS_CACHE_NAME = "pais"; //cache para agrupacion de pais
  public static final String PERSONA_CACHE_NAME = "persona"; // cache para agrupacion de persona
  public static final String SCHEDULED_RESET_CADA_NOCHE = "0 0 0 * * ?"; //cron expresion every day at 12AM
  public static final String SCHEDULED_RESET_CADA_MINUTO = "0 * * * * *"; //cron expresion cada minuto
  
}