package com.kingroad.brainui.tool.cache.converter.impl;

import java.util.Date;

import org.springframework.stereotype.Component;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.tool.cache.converter.RedisCacheConverter;

@Component
public class RedisCacheConverterDate implements RedisCacheConverter<Date> {

	@Override
	public Class<Date> getSupportClass() {
		return Date.class;
	}

	@Override
	public Date convertJsonFileld(JSONObject jsonObject, String key) {
		return jsonObject.getDate(key);
	}

	@Override
	public Date convertArrayField(JSONArray jsonArray, int index) {
		return jsonArray.getDate(index);
	}

}
