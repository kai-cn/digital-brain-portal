package com.kingroad.brainui.web.crosscache.client;

import com.alibaba.fastjson.JSONObject;
import com.dtflys.forest.annotation.JSONBody;
import com.dtflys.forest.annotation.Post;

import java.util.Map;

public interface CrossEquipmentIpClient {
    @Post("${crossMonitorUrl}/api/common/crossEquipmentIp/state")
    JSONObject state(@JSONBody Map<String, Object> param);

    @Post("${crossMonitorUrl}/api/common/crossEquipmentIp/stateAndTakeInfo")
    JSONObject stateAndTakeInfo(@JSONBody Map<String, Object> param);
}
