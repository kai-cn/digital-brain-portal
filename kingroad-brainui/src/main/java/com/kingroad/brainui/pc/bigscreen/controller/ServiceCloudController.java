package com.kingroad.brainui.pc.bigscreen.controller;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.pc.bigscreen.dto.PositionLocationDto;
import com.kingroad.brainui.pc.bigscreen.dto.ServiceAreaRevenueDto;
import com.kingroad.brainui.pc.bigscreen.service.ServiceCloudService;
import com.kingroad.brainui.pc.bigscreen.service.impl.PositionLocationDeviceService;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaPopupVehicleDto;
import com.kingroad.brainui.resultutils.JsonResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Api(tags = "大屏服务云")
@RestController
@RequestMapping("bigScreen/service")
public class ServiceCloudController {

    @Autowired
    private ServiceCloudService serviceCloudService;

    @Autowired
    private PositionLocationDeviceService positionLocationDeviceService;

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

    @ApiOperation("获取位置场景的设备数量统计数据")
    @GetMapping("/getPositionLocationDeviceNum")
    public JsonResult<JSONObject> getPositionLocationDeviceNum(@ApiParam(name = "tollCode", value = "收费站id", required = true)@RequestParam String tollCode) {
        return JsonResult.ok(positionLocationDeviceService.getPositionLocationDeviceNum(tollCode));
    }

    @ApiOperation("分页获取所有设备详情数据")
    @PostMapping("/getDeviceDetail")
    public JsonResult<JSONObject> getDeviceDetail(@ApiParam(name = "pageSize", value = "分页大小", required = true)@RequestParam int pageSize,
                                                  @ApiParam(name = "pageNum", value = "页数", required = true)@RequestParam int pageNum,
                                                  @ApiParam(name = "positionLocation", value = "位置场景信息", required = false)@RequestBody(required = false) PositionLocationDto positionLocation) {
        return JsonResult.ok(positionLocationDeviceService.getDeviceDetail(pageSize, pageNum, positionLocation));
    }

    @ApiOperation("设备详情统计图数据")
    @PostMapping("/getPieDiagramData")
    public JsonResult<JSONArray> getPieDiagramData(@ApiParam(name = "positionLocation", value = "位置场景信息", required = false)@RequestBody(required = false) PositionLocationDto positionLocation) {
        return JsonResult.ok(positionLocationDeviceService.getPieDiagramData(positionLocation));
    }
}
