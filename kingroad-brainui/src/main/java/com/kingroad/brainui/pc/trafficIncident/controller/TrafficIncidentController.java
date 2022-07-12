package com.kingroad.brainui.pc.trafficIncident.controller;

import com.kingroad.brainui.pc.trafficIncident.dto.AccidentEventStaticsDto;
import com.kingroad.brainui.pc.trafficIncident.dto.TrafficIncidentInfoDto;
import com.kingroad.brainui.pc.trafficIncident.dto.TrafficIncidentListDto;
import com.kingroad.brainui.pc.trafficIncident.dto.TrafficIncidentParam;
import com.kingroad.brainui.pc.trafficIncident.service.TrafficIncidentService;
import com.kingroad.brainui.resultutils.JsonResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author yf
 * @date 2022/3/30
 **/
@Slf4j
@RestController
@Api(tags = "交通事件")
@RequestMapping("/pc/trafficIncident")
public class TrafficIncidentController {

    @Autowired
    private TrafficIncidentService service;

    @GetMapping("")
    @ApiOperation("智慧检测交通事件集合")
    public JsonResult<List<TrafficIncidentListDto>> getTrafficIncidentList(){
        return JsonResult.ok(this.service.getTrafficIncident());
    }


    @GetMapping("getTrafficIncident")
    @ApiOperation("单个智慧检测交通事件")
    public JsonResult<TrafficIncidentInfoDto> getTrafficIncident(@Validated TrafficIncidentParam param){
        TrafficIncidentInfoDto trafficIncident = this.service.getTrafficIncident(param);
        if(trafficIncident == null){
            return JsonResult.error("交通事件缓存已失效");
        }
        return JsonResult.ok(trafficIncident);
    }

    @GetMapping("getAccidentEventStatics")
    @ApiOperation("交通事故信息集合")
    public JsonResult<AccidentEventStaticsDto> getAccidentEventStatics(){
        return JsonResult.ok(this.service.getAccidentList());
    }
}
