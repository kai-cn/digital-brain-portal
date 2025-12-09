package com.kingroad.brainui.api.rescue.service.impl;

import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.dtflys.forest.http.HttpStatus;
import com.kingroad.brainui.api.rescue.client.IQweatherApi;
import com.kingroad.brainui.api.rescue.service.IQweatherService;
import com.kingroad.brainui.utils.AesUtil;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * QweatherServiceImpl Description
 *
 * @author Alec
 * @date 2025-12-08 10:07
 */
@Service
public class QweatherServiceImpl implements IQweatherService {

    @Resource
    private AesUtil aesUtil;

    @Resource
    private IQweatherApi iQweatherApi;

    @Override
    public JSONObject getRealTimeWeather(String lonLat) {
        String weatherToken = getToken();

        JSONObject weatherForecast = iQweatherApi.getRealTimeWeather(weatherToken, lonLat);
        int codeInt = weatherForecast.getIntValue("code");
        if(HttpStatus.OK == codeInt) {
            return weatherForecast.getJSONObject("now");
        }
        return null;
    }

    @Override
    public JSONArray getSevenDayWeather(String lonLat) {
        String weatherToken = getToken();
        JSONObject sevenDayWeather = iQweatherApi.getSevenDayWeather(weatherToken, lonLat);
        int codeInt = sevenDayWeather.getIntValue("code");
        if(HttpStatus.OK == codeInt) {
            return sevenDayWeather.getJSONArray("daily");
        }
        return null;
    }

    private String getToken() {
        String weatherToken = aesUtil.getHfWeatherToken();
        for (int i = 0; i < 3; i++) {
            if(StrUtil.isBlank(weatherToken))
            {
                weatherToken = aesUtil.getHfWeatherToken();
            }else {
                break;
            }
        }
        return weatherToken;
    }
}
