package com.kingroad.brainui.tool.cache.util;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.exception.BusinessException;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.converter.RedisCacheConverter;
import com.kingroad.brainui.tool.cache.converter.RedisCacheConverterFactory;

public class RedisCacheConvertUtils {

	// 字段注解缓存
	private static Map<Field, RedisCacheField> fieldAnnoCache = new HashMap<>();

	public static <T> T getCache(String key, Class<T> clazz) {

		RedisCacheData anno = clazz.getAnnotation(RedisCacheData.class);
		if (anno == null) {
			throw new BusinessException("缓存转换失败：缓存类没有声明@RedisCacheData注解！");
		}

		return convertCacheObj(null, clazz);
	}

	// 转换缓存对象
	private static <T> T convertCacheObj(JSONObject jsonObject, Class<T> clazz) {
		// 反射获取对象实例
		T cacheObject = newInstance(clazz);
		// 获取缓存内的类字段定义
		List<Field> fileds = ReflectCacheUtils.getFileds(clazz);
		for (Field field : fileds) {
			// 遍历转换字段
			convertCacheField(jsonObject, field, cacheObject);
		}
		return cacheObject;
	}

	// 转换缓存字段
	private static void convertCacheField(JSONObject jsonObject, Field field, Object cacheObject) {

		// 获取缓存中的字段注解对象
		if (!fieldAnnoCache.containsKey(field)) {
			fieldAnnoCache.put(field, field.getAnnotation(RedisCacheField.class));
		}

		RedisCacheField anno = fieldAnnoCache.get(field);
		if (anno == null) {
			return;
		}

		// 根据注解中定义的字段类型处理数据
		try {
			switch (anno.type()) {
			case FIELD:
				// 将缓存属性转换为已定义的类型
				RedisCacheConverter<?> converter = RedisCacheConverterFactory.getConverter(field.getType());
				field.set(cacheObject, converter.convert(jsonObject, anno.value()));
				break;
			case OBJECT:
				// 将缓存属性转换为对象
				Object innerObject = convertCacheObj(jsonObject.getJSONObject(anno.value()), field.getType());
				field.set(cacheObject, innerObject);
				break;
			case LIST:
				// 将缓存属性转换为LIST
				JSONArray jsonArray = jsonObject.getJSONArray(anno.value());
				List<?> innerList = IntStream.range(0, jsonArray.size()).mapToObj(i -> jsonArray.getJSONObject(i))
						.map(jo -> convertCacheObj(jsonObject.getJSONObject(anno.value()), field.getType()))
						.collect(Collectors.toList());
				field.set(cacheObject, innerList);
				break;
			}
		} catch (IllegalArgumentException | IllegalAccessException e) {
			throw new BusinessException("缓存转换失败：", e);
		}

	}

	// 获取类实例
	private static <T> T newInstance(Class<T> clazz) {
		try {
			return clazz.newInstance();
		} catch (InstantiationException | IllegalAccessException e) {
			throw new BusinessException("缓存转换失败：对象实例获取失败！", e);
		}
	}

}
