package com.kingroad.brainui.tool.cache.converter.impl;

import org.springframework.stereotype.Component;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.tool.cache.converter.RedisCacheConverter;

@Component
public class RedisCacheConverterShort implements RedisCacheConverter<Short> {

	@Override
	public Class<Short> getSupportClass() {
		return Short.class;
	}

	@Override
	public Short convertJsonFileld(JSONObject jsonObject, String key) {
		return jsonObject.getShort(key);
	}

	@Override
	public Short convertArrayField(JSONArray jsonArray, int index) {
		return jsonArray.getShort(index);
	}

}
