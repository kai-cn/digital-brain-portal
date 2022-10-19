package com.kingroad.brainui.pc.rescue.controller;

import com.kingroad.brainui.pc.rescue.dto.RescueStaticsDto;
import com.kingroad.brainui.pc.rescue.service.RescueStaticsService;
import com.kingroad.brainui.pc.trafficIncident.dto.TrafficIncidentListDto;
import com.kingroad.brainui.resultutils.JsonResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author yf
 * @date 2022/4/6
 **/
@Slf4j
@Api(tags = "大屏事故救援统计")
@RestController
@RequestMapping("bigScreen/rescue")
public class RescueStaticsController {

    @Autowired
    private RescueStaticsService service;

    @Deprecated
    @GetMapping("statics")
    @ApiOperation("故救援统计（已废弃）")
    public JsonResult<RescueStaticsDto> getRescueStatics(){
        return JsonResult.ok(this.service.getRescueStatics());
    }

}
