package com.kingroad.brainui.tool.cache.converter.impl;

import org.springframework.stereotype.Component;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.tool.cache.converter.RedisCacheConverter;

@Component
public class RedisCacheConverterDouble implements RedisCacheConverter<Double> {

	@Override
	public Class<Double> getSupportClass() {
		return Double.class;
	}

	@Override
	public Double convertJsonFileld(JSONObject jsonObject, String key) {
		return jsonObject.getDouble(key);
	}

	@Override
	public Double convertArrayField(JSONArray jsonArray, int index) {
		return jsonArray.getDouble(index);
	}

}
