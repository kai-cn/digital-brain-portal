package com.kingroad.brainui.pc.bridge.service;

import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.pc.bridge.dto.*;
import com.kingroad.brainui.pc.cacheentity.basics.CacheWeighPoint;

import java.util.List;

/**
 * IBridgeService Description
 *
 * @author 59986
 * @date 2022-08-29 10:27
 */
public interface IBridgeService {

    CacheWeighTrafficFlow getTrafficFlow(String bridgeCode);

    CacheWeighDataRatio getDataRatio(String bridgeCode);

    List<CacheWeighDataList> getDataList(String bridgeCode);

    JSONObject getDataList(String bridgeCode, String type);

    List<RealtimeMonitoringDto> getRealtimeMonitoring();

    WeighDto getWeigh();

    BridgeCount getBridgeCount();

    CacheBridgeTechnical getBridgeTechnical();

    List<CacheWeighPoint> getWeighPointList();

    List<RealtimeMonitoringDto> getRealtimeMonitoringNew();

    /**
     * 称重检测分页查询
     * @param bridgeCode 桥梁|省界 名称
     * @param type 类型1桥梁，2省界
     * @param checkTime 时间范围 2025-04-01 00:00:00~2025-04-25 23:59:59
     * @param limit 每页数量
     * @param offset 偏移数量
     * @return json
     */
    JSONObject getBorderWeightWithImages(String bridgeCode, String type, String checkTime, String checkTimeEnd, Integer limit, Integer offset);

}
