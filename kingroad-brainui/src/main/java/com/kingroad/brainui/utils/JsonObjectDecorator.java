package com.kingroad.brainui.utils;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.util.TypeUtils;
import com.google.common.collect.Lists;

import java.math.BigDecimal;
import java.util.Map;

public class JsonObjectDecorator {
    private JSONObject jsonObject;
    public void setJsonObject(JSONObject jsonObject){
        this.jsonObject = jsonObject;
    }

    public JsonObjectDecorator(JSONObject jsonObject){
        this.jsonObject = jsonObject;
    }

    public JSONArray getJSONArray(String key) {
        Map<String, Object> map = jsonObject.getInnerMap();
        Object value = map.get(key);
        if(value instanceof BigDecimal){
            BigDecimal castedValue = TypeUtils.castToBigDecimal(value);
            return new JSONArray(Lists.newArrayList(castedValue));
        }
        if(value instanceof Integer){
            Integer casedValue = TypeUtils.castToInt(value);
            return new JSONArray(Lists.newArrayList(casedValue));
        }
        return jsonObject.getJSONArray(key);
    }

    public JsonArrayDecorator getJSONArrayDecorator(String key){
        JSONArray jsonArray = this.getJSONArray(key);
        JsonArrayDecorator jsonArrayDecorator = new JsonArrayDecorator(jsonArray);
        return jsonArrayDecorator;
    }
}
