package com.kingroad.brainui.tool.cache.converter.impl;

import org.springframework.stereotype.Component;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.tool.cache.converter.RedisCacheConverter;

@Component
public class RedisCacheConverterInteger implements RedisCacheConverter<Integer> {

	@Override
	public Class<Integer> getSupportClass() {
		return Integer.class;
	}

	@Override
	public Integer convertJsonFileld(JSONObject jsonObject, String key) {
		return jsonObject.getInteger(key);
	}

	@Override
	public Integer convertArrayField(JSONArray jsonArray, int index) {
		return jsonArray.getInteger(index);
	}

}
