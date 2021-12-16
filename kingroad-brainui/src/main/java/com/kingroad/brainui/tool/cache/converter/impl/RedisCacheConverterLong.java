package com.kingroad.brainui.tool.cache.converter.impl;

import org.springframework.stereotype.Component;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.tool.cache.converter.RedisCacheConverter;

@Component
public class RedisCacheConverterLong implements RedisCacheConverter<Long> {

	@Override
	public Class<Long> getSupportClass() {
		return Long.class;
	}

	@Override
	public Long convertJsonFileld(JSONObject jsonObject, String key) {
		return jsonObject.getLong(key);
	}

	@Override
	public Long convertArrayField(JSONArray jsonArray, int index) {
		return jsonArray.getLong(index);
	}

}
