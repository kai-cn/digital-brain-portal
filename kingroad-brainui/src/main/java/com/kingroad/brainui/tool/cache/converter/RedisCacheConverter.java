package com.kingroad.brainui.tool.cache.converter;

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
	 * @return
	 */
	public Class<T> supportClass();

	/**
	 * 数据格式转换
	 * 
	 * @param jsonObject
	 * @param key
	 * @return
	 */
	public T convert(JSONObject jsonObject, String key);

}
