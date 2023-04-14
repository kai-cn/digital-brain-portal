package com.kingroad.brainui.pc.tunnel.service;

import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.pc.tunnel.dto.*;

import java.util.List;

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
     * @param key 选项卡key
     * @return
     */
    DynamicLoopDeviceDto getDynamicLoopDeviceInfo(String tunnelCode, String key);
}