package com.kingroad.brainui.pc.tunnel.client;

import com.alibaba.fastjson.JSONObject;
import com.dtflys.forest.annotation.BaseRequest;
import com.dtflys.forest.annotation.Body;
import com.dtflys.forest.annotation.Header;
import com.dtflys.forest.annotation.Post;

import java.util.Map;

/**
 * 隧道告警服务
 * @author Alec
 */
@BaseRequest(
        // 默认域名
        baseURL = "${tunnelAlarmUrl}",
        headers = {"Connection: close"}, contentType = "application/json")
public interface ITunnelAlarmApi {

    /**
     * 查询隧道设备在线率及数量
     * @return json
     */
    @Post(url = "/api/tunnelDynamic/getAlarmList", connectTimeout = 8000)
    JSONObject getAlarmList(@Header Map<String, String> header, @Body Map<String, Object> body);

    @Post(url = "/api/tunnelDynamic/alarmError", connectTimeout = 8000)
    JSONObject setAlarmError(@Header Map<String, String> header, @Body Map<String, Object> body);
}
