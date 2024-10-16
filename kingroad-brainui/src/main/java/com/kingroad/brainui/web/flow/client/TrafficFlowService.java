package com.kingroad.brainui.web.flow.client;

import com.alibaba.fastjson.JSONObject;
import com.dtflys.forest.annotation.*;

import java.util.Map;

public interface TrafficFlowService {

    /**
     * 车流偏差分析(总流量/省界/收费站/门架)
     *
     * @return
     */
    @Headers({ "Connection:close"})
    @Post(value = "${trafficFlowUrl}/app/V1/cross/resource/get",timeout = 30000)
    public JSONObject get(@Header Map<String, String> header, @JSONBody Map<String, Object> param);

    /**
     * 车流偏差分析 - 车辆详情
     *
     * @return
     */
    @Headers({ "Connection:close"})
    @Post(value = "${trafficFlowUrl}/app/V1/cross/detail/get",timeout = 30000)
    public JSONObject getDetail(@Header Map<String, String> header, @JSONBody Map<String, Object> param);

    /**
     * 获取管理中心-收费站/门架异常数
     *
     * @return
     */
    @Headers({ "Connection:close"})
    @Post(value = "${trafficFlowUrl}/app/V1/org/statistics/get",timeout = 30000)
    public JSONObject getOrg(@Header Map<String, String> header, @JSONBody Map<String, Object> param);

    /**
     * 收费对比分析
     * @param header
     * @param param
     * @return
     */
    @Headers({ "Connection:close"})
    @Post(value = "${trafficFlowUrl}/flowStatis/flow/resource/get", timeout = 30000)
    JSONObject getFlow(@Header Map<String, String> header, @JSONBody Map<String, Object> param);

    /**
     * 流量对比分析
     * @param header
     * @param param
     * @return
     */
    @Headers({ "Connection:close"})
    @Post(value = "${trafficFlowUrl}/flowStatis/fee/resource/get",timeout = 30000)
    JSONObject getFee(@Header Map<String, String> header, @JSONBody Map<String, Object> param);

    /**
     * 获取日车流量信息(pc)
     *
     * @return
     */
    @Headers({ "Connection:close"})
    @Post(value = "${trafficFlowUrl}/flowStatis/flow/date/get", timeout = 30000)
    JSONObject getDay(@Header Map<String, String> header, @JSONBody Map<String, Object> param);

    /**
     * 获取历史月车流量信息(pc)
     *
     * @return
     */
    @Headers({ "Connection:close"})
    @Post(value = "${trafficFlowUrl}/flowStatis/flow/all/get", timeout = 30000)
    JSONObject getHistoryMonth(@Header Map<String, String> header, @JSONBody Map<String, Object> param);

    /**
     * 获取简报数据
     * @param orgCode 机构编码
     * @param time 日期yyyy-MM-dd
     * @return json
     */
    @Headers({ "Connection:close"})
    @Post(value = "${trafficFlowUrl}/last-bulletin/post_last_bulletin", timeout = 30000)
    JSONObject getBulletin(@Query("orgCode")String orgCode, @Query("startTime")String time, @Query("endTime")String timeEnd);

    /**
     * 获取简报数据 -- 大脑、联网收费
     * @return json
     */
    @Headers({ "Connection:close"})
    @Post(value = "${trafficFlowUrl}/flowStatis/cache/bulletin/get", timeout = 30000)
    JSONObject getBulletinNew(@Header Map<String, String> header, @JSONBody Map<String, Object> param);

    /**
     * 通行费数据获取
     *
     * @return
     */
    @Headers({ "Connection:close"})
    @Post(value = "${trafficFlowUrl}/flowStatis/fee/obtain/get", timeout = 30000)
    JSONObject getFeeList(@Header Map<String, String> header, @JSONBody Map<String, Object> param);

    /**
     * 治超收费站列表
     *
     * @return
     */
    @Headers({ "Connection:close"})
    @Post(value = "http://172.30.4.57:8081/api/superRobot/getTollList", timeout = 30000)
    JSONObject getTollList(@Header Map<String, String> header, @JSONBody Map<String, Object> param);

    /**
     * 治超车辆列表
     *
     * @return
     */
    @Headers({ "Connection:close"})
    @Post(value = "http://172.30.4.57:8081/api/superRobot/getVehicleList", timeout = 30000)
    JSONObject getVehicleList(@Header Map<String, String> header, @JSONBody("tollCode")String tollCode);

    /**
     * 治超车辆详情
     *
     * @return
     */
    @Headers({ "Connection:close"})
    @Post(value = "http://172.30.4.57:8081/api/superRobot/getVehicleInfo", timeout = 30000)
    JSONObject getVehicleInfo(@Header Map<String, String> header, @JSONBody("id")String id);
}
