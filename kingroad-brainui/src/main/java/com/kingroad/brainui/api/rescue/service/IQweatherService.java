package com.kingroad.brainui.api.rescue.service;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

/**
 * IQweatherService Description
 *
 * @author Alec
 * @date 2025-12-08 10:06
 */
public interface IQweatherService {

    /**
     * 获取24小时天气预报
     * @param lonLat 经纬度
     * @return json对象
     */
    JSONObject getRealTimeWeather(String lonLat);

    /**
     * 获取七天天气预报
     * @param lonLat 经纬度
     * @return json对象
     */
    JSONArray getSevenDayWeather(String lonLat);

}
