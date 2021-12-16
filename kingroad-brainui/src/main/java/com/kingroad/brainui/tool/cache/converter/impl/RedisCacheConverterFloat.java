package com.kingroad.brainui.tool.cache.converter.impl;

import org.springframework.stereotype.Component;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.tool.cache.converter.RedisCacheConverter;

@Component
public class RedisCacheConverterFloat implements RedisCacheConverter<Float> {

	@Override
	public Class<Float> getSupportClass() {
		return Float.class;
	}

	@Override
	public Float convertJsonFileld(JSONObject jsonObject, String key) {
		return jsonObject.getFloat(key);
	}

	@Override
	public Float convertArrayField(JSONArray jsonArray, int index) {
		return jsonArray.getFloat(index);
	}

}
