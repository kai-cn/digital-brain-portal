package com.kingroad.brainui.tool.cache.converter.impl;

import org.springframework.stereotype.Component;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.tool.cache.converter.RedisCacheConverter;

@Component
public class RedisCacheConverterString implements RedisCacheConverter<String> {

	@Override
	public Class<String> getSupportClass() {
		return String.class;
	}

	@Override
	public String convertJsonFileld(JSONObject jsonObject, String key) {
		return jsonObject.getString(key);
	}

	@Override
	public String convertArrayField(JSONArray jsonArray, int index) {
		return jsonArray.getString(index);
	}

}
