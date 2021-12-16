package com.kingroad.brainui.tool.cache.converter.impl;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.tool.cache.converter.RedisCacheConverter;

@Component
public class RedisCacheConverterBigDecimal implements RedisCacheConverter<BigDecimal> {

	@Override
	public Class<BigDecimal> getSupportClass() {
		return BigDecimal.class;
	}

	@Override
	public BigDecimal convertJsonFileld(JSONObject jsonObject, String key) {
		return jsonObject.getBigDecimal(key);
	}

	@Override
	public BigDecimal convertArrayField(JSONArray jsonArray, int index) {
		return jsonArray.getBigDecimal(index);
	}

}
