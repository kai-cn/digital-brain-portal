package com.kingroad.brainui.pc.tunnel.service;

import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.pc.tunnel.dto.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.Map;

public interface TunnelService {

    /**
     * 隧道设备在线率及数量
     * @return
     */
    JSONObject getDeviceOnlineData();

    /**
     * 隧道展示列表
     * @return
     */
    TunnelMapDto getTunnelList();

    /**
     * 隧道实时报警
     * @return
     */
    List<CacheTunnelAlarm> getTunnelAlarms();

    /**
     * 隧道故障信息
     * @return
     */
    List<CacheTunnelEquipFault> getTunnelEquipFaults();

    /**
     * 动环隧道展示列表
     * @return
     */
    TunnelMapDto getDynamicTunnelList();

    /**
     * 动环隧道弹窗 -- 隧道详情
     * @param tunnelCode 隧道编码
     * @return
     */
    DynamicLoopTunnelInfoDto getDynamicTunnelInfo(String tunnelCode);

    /**
     * 动环隧道弹窗 -- 设备信息
     * @param tunnelCode 隧道编码
     * @return
     */
    List<DynamicLoopDeviceDto> getDynamicLoopDeviceInfo(String tunnelCode);

    /**
     * 动环隧道报警图表
     */
    Map<String, List<Map>> getAlarmChart(String isError);

    /**
     * 导出动环隧道报警 excel
     */
    void exportAlarmChart(HttpServletResponse response, String isError);

    /**
     * 更新误报状态
     * @param id
     * @return
     */
    JSONObject updateIsError(String id);

    /**
     * 获取隧道事件监测
     * @param tunnelCode 隧道编码
     * @return 事件列表
     */
    List<Map> getEvents(String tunnelCode);

    List<?> getEventsMap();
}