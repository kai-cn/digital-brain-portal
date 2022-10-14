package com.kingroad.brainui.pc.tunnel.client;

import com.alibaba.fastjson.JSONObject;
import com.dtflys.forest.annotation.*;

import java.util.Map;

/**
 * 隧道服务
 */
@BaseRequest(
        // 默认域名
        baseURL = "${tunnelUrl}",
        headers = {"Connection: close"}, contentType = "application/json")
public interface ITunnelApi {

    /**
     * 查询隧道设备在线率及数量
     * @return json
     */
    @Post(url = "/intelligentPlatform/apiDataService", connectTimeout = 8000)
    JSONObject getTunnelEquipStatus(@Header Map<String, String> header, @Body Map<String, Object> body);
}
