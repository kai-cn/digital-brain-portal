package com.kingroad.brainui.pc.realTimeEvent.service;

import com.alibaba.fastjson.JSONObject;

/**
 * @author zzj
 * @className RealTimeEventService
 * @description
 * @date 2023/9/18 15:47
 **/
public interface RealTimeEventService {

    public JSONObject getRealTimeEvent();

    public JSONObject getRealTimeEventDetail();
}
