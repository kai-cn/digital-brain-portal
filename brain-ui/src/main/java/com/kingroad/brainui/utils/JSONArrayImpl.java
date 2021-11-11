package com.kingroad.brainui.utils;

import java.util.List;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

public class JSONArrayImpl extends JSONArray {

	/**
	 * 
	 */
	private static final long serialVersionUID = 3015876856819583250L;

	public JSONArrayImpl() {
		super();
	}

	public JSONArrayImpl(int initialCapacity) {
		super(initialCapacity);
	}

	public JSONArrayImpl(List<Object> list) {
		super(list);
	}

	@Override
	public JSONObject getJSONObject(int index) {
		try {
			return new JSONObjectImpl(super.getJSONObject(index));
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
}
