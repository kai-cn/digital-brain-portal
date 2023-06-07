package com.kingroad.brainui.pc.bigScreen.controller;

import com.kingroad.brainui.pc.bigScreen.dto.ServiceAreaRevenueDto;
import com.kingroad.brainui.pc.bigScreen.service.ServiceCloudService;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaPopupVehicleDto;
import com.kingroad.brainui.resultutils.JsonResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Api(tags = "大屏服务云")
@RestController
@RequestMapping("bigScreen/service")
public class ServiceCloudController {

    @Autowired
    private ServiceCloudService serviceCloudService;

    @ApiOperation("服务区营收")
    @GetMapping("/serviceAreaRevenue")
    public JsonResult<ServiceAreaRevenueDto> getServiceAreaRevenue(){
        return JsonResult.ok(serviceCloudService.getServiceAreaRevenue());
    }

    @ApiOperation("两客一危车辆统计")
    @GetMapping("/serviceABVehicleCount")
    public JsonResult<ServiceAreaPopupVehicleDto> getServiceABVehicleCount(){
        return JsonResult.ok(serviceCloudService.getServiceABVehicleCount());
    }
}
