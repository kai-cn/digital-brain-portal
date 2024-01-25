package com.kingroad.brainui.web.crosscache.client;

import com.alibaba.fastjson.JSONObject;
import com.dtflys.forest.annotation.*;

import java.util.Map;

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
}
