package com.kingroad.brainui.tool.cache.util;

import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.apache.commons.lang3.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.alibaba.druid.util.StringUtils;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.exception.BusinessException;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.converter.RedisCacheConverter;
import com.kingroad.brainui.tool.cache.converter.RedisCacheConverterFactory;

@Component
public class RedisCacheConvertUtils {

	// Redis缓存工具类
	private static CacheUtil cacheUtil;
	// 字段注解缓存
	private static Map<Field, RedisCacheField> fieldAnnoCache = new HashMap<>();
	// CODE后缀
	private static final ThreadLocal<String> SUFFIX = new ThreadLocal<>();

	/**
	 * 调用缓存并添加后缀
	 * 
	 * @param <R>
	 * @param supplier
	 * @param suffix
	 * @return
	 */
	public static <R> R getCacheWithSuffix(Supplier<R> supplier, String suffix) {
		try {
			SUFFIX.set(suffix);
			return supplier.get();
		} finally {
			SUFFIX.remove();
		}
	}

	/**
	 * 获取主缓存对象
	 * 
	 * @param <T>
	 * @param clazz
	 * @return
	 */
	public static <T> T getCache(Class<T> clazz) {
		return convertCacheObj(cacheUtil.getJsonByHash(getCacheDataCode(clazz)), clazz);
	}

	/**
	 * 获取主缓存Map对象
	 * 
	 * @param <T>
	 * @param clazz
	 * @return
	 */
	public static <T> Map<String, T> getCacheToMap(Class<T> clazz) {
		JSONObject jsonByHash = cacheUtil.getJsonByHash(getCacheDataCode(clazz));
		if (jsonByHash == null) {
			return Collections.emptyMap();
		}
		Set<String> keySet = jsonByHash.keySet();
		Map<String, T> resultMap = new HashMap<String, T>();
		for (String key : keySet) {
			resultMap.put(key, convertCacheObj(jsonByHash.getJSONObject(key), clazz));
		}
		return resultMap;
	}

	/**
	 * 获取主缓存MapList对象
	 * 
	 * @param <T>
	 * @param clazz
	 * @return
	 */
	public static <T> Map<String, List<T>> getCacheListToMap(Class<T> clazz) {
		JSONObject jsonByHash = cacheUtil.getJsonByHash(getCacheDataCode(clazz));
		if (jsonByHash == null) {
			return Collections.emptyMap();
		}
		Set<String> keySet = jsonByHash.keySet();
		Map<String, List<T>> resultMap = new HashMap<>();
		for (String key : keySet) {
			JSONArray jsonArray = jsonByHash.getJSONArray(key);
			List<T> list = IntStream.range(0, jsonArray.size())
					.mapToObj(i -> convertCacheObj(jsonArray.getJSONObject(i), clazz)).collect(Collectors.toList());
			resultMap.put(key, list);
		}
		return resultMap;
	}

	/**
	 * 通过key获取缓存对象
	 * 
	 * @param <T>
	 * @param key
	 * @param clazz
	 * @return
	 */
	public static <T> T getCacheByKey(String key, Class<T> clazz) {
		return convertCacheObj(cacheUtil.getJsonByHashCache(getCacheDataCode(clazz), key), clazz);
	}

	/**
	 * 通过key获取缓存对象集合
	 * 
	 * @param <T>
	 * @param key
	 * @param clazz
	 * @return
	 */
	public static <T> List<T> getCacheListByKey(String key, Class<T> clazz) {
		JSONArray jsonArray = cacheUtil.getJsonArrByHashCache(getCacheDataCode(clazz), key);
		if (jsonArray == null) {
			return Collections.emptyList();
		}
		return IntStream.range(0, jsonArray.size()).mapToObj(i -> convertCacheObj(jsonArray.getJSONObject(i), clazz))
				.collect(Collectors.toList());
	}

	/**
	 * 获取缓存的JsonObject对象
	 * 
	 * @param hashKey
	 * @return
	 */
	public static JSONObject getCacheJsonObject(String hashKey) {
		return cacheUtil.getJsonByHash(hashKey);
	}

