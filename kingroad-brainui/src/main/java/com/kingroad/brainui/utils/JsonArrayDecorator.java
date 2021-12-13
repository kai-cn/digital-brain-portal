package com.kingroad.brainui.utils;

import com.alibaba.fastjson.JSONArray;

import java.math.BigDecimal;

import static com.alibaba.fastjson.util.TypeUtils.castToBigDecimal;

public class JsonArrayDecorator {
    private JSONArray jsonArray;
    public JsonArrayDecorator(JSONArray jsonArray){
        this.jsonArray = jsonArray;
    }
    public void setJsonArray(JSONArray jsonArray){
        this.jsonArray = jsonArray;
    }
    public BigDecimal getBigDecimal(int index) {
        int size = jsonArray.size();
        if(index>=size){
            return BigDecimal.ZERO;
        }
        return jsonArray.getBigDecimal(index);
    }
}
