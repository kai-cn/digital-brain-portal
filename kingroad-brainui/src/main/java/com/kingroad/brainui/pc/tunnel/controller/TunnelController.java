package com.kingroad.brainui.pc.tunnel.controller;

import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.pc.tunnel.dto.*;
import com.kingroad.brainui.pc.tunnel.service.TunnelService;
import com.kingroad.brainui.resultutils.JsonResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.Map;

@Slf4j
@Api(tags = "隧道控制器")
@RestController
@RequestMapping("pc/tunnel")
public class TunnelController {

    @Autowired
    private TunnelService tunnelService;

    @GetMapping("/getTunnelMap")
    @ApiOperation("隧道地图展示")
    public JsonResult<TunnelMapDto> getTunnelMap(){
        TunnelMapDto result = tunnelService.getTunnelList();
        return JsonResult.ok(result);
    }

    @GetMapping("/getDeviceOnline")
    @ApiOperation("获取设备在线率及数量")
    public JsonResult<DeviceOnlineDto> getDeviceOnline(){
        JSONObject json = tunnelService.getDeviceOnlineData();
        DeviceOnlineDto result = json.toJavaObject(DeviceOnlineDto.class);
        return JsonResult.ok(result);
    }

    @GetMapping("/getTunnelAlarms")
    @ApiOperation("隧道实时报警")
    public JsonResult<List<CacheTunnelAlarm>> getTunnelAlarms(){
        List<CacheTunnelAlarm> resultList = tunnelService.getTunnelAlarms();
        return JsonResult.ok(resultList);
    }

    @GetMapping("/getTunnelEquipFaults")
    @ApiOperation("隧道设备故障信息")
    public JsonResult<List<CacheTunnelEquipFault>> getTunnelEquipFaults(){
        List<CacheTunnelEquipFault> resultList = tunnelService.getTunnelEquipFaults();
        return JsonResult.ok(resultList);
    }

    @GetMapping("/getDynamicLoopTunnelMap")
    @ApiOperation("动环隧道地图展示")
    public JsonResult<TunnelMapDto> getDynamicTunnelMap(){
        TunnelMapDto result = tunnelService.getDynamicTunnelList();
        return JsonResult.ok(result);
    }

    @GetMapping("/getDynamicLoopTunnelInfo")
    @ApiOperation("动环隧道隧道信息及动环选项卡")
    public JsonResult<DynamicLoopTunnelInfoDto> getDynamicTunnelInfo(@RequestParam String tunnelCode){
        DynamicLoopTunnelInfoDto result = tunnelService.getDynamicTunnelInfo(tunnelCode);
        return JsonResult.ok(result);
    }

    @GetMapping("/getDynamicLoopDeviceInfo")
    @ApiOperation("动环设备报警信息")
    public JsonResult<List<DynamicLoopDeviceDto>> getDynamicLoopDeviceInfo(@ApiParam("隧道编码") @RequestParam String tunnelCode){
        List<DynamicLoopDeviceDto> result = tunnelService.getDynamicLoopDeviceInfo(tunnelCode);
        return JsonResult.ok(result);
    }

    @GetMapping("/getAlarmChart")
    @ApiOperation("动环告警设备图表")
    public JsonResult<Object> getAlarmChart(@RequestParam(required = false) String isError){
        return JsonResult.ok(tunnelService.getAlarmChart(isError));
    }

    @GetMapping("/exportAlarmExcel")
    @ApiOperation("动环告警excel导出")
    public void exportAlarmExcel(HttpServletResponse response, @RequestParam(required = false) String isError){
        tunnelService.exportAlarmChart(response, isError);
    }

    @GetMapping("/updateIsError")
    @ApiOperation("更新告警误报信息接口")
    public JsonResult<Object> updateIsError(@RequestParam(required = false) String id){
        JSONObject rtn = tunnelService.updateIsError(id);
        return JsonResult.flash(rtn.getInteger("code"), rtn.getString("msg"));
    }

    @GetMapping("/getEvents")
    @ApiOperation("隧道事件信息")
    public JsonResult<List<Map>> getEvents(@ApiParam("隧道编码") @RequestParam String tunnelCode){
        List<Map> result = tunnelService.getEvents(tunnelCode);
        return JsonResult.ok(result);
    }

    @GetMapping("/getEventsMap")
    @ApiOperation("隧道事件地图展示")
    public JsonResult<List<?>> getEventsMap(){
        return JsonResult.ok(tunnelService.getEventsMap());
    }
}
