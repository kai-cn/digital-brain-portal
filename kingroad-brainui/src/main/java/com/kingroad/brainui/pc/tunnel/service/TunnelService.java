package com.kingroad.brainui.pc.tunnel.service;

import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.pc.tunnel.dto.CacheTunnelAlarm;
import com.kingroad.brainui.pc.tunnel.dto.CacheTunnelEquipFault;
import com.kingroad.brainui.pc.tunnel.dto.TunnelMapDto;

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
}