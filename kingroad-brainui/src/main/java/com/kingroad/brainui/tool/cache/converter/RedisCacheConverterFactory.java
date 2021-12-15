package com.kingroad.brainui.tool.cache.converter;

import java.util.HashMap;
import java.util.Map;

import com.kingroad.brainui.tool.cache.util.GenericsUtils;
import com.kingroad.brainui.utils.SpringUtil;

public class RedisCacheConverterFactory {

	// 转换器缓存
	private static Map<Class<?>, RedisCacheConverter<?>> cache;

	// 初始化
	private static void init() {
		cache = new HashMap<>();
		for (RedisCacheConverter<?> converter : SpringUtil.getBeans(RedisCacheConverter.class).values()) {
			Class<?> clazz = GenericsUtils.getParameterizedType(converter.getClass(), RedisCacheConverter.class, "T");
			cache.put(clazz, converter);
		}
	}

	/**
	 * 获取数据转换器
	 * 
	 * @param clazz
	 * @return
	 */
	public static RedisCacheConverter<?> getConverter(Class<?> clazz) {

		if (cache == null) {
			init();
		}

		return cache.get(clazz);

	}

}
