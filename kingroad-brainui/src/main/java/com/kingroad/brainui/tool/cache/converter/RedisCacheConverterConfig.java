package com.kingroad.brainui.tool.cache.converter;

import java.math.BigDecimal;
import java.util.Date;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.alibaba.fastjson.JSONObject;

@Configuration
public class RedisCacheConverterConfig {

	@Bean
	public RedisCacheConverter<Boolean> redisCacheConverterBoolean() {
		return new RedisCacheConverter<Boolean>() {

			@Override
			public Class<Boolean> supportClass() {
				return Boolean.class;
			}

			@Override
			public Boolean convert(JSONObject jsonObject, String key) {
				return jsonObject.getBoolean(key);
			}
		};
	}

	@Bean
	public RedisCacheConverter<String> redisCacheConverterString() {
		return new RedisCacheConverter<String>() {

			@Override
			public Class<String> supportClass() {
				return String.class;
			}

			@Override
			public String convert(JSONObject jsonObject, String key) {
				return jsonObject.getString(key);
			}
		};
	}

	@Bean
	public RedisCacheConverter<Short> redisCacheConverterShort() {
		return new RedisCacheConverter<Short>() {

			@Override
			public Class<Short> supportClass() {
				return Short.class;
			}

			@Override
			public Short convert(JSONObject jsonObject, String key) {
				return jsonObject.getShort(key);
			}

		};
	}

	@Bean
	public RedisCacheConverter<Integer> redisCacheConverterInteger() {
		return new RedisCacheConverter<Integer>() {

			@Override
			public Class<Integer> supportClass() {
				return Integer.class;
			}

			@Override
			public Integer convert(JSONObject jsonObject, String key) {
				return jsonObject.getInteger(key);
			}

		};
	}

	@Bean
	public RedisCacheConverter<Long> redisCacheConverterLong() {
		return new RedisCacheConverter<Long>() {

			@Override
			public Class<Long> supportClass() {
				return Long.class;
			}

			@Override
			public Long convert(JSONObject jsonObject, String key) {
				return jsonObject.getLong(key);
			}
		};
	}

	@Bean
	public RedisCacheConverter<Float> redisCacheConverterFloat() {
		return new RedisCacheConverter<Float>() {

			@Override
			public Class<Float> supportClass() {
				return Float.class;
			}

			@Override
			public Float convert(JSONObject jsonObject, String key) {
				return jsonObject.getFloat(key);
			}
		};
	}

	@Bean
	public RedisCacheConverter<Double> redisCacheConverterDouble() {
		return new RedisCacheConverter<Double>() {

			@Override
			public Class<Double> supportClass() {
				return Double.class;
			}

			@Override
			public Double convert(JSONObject jsonObject, String key) {
				return jsonObject.getDouble(key);
			}
		};
	}

	@Bean
	public RedisCacheConverter<BigDecimal> redisCacheConverterBigDecimal() {
		return new RedisCacheConverter<BigDecimal>() {

			@Override
			public Class<BigDecimal> supportClass() {
				return BigDecimal.class;
			}

			@Override
			public BigDecimal convert(JSONObject jsonObject, String key) {
				return jsonObject.getBigDecimal(key);
			}

		};
	}

	@Bean
	public RedisCacheConverter<Date> redisCacheConverterDate() {
		return new RedisCacheConverter<Date>() {

			@Override
			public Class<Date> supportClass() {
				return Date.class;
			}

			@Override
			public Date convert(JSONObject jsonObject, String key) {
				return jsonObject.getDate(key);
			}
		};
	}

}
