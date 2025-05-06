package com.kingroad.brainui.pc.realtimeevent.service;

import com.alibaba.fastjson.JSONObject;

/**
 * @author zzj
 * @className RealTimeEventService
 * @description
 * @date 2023/9/18 15:47
 **/
public interface RealTimeEventService {

    /**
     * 事件列表
     * @return json
     */
    JSONObject getRealTimeEvent();

    /**
     * 事件详情
     * @param id 事件id
     * @return json
     */
    JSONObject getRealTimeEventDetail(String id);

    /**
     * 天气详情
     * @param regionId 区域编号
     * @return json
     */
    JSONObject getWeatherDetail(String regionId);

    /**
     * 天气图表详情
     * @param regionId 区域编号
     * @return json
     */
    JSONObject getWeatherChartDetail(String regionId);

    /**
     * 事故视频
     * @return json
     */
    JSONObject getAccidentVideo();
}
