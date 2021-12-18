package com.kingroad.brainui.pc.servicearea.controller;

import com.kingroad.brainui.pc.servicearea.dto.*;
import com.kingroad.brainui.pc.servicearea.service.ServiceAreaService;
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
 * @date 2021/12/15
 */
@Slf4j
@RestController
@Api(tags = "服务区预警")
@RequestMapping("/pc/serviceArea")
public class ServiceAreaPcController {

    @Autowired
    private ServiceAreaService service;

    @GetMapping("getServiceAreaWarnList")
    @ApiOperation("首页_列表_服务区预警")
    public JsonResult<List<ServiceAreaWarnDto>> getServiceAreaWarnList(){
        return JsonResult.ok(service.getServiceAreaWarnList());
    }

    @GetMapping("getServiceAreaRevenueList")
    @ApiOperation("首页_列表_服务区营收")
    public JsonResult<List<ServiceAreaRevenueDto>> getServiceAreaRevenueList(){
        return JsonResult.ok(service.getServiceAreaRevenueList());
    }

    @GetMapping("getServiceAreaEvaluateList")
    @ApiOperation("首页_列表_服务区满意度及投诉")
    public JsonResult<List<ServiceAreaEvaluateDto>> getServiceAreaEvaluateList(){
        return JsonResult.ok(this.service.getServiceAreaEvaluateList());
    }

    @GetMapping("getServiceAreaVehicleList")
    @ApiOperation("首页_列表_两客一危")
    public JsonResult<List<ServiceAreaVehicleDto>> getServiceAreaVehicleList(){
        return JsonResult.ok(this.service.getServiceAreaVehicleList());
    }

    @GetMapping("rightBoard")
    @ApiOperation("首页_右侧信息板/大屏右侧_服务区")
    public JsonResult<ServiceAreaRightBoardDto> rightBoard(){
        return JsonResult.ok(this.service.rightBoard());
    }

}
