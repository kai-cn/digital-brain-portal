package com.kingroad.brainui.web.flow.client;

import com.alibaba.fastjson.JSONObject;
import com.dtflys.forest.annotation.Header;
import com.dtflys.forest.annotation.Headers;
import com.dtflys.forest.annotation.JSONBody;
import com.dtflys.forest.annotation.Post;

import java.util.Map;

public interface TrafficFlowService {

    /**
     * 获取出入口车流量信息(pc)
     *
     * @return
     */
    @Headers({ "Connection:close"})
    @Post(value = "${trafficFlowUrl}/app/V1/cross/resource/get",timeout = 30000)
    public JSONObject get(@Header Map<String, String> header, @JSONBody Map<String, Object> param);

    /**
     * 收费对比分析
     * @param header
     * @param param
     * @return
     */
    @Post(value = "${trafficFlowUrl}/flowStatis/flow/resource/get", timeout = 30000)
    JSONObject getFlow(@Header Map<String, String> header, @JSONBody Map<String, Object> param);

    /**
     * 流量对比分析
     * @param header
     * @param param
     * @return
     */
    @Post(value = "${trafficFlowUrl}/flowStatis/fee/resource/get",timeout = 30000)
    JSONObject getFee(@Header Map<String, String> header, @JSONBody Map<String, Object> param);

    /**
     * 获取日车流量信息(pc)
     *
     * @return
     */
    @Headers({ "Connection:close"})
    @Post(value = "${trafficFlowUrl}/flowStatis/flow/date/get", timeout = 30000)
    public JSONObject getDay(@Header Map<String, String> header, @JSONBody Map<String, Object> param);
}
