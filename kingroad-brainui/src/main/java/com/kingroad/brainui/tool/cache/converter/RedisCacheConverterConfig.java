package com.kingroad.brainui.tool.cache.converter;

import java.math.BigDecimal;
import java.util.Date;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RedisCacheConverterConfig {

	@Bean
	public RedisCacheConverter<Boolean> redisCacheConverterBoolean() {
		return (jsonObject, key) -> jsonObject.getBoolean(key);
	}

	@Bean
	public RedisCacheConverter<String> redisCacheConverterString() {
		return (jsonObject, key) -> jsonObject.getString(key);
	}

	@Bean
	public RedisCacheConverter<Short> redisCacheConverterShort() {
		return (jsonObject, key) -> jsonObject.getShort(key);
	}

	@Bean
	public RedisCacheConverter<Integer> redisCacheConverterInteger() {
		return (jsonObject, key) -> jsonObject.getInteger(key);
	}

	@Bean
	public RedisCacheConverter<Long> redisCacheConverterLong() {
		return (jsonObject, key) -> jsonObject.getLong(key);
	}

	@Bean
	public RedisCacheConverter<Float> redisCacheConverterFloat() {
		return (jsonObject, key) -> jsonObject.getFloat(key);
	}

	@Bean
	public RedisCacheConverter<Double> redisCacheConverterDouble() {
		return (jsonObject, key) -> jsonObject.getDouble(key);
	}

	@Bean
	public RedisCacheConverter<BigDecimal> redisCacheConverterBigDecimal() {
		return (jsonObject, key) -> jsonObject.getBigDecimal(key);
	}

	@Bean
	public RedisCacheConverter<Date> redisCacheConverterDate() {
		return (jsonObject, key) -> jsonObject.getDate(key);
	}

}
