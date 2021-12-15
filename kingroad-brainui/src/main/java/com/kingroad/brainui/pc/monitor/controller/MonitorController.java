package com.kingroad.brainui.pc.monitor.controller;

import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.pc.monitor.dto.MonitorDto;
import com.kingroad.brainui.pc.monitor.dto.MonitorTypeDto;
import com.kingroad.brainui.resultutils.JsonResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/12/15 09:15
 */
@Slf4j
@Api(tags = "监控资源")
@RestController
@RequestMapping("pc/monitor")
public class MonitorController {
    @Autowired
    private CacheUtil cache;

    @GetMapping("/getMonitorList")
    @ApiOperation("列表_道路监控")
    public JsonResult<List<MonitorDto>> sectionMonitorList(@Validated MonitorTypeDto dto) {
        List<MonitorDto> result;
        String type = dto.getType();
        switch (type) {
            case "1":// 道路
                result = getSectionMonitorList();
                break;
            case "2":// 收费站
                result = getTollMonitorList();
                break;
            case "3":// 隧道
                result = getTunnelMonitorList();
                break;
            case "4":// 服务区
                result = getServiceMonitorList();
                break;
            default:// 道路
                result = getSectionMonitorList();
        }
        return JsonResult.ok(result);
    }

    public List<MonitorDto> getSectionMonitorList(){
        List<MonitorDto> result = new ArrayList<>();

        JSONObject json = cache.getJsonByHash(ElectromechanicalConstantPC.MONITOR_RESOURCE_LANE);
        for (String key:json.keySet()) {
            MonitorDto monitorDto = json.getJSONObject(key).toJavaObject(MonitorDto.class);
            result.add(monitorDto);
        }

        return result;
    }

    public List<MonitorDto> getTollMonitorList(){
        List<MonitorDto> result = new ArrayList<>();

        return result;
    }

    public List<MonitorDto> getTunnelMonitorList(){
        List<MonitorDto> result = new ArrayList<>();

        return result;
    }

    public List<MonitorDto> getServiceMonitorList(){
        List<MonitorDto> result = new ArrayList<>();

        return result;
    }

}
