package com.kingroad.brainui.pc.newenergy.client;

import com.alibaba.fastjson.JSONObject;
import com.dtflys.forest.annotation.BaseRequest;
import com.dtflys.forest.annotation.Body;
import com.dtflys.forest.annotation.Header;
import com.dtflys.forest.annotation.Post;

import java.util.Map;

/**
 * 新能源车接口
 *
 * @author xlb
 * @date 2023-03-06 09:10
 */
@BaseRequest(
        // 默认域名
        baseURL = "${trafficFlowUrl}",
        headers = {"Connection: close"}, contentType = "application/json")
public interface INewEnergyApi {

    /**
     * 出入口总流量及占比
     * @return json
     */
    @Post(url = "/flowStatis/green/flowTrend/get", connectTimeout = 8000, readTimeout = 8000)
    JSONObject getFlowAndRatio(@Header Map<String, String> header, @Body Map<String, Object> body);

    /**
     * 出入口总流量年度对比
     * @return json
     */
    @Post(url = "/flowStatis/green/yearComparison/get", connectTimeout = 8000, readTimeout = 8000)
    JSONObject getAnnualComparison(@Header Map<String, String> header, @Body Map<String, Object> body);

    /**
     * 新能源车区域排名-路段
     * @return json
     */
    @Post(url = "/flowStatis/green/sectionFlow/get", connectTimeout = 8000, readTimeout = 8000)
    JSONObject getRegionalRankingForSection(@Header Map<String, String> header, @Body Map<String, Object> body);

    /**
     * 新能源车区域排名-收费站
     * @return json
     */
    @Post(url = "/flowStatis/green/tollFlow/get", connectTimeout = 8000, readTimeout = 8000)
    JSONObject getRegionalRankingForToll(@Header Map<String, String> header, @Body Map<String, Object> body);

    /**
     * 新能源车区域排名-服务区
     * @return json
     */
    @Post(url = "/flowStatis/green/serviceflow/get", connectTimeout = 8000, readTimeout = 8000)
    JSONObject getRegionalRankingForService(@Header Map<String, String> header, @Body Map<String, Object> body);
}
