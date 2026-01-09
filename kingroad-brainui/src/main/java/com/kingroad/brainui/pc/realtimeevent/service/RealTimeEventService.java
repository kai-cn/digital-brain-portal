package com.kingroad.brainui.pc.realtimeevent.service;

import com.alibaba.fastjson.JSONObject;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * @author zzj
 * @date 2023/9/18 15:47
 **/
public interface RealTimeEventService {

    /**
     * 事件列表
     * @return json
     */
    JSONObject getRealTimeEvent();

    /**
     * 从中台获取事件列表
     * @return json
     */
    JSONObject getRealTimeEventByMp();
    JSONObject getRealTimeEventByMp(JSONObject sectionJson);

    /**
     * 事件详情
     * @param id 事件id
     * @return json
     */
    JSONObject getRealTimeEventDetail(String id);
    JSONObject getRealTimeEventDetailByMp(String id);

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

    /**
     * 桩号计算经纬度
     * @param roadCode 路段编号
     * @param pile 桩号
     * @param direction 方向
     * @return json
     */
    JSONObject getPileToLonLat(String roadCode, String pile, String direction);

    /**
     * 根据经纬度获取附近事件
     * @param lat 纬度
     * @param lon 经度
     * @param distance 距离
     * @param type 事件类型;多个用“,”隔开
     * @return json
     */
    JSONObject getLocationEvent(BigDecimal lat, BigDecimal lon, BigDecimal distance, String type);

    /**
     * 获取收费站关闭状态
     * @return map name:rampType
     */
    Map<String, String> getCloseTollStatue();
}
