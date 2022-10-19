package com.kingroad.brainui.pc.servicearea.controller;


import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaPopupVehicleDto;
import com.kingroad.brainui.pc.servicearea.service.ServiceAreaBigScreenService;
import com.kingroad.brainui.resultutils.JsonResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author yf
 * @date 2021/12/15
 */
@Slf4j
@RestController
@Api(tags = "服务区预警")
@RequestMapping("/pc/serviceAreaBigScreen")
public class ServiceAreaPcBigScreenController {

    @Autowired
    private ServiceAreaBigScreenService service;

    @Deprecated
    @GetMapping("getBigScreenVehicle")
    @ApiOperation("大屏_两客一危（已废弃）")
    public JsonResult<ServiceAreaPopupVehicleDto> getBigScreenVehicle(){
        return JsonResult.ok(this.service.getBigScreenVehicle());
    }
}
