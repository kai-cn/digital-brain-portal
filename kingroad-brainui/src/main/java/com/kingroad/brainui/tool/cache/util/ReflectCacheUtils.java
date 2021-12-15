package com.kingroad.brainui.tool.cache.util;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 反射缓存工具类
 * 
 * @author waltfe
 *
 */
public class ReflectCacheUtils {

	// 字段缓存
	private static Map<Class<?>, List<Field>> cache = new HashMap<>();

	/**
	 * 获取已开启访问权限的字段列表
	 * 
	 * @param obj
	 * @return
	 */
	public static List<Field> getFileds(Object obj) {
		return getFileds(obj.getClass());
	}
	
	/**
	 * 获取已开启访问权限的字段列表
	 * 
	 * @param obj
	 * @return
	 */
	public static synchronized List<Field> getFileds(Class<?> clazz) {
		
		// 查询缓存尝试获取结果集
		List<Field> list = cache.get(clazz);
		if (list != null) {
			return list;
		}

		// 反射获取结果集并存入缓存
		list = new ArrayList<>();
		cache.put(clazz, list);
		do {
			list.addAll(Arrays.asList(clazz.getDeclaredFields()));
			clazz = clazz.getSuperclass();
		} while (clazz != null);

		// 开启暴力反射
		list.forEach(field -> field.setAccessible(true));

		return list;
		
	}

}
