package com.kingroad.brainui.api.rescue.client;

import com.alibaba.fastjson.JSONObject;
import com.dtflys.forest.annotation.BaseRequest;
import com.dtflys.forest.annotation.Get;
import com.dtflys.forest.annotation.Header;
import com.dtflys.forest.annotation.Query;

/**
 * IQweatherApi Description
 *
 * @author Alec
 * @date 2025-05-26 15:46
 */
@BaseRequest(
        headers = {"Connection: close"},
        baseURL = "#{hf_weather.api_url}"
)
public interface IQweatherApi {

    /**
     * 获取天气实况
     * @param token token
     * @param location 经纬度，e.g."116.41,39.92"
     * @return json {"code":"200","updateTime":"2020-06-30T22:00+08:00","fxLink":"http://hfx.link/2ax1",
     *                  "now":{"obsTime":"2020-06-30T21:40+08:00","temp":"24","feelsLike":"26","icon":"101","text":"多云",
     *                          "wind360":"123","windDir":"东南风","windScale":"1","windSpeed":"3","humidity":"72",
     *                          "precip":"0.0","pressure":"1003","vis":"16","cloud":"10","dew":"21"},
     *                  "refer":{"sources":["QWeather","NMC","ECMWF"],"license":["QWeather Developers License"]}}
     *         now.obsTime 数据观测时间,now.temp 温度，默认单位：摄氏度,now.feelsLike 体感温度，默认单位：摄氏度,now.icon 天气状况的图标代码,
     *         now.text 天气状况的文字描述，包括阴晴雨雪等天气状态的描述,now.wind360 风向360角度,now.windDir 风向,now.windScale 风力等级,
     *         now.windSpeed 风速，公里/小时,now.humidity 相对湿度,now.precip 累计降水量,now.pressure 大气压强,
     *         now.vis 能见度，默认单位：公里,now.cloud 云量，百分比数值。可能为空,now.dew 露点温度。可能为空
     */
    @Get(url = "/v7/weather/now", connectTimeout = 30000)
    JSONObject getRealTimeWeather(@Header("Authorization") String token, @Query("location") String location);

    /**
     * 获取24小时逐小时天气预报
     * @param token token
     * @param location 经纬度，e.g."116.41,39.92"
     * @return json {"code": "200","updateTime": "2021-02-16T13:35+08:00","fxLink": "http://hfx.link/2ax1","hourly":
     *                  [{"fxTime": "2021-02-16T15:00+08:00","temp": "2","icon": "100","text": "晴","wind360": "335",
     *                      "windDir": "西北风","windScale": "3-4","windSpeed": "20","humidity": "11","pop": "0",
     *                      "precip": "0.0","pressure": "1025","cloud": "0","dew": "-25"},
     *                  {"fxTime": "2021-02-16T16:00+08:00","temp": "1","icon": "100","text": "晴","wind360": "339",
     *                      "windDir": "西北风","windScale": "3-4","windSpeed": "24","humidity": "11","pop": "0",
     *                      "precip": "0.0","pressure": "1025","cloud": "0","dew": "-26"}],
     *                  "refer": {"sources": ["QWeather", "NMC", "ECMWF"],"license": ["QWeather Developers License"]}}
     *         hourly[?].precip 当前小时累计降水量，默认单位：毫米
     */
    @Get(url = "/v7/weather/24h", connectTimeout = 30000)
    JSONObject getWeatherForecast(@Header("Authorization") String token, @Query("location") String location);

    /**
     * 获取未来7天天气预报
     * @param token token
     * @param location 经纬度，e.g."116.41,39.92"
     * @return json {"code": "200","updateTime": "2021-02-16T13:35+08:00","fxLink": "http://hfx.link/2ax1","hourly":
     *                  [{"fxTime": "2021-02-16T15:00+08:00","temp": "2","icon": "100","text": "晴","wind360": "335",
     *                      "windDir": "西北风","windScale": "3-4","windSpeed": "20","humidity": "11","pop": "0",
     *                      "precip": "0.0","pressure": "1025","cloud": "0","dew": "-25"},
     *                  {"fxTime": "2021-02-16T16:00+08:00","temp": "1","icon": "100","text": "晴","wind360": "339",
     *                      "windDir": "西北风","windScale": "3-4","windSpeed": "24","humidity": "11","pop": "0",
     *                      "precip": "0.0","pressure": "1025","cloud": "0","dew": "-26"}],
     *                  "refer": {"sources": ["QWeather", "NMC", "ECMWF"],"license": ["QWeather Developers License"]}}
     *         hourly[?].precip 当前小时累计降水量，默认单位：毫米
     */
    @Get(url = "/v7/weather/7d", connectTimeout = 30000)
    JSONObject getSevenDayWeather(@Header("Authorization") String token, @Query("location") String location);
}
