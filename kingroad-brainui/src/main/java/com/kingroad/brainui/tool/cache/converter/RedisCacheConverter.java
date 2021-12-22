package com.kingroad.brainui.tool.cache.converter;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

/**
 * Redis缓存转换器
 * 
 * @author waltfe
 *
 */
public interface RedisCacheConverter<T> {

	/**
	 * 获取支持的类型
	 * 
	 * @return
	 */
	public Class<T> getSupportClass();

	/**
	 * 数据JSON格式转换
	 * 
	 * @param jsonObject
	 * @param key
	 * @return
	 */
	public T convertJsonFileld(JSONObject jsonObject, String key);

	/**
	 * 转换数组数据
	 * 
	 * @param jsonArray
	 * @param index
	 * @return
	 */
	public T convertArrayField(JSONArray jsonArray, int index);

}
