package com.kingroad.brainui.phone.client;

import com.alibaba.fastjson.JSONObject;
import com.dtflys.forest.annotation.*;

import java.util.Map;

@BaseRequest(
        // 默认域名
        baseURL = "${trafficFlowUrl}",
        headers = {"Connection: close"}, contentType = "application/json")
public interface IGantryApi {

    /**
     * 管理中心门架误差率
     * @param header
     * @param param
     * @return
     */
    @Post(value = "${trafficFlowUrl}/app/V1/gantry/resource/get",timeout = 30000)
    public JSONObject get(@Header Map<String, String> header, @JSONBody Map<String, Object> param);
}
