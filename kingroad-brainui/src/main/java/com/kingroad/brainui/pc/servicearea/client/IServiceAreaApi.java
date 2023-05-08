package com.kingroad.brainui.pc.servicearea.client;

import com.alibaba.fastjson.JSONObject;
import com.dtflys.forest.annotation.BaseRequest;
import com.dtflys.forest.annotation.Body;
import com.dtflys.forest.annotation.Header;
import com.dtflys.forest.annotation.Post;

import java.util.Map;

@BaseRequest(
        // 默认域名
        baseURL = "${serviceAreaFlowUrl}",
        headers = {"Connection: close"}, contentType = "application/json")
public interface IServiceAreaApi {

    /**
     * 查询服务区非正常卡口车辆
     * @return json
     */
    @Post(url = "/api/serviceParking/getCarList", connectTimeout = 8000)
    JSONObject getParkingFlow(@Header Map<String, String> header, @Body Map<String, Object> body);
}
