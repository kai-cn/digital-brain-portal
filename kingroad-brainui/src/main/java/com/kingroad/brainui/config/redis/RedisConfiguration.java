package com.kingroad.brainui.config.redis;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;

@Configuration
public class RedisConfiguration {
	
	@Bean("resisTemplate")
	public RedisTemplate<String, Object> getRedisTemplate(RedisConnectionFactory redisConnectionFactory){
		RedisTemplate<String, Object> template = new RedisTemplate<>();
		template.setConnectionFactory(redisConnectionFactory);
		// 值采用json序列化
        // template.setValueSerializer(jacksonSeial);
		template.setValueSerializer(new GenericJackson2JsonRedisSerializer());
		//使用StringRedisSerializer来序列化和反序列化redis的key值
        template.setKeySerializer(new StringRedisSerializer());
        // 设置hash key 和value序列化模式
        template.setHashKeySerializer(new StringRedisSerializer());
        // template.setHashValueSerializer(jacksonSeial);
        template.setHashValueSerializer(new GenericJackson2JsonRedisSerializer());
        template.afterPropertiesSet();
//        template.preProcessConnection
		return template;
	}
	
	@Bean("cacheTemplate")
	public RedisTemplate<String, Object> getCacheTemplate(RedisConnectionFactory redisConnectionFactory){
		RedisTemplate<String, Object> template = new RedisTemplate<>();
		template.setConnectionFactory(redisConnectionFactory);
		// 值采用json序列化
		// template.setValueSerializer(jacksonSeial);
		template.setValueSerializer(new StringRedisSerializer());
		//使用StringRedisSerializer来序列化和反序列化redis的key值
		template.setKeySerializer(new StringRedisSerializer());
		// 设置hash key 和value序列化模式
		template.setHashKeySerializer(new StringRedisSerializer());
		// template.setHashValueSerializer(jacksonSeial);
		template.setHashValueSerializer(new StringRedisSerializer());
		template.afterPropertiesSet();
//        template.preProcessConnection
		return template;
	}
}
