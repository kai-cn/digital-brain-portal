package com.kingroad.brainui.api.rescue.client;

import com.alibaba.fastjson.JSONObject;
import com.dtflys.forest.annotation.*;

/**
 * IQqApi Description
 *
 * @author Alec
 * @date 2024-08-06 16:46
 */
@BaseRequest(
        headers = { "Connection: close" }
)
public interface IQqApi {

    /**
     * 根据经纬度获取最新小时实况天气_腾讯接口
     * @param timeStamp 时间戳
     * @param sign 签名
     * @param lat 纬度
     * @param lon 经度
     * @return json
     */
    @Post(url = "http://wx.weather.cn/weather/openv2/api/location/hoursk")
    JSONObject getWxWeather(@Header("TimeStamp")String timeStamp, @Header("Sign")String sign, @Header("AppKey")String appKey,
                            @Body("lat")String lat, @Body("lon")String lon);

    @Post(url = "http://wx.weather.cn/weather/openv2/api/location/hourRefine24h")
    JSONObject getDayWxWeather(@Header("TimeStamp")String timeStamp, @Header("Sign")String sign, @Header("AppKey")String appKey,
                            @Body("lat")String lat, @Body("lon")String lon);

    @Post(url = "http://wx.weather.cn/weather/openv2/api/location/sevenDayForecast")
    JSONObject getSevenDayWxWeather(@Header("TimeStamp")String timeStamp, @Header("Sign")String sign, @Header("AppKey")String appKey,
                               @Body("lat")String lat, @Body("lon")String lon);
}
