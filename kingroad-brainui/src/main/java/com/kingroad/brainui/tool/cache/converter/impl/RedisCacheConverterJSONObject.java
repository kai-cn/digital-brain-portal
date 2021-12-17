package com.kingroad.brainui.tool.cache.converter.impl;

import org.springframework.stereotype.Component;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.tool.cache.converter.RedisCacheConverter;

@Component
public class RedisCacheConverterJSONObject implements RedisCacheConverter<JSONObject> {

	@Override
	public Class<JSONObject> getSupportClass() {
		return JSONObject.class;
	}

	@Override
	public JSONObject convertJsonFileld(JSONObject jsonObject, String key) {
		return jsonObject.getJSONObject(key);
	}

	@Override
	public JSONObject convertArrayField(JSONArray jsonArray, int index) {
		return jsonArray.getJSONObject(index);
	}

}
