package com.kingroad.brainui.web.crosscache.client;

import com.alibaba.fastjson.JSONObject;
import com.dtflys.forest.annotation.*;
import com.kingroad.brainui.pc.monitor.dto.MonitorReportVo;

import java.util.Map;

/**
 * @author Alec
 */
public interface CrossEquipmentIpClient {
    @Headers({ "Connection:close"})
    @Post("${crossMonitorUrl}/api/common/crossEquipmentIp/state")
    JSONObject state(@JSONBody Map<String, Object> param);
    @Headers({ "Connection:close"})
    @Post("${crossMonitorUrl}/api/common/crossEquipmentIp/stateAndTakeInfo")
    JSONObject stateAndTakeInfo(@JSONBody Map<String, Object> param);

    @Post(url = "/api/serviceParking/getCarList", connectTimeout = 8000)
    JSONObject getParkingFlow(@Header Map<String, String> header, @Body Map<String, Object> body);

    /**
     * 值班查询
     * @param header head
     * @param param param
     * @return json
     */
    @Headers({ "Connection:close"})
    @Post("${crossMonitorUrl}/duty/getDutyList")
    JSONObject getDutyList(@Header Map<String, String> header, @JSONBody Map<String, Object> param);

    /*
     * 监控问题上报业务
     */

    /**
     *
     * @param vo
     * @return
     */
    @Headers({ "Connection:close"})
    @Post("${crossMonitorUrl}/monitorReport/save")
    JSONObject saveMonitorReport(@Body MonitorReportVo vo);

    /**
     *
     * @return
     */
    @Headers({ "Connection:close"})
    @Get("${crossMonitorUrl}/monitorReport/getAllList")
    JSONObject getAllMonitorReport();

    /**
     *
     * @param monitorCode
     * @return
     */
    @Headers({ "Connection:close"})
    @Get("${crossMonitorUrl}/monitorReport/getByCode")
    JSONObject getByCode(@Query("monitorCode")String monitorCode);

    /**
     * 冰雪预警填报
     * @param param json
     * @return json
     */
    @Headers({ "Connection:close"})
    @Post("${crossMonitorUrl}/emergency/snowrecord/saveorupdate")
    JSONObject saveIceDis(@JSONBody JSONObject param);
}
