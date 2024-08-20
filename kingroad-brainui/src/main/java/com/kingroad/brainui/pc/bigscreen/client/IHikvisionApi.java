package com.kingroad.brainui.pc.bigscreen.client;

import com.alibaba.fastjson.JSONObject;
import com.dtflys.forest.annotation.*;

import java.util.Map;

/**
 * IHikvisionApi Description
 *
 * @author Alec
 * @date 2024-08-19 16:26
 */
@BaseRequest(baseURL = "${hikvisionUrl}", headers = {"Connection: close"}, contentType = "application/json")
public interface IHikvisionApi {

    /**
     * 监控在线率列表明细
     * @param header header
     * @param body body
     * @return json
     */
    @Post(url = "/api/monitor/getOnlineRateList", connectTimeout = 30000)
    JSONObject getInfoList(@Header Map<String, String> header, @JSONBody JSONObject body);

    /**
     * 监控在线率下拉列表
     * @param header header
     * @param body body
     * @return json
     */
    @Post(url = "/api/monitor/getSelectList", connectTimeout = 8000)
    JSONObject getDropdownList(@Header Map<String, String> header, @JSONBody JSONObject body);

}
