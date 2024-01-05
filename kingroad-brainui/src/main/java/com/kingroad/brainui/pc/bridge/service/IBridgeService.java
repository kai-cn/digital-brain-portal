package com.kingroad.brainui.pc.bridge.service;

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

    List<RealtimeMonitoringDto> getRealtimeMonitoring();

    WeighDto getWeigh();

    BridgeCount getBridgeCount();

    CacheBridgeTechnical getBridgeTechnical();

    List<CacheWeighPoint> getWeighPointList();

    List<RealtimeMonitoringDto> getRealtimeMonitoringNew();
}