	// 转换缓存对象
	private static <T> T convertCacheObj(JSONObject jsonObject, Class<T> clazz) {
		// 反射获取对象实例
		T cacheObject = newInstance(clazz);
		if (jsonObject == null) {
			return cacheObject;
		}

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

		String annoValue = StringUtils.isEmpty(anno.value()) ? field.getName() : anno.value();

		// 根据注解中定义的字段类型处理数据
		try {
			switch (anno.type()) {
			case FIELD:
				// 将缓存属性转换为已定义的类型
				RedisCacheConverter<?> converter = RedisCacheConverterFactory.getConverter(field.getType());
				if (converter == null) {
					throw new BusinessException("缓存转换失败：不支持的数据类型 " + field.getType());
				}
				Object val = ObjectUtils.defaultIfNull(converter.convertJsonFileld(jsonObject, annoValue),
						field.get(cacheObject));
				field.set(cacheObject, val);
				break;
			case OBJECT:
				// 将缓存属性转换为对象
				Object innerObject = convertCacheObj(jsonObject.getJSONObject(annoValue), field.getType());
				field.set(cacheObject, innerObject);
				break;
			case LIST:
				// 将缓存属性转换为LIST
				JSONArray jsonArray = jsonObject.getJSONArray(annoValue);
				List<?> innerList = null;
				if(null != jsonArray)
				{
					Class<?> listInnerClass = getListInnerClass(field);
					RedisCacheConverter<?> innerClassConverter = RedisCacheConverterFactory.getConverter(listInnerClass);
					if (innerClassConverter != null) {
						innerList = IntStream.range(0, jsonArray.size())
								.mapToObj(i -> innerClassConverter.convertArrayField(jsonArray, i))
								.collect(Collectors.toList());
					} else {
						innerList = IntStream.range(0, jsonArray.size()).mapToObj(i -> jsonArray.getJSONObject(i))
								.map(jo -> convertCacheObj(jo, listInnerClass)).collect(Collectors.toList());
					}
				}
				field.set(cacheObject, innerList);
				break;
			}
		} catch (IllegalArgumentException | IllegalAccessException e) {
			throw new BusinessException("缓存转换失败：", e);
		}

	}

	/**
	 * 获取值为list的缓存
	 *
	 * @param clazz 类
	 * @return list
	 */
	public static <T> List<T> getJsonByListCache(Class<T> clazz) {
		JSONArray jsonArray = cacheUtil.getJsonByListCache(getCacheDataCode(clazz));
		if (jsonArray == null) {
			return Collections.emptyList();
		}
		return IntStream.range(0, jsonArray.size()).mapToObj(i -> convertCacheObj(jsonArray.getJSONObject(i), clazz))
				.collect(Collectors.toList());
	}

	@Autowired
	public void setCacheUtil(CacheUtil cacheUtil) {
		RedisCacheConvertUtils.cacheUtil = cacheUtil;
	}

	// 获取Redis缓存对象code申明注解
	private static String getCacheDataCode(Class<?> clazz) {

		RedisCacheData anno = clazz.getAnnotation(RedisCacheData.class);
		if (anno == null) {
			throw new BusinessException("缓存转换失败：缓存类没有声明@RedisCacheData注解！");
		}

		// 获取设置的code后缀
		String suffix = SUFFIX.get();
		String code = anno.value();
		return suffix == null ? code : code + suffix;

	}

	// 获取类实例
	private static <T> T newInstance(Class<T> clazz) {
		try {
			return clazz.newInstance();
		} catch (InstantiationException | IllegalAccessException e) {
			throw new BusinessException("缓存转换失败：对象实例获取失败！", e);
		}
	}

	// 获取List集合的泛型class
	private static Class<?> getListInnerClass(Field field) {
		return (Class<?>) ((ParameterizedType) field.getGenericType()).getActualTypeArguments()[0];
	}

}
