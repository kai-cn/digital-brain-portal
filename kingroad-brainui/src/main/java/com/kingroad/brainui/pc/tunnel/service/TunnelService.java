package com.kingroad.brainui.pc.tunnel.service;

import com.alibaba.fastjson.JSONObject;

public interface TunnelService {

    /**
     * 隧道设备在线率及数量
     * @return
     */
    JSONObject getDeviceOnlineData(String[] tunnelCodes);

}