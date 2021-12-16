package com.kingroad.brainui.tool.cache.converter.impl;

import org.springframework.stereotype.Component;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.tool.cache.converter.RedisCacheConverter;

@Component
public class RedisCacheConverterBoolean implements RedisCacheConverter<Boolean> {

	@Override
	public Class<Boolean> getSupportClass() {
		return Boolean.class;
	}

	@Override
	public Boolean convertJsonFileld(JSONObject jsonObject, String key) {
		return jsonObject.getBoolean(key);
	}

	@Override
	public Boolean convertArrayField(JSONArray jsonArray, int index) {
		return jsonArray.getBoolean(index);
	}

}
