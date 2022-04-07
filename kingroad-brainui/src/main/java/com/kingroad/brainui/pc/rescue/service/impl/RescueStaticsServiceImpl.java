package com.kingroad.brainui.pc.rescue.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.pc.rescue.dto.RescueStaticsDto;
import com.kingroad.brainui.pc.rescue.service.RescueStaticsService;
import com.kingroad.brainui.pc.trafficIncident.dto.TrafficIncidentDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author yf
 * @date 2022/4/6
 **/
@Slf4j
@Service
public class RescueStaticsServiceImpl implements RescueStaticsService {

    @Autowired
    private CacheUtil cache;


    @Override
    public RescueStaticsDto getRescueStatics() {
        JSONObject json = cache.getJsonByHash(ElectromechanicalConstant.CACHE_RESCUE_STATICS);
        RescueStaticsDto rescueStaticsDto = new RescueStaticsDto();
        if(null != json){
            rescueStaticsDto = JSONObject.parseObject(json.toJSONString(), RescueStaticsDto.class);
        }
        return rescueStaticsDto;
    }
}
