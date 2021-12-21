package com.kingroad.brainui.utils;

import java.math.BigDecimal;
import java.util.Date;
import java.util.Map;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

public class JSONObjectImpl extends JSONObject {

	/**
	 * 
	 */
	private static final long serialVersionUID = -8286971732394322544L;
	
	

	public JSONObjectImpl() {
		super();
	}

	public JSONObjectImpl(boolean ordered) {
		super(ordered);
	}

	public JSONObjectImpl(int initialCapacity, boolean ordered) {
		super(initialCapacity, ordered);
	}

	public JSONObjectImpl(int initialCapacity) {
		super(initialCapacity);
	}

	public JSONObjectImpl(Map<String, Object> map) {
		super(map);
	}

	public String getString(String key) {
		try {
			return super.getString(key);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	public BigDecimal getBigDecimal(String key) {
		try {
			return super.getBigDecimal(key);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	public Date getDate(String key) {
		try {
		 return super.getDate(key);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	public JSONArray getJSONArray(String key) {
		try {
			JSONArrayImpl result = new JSONArrayImpl();
			JSONArray jsonArray = super.getJSONArray(key);
			if(jsonArray != null) {
				result.addAll(jsonArray);
			}
			return result;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	public static JSONObject parseObject(String text) {
		try {
			return new JSONObjectImpl(JSON.parseObject(text));
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public <T> T getObject(String key, Class<T> clazz) {
		try {
			return JSON.parseObject(getString(key), clazz);
		} catch (Exception e) {
			return null;
		}
	}
}
