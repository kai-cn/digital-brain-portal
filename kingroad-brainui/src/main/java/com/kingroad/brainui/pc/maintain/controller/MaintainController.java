package com.kingroad.brainui.pc.maintain.controller;

import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.pc.maintain.dto.*;
import com.kingroad.brainui.resultutils.JsonResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Api(tags = "养护业务")
@RestController
@RequestMapping("pc/maintain")
public class MaintainController {
    @Autowired
    private CacheUtil cache;

    @GetMapping("/count")
    @ApiOperation("养护数据统计")
    public JsonResult<MaintainDto> getMaintain(){
        /*JSONObject json = cache.getJsonByHash(ElectromechanicalConstantPC.CACHE_MAINTAIN);
        if(json == null || json.isEmpty()){
            MaintainDto result = new MaintainDto();
            result.setPatrolCoverage("0%");
            result.setDiscoverDisease("0");
            result.setDailyMaintain("0");
            PercentageDto dto = new PercentageDto();
            dto.setRQI("0");
            dto.setSRI("0");
            dto.setPSSI("0");
            dto.setPBI("0");
            dto.setRDI("0");
            dto.setPCI("0");
            result.setRoad(dto);
            result.setBridge(dto);
            result.setTunnel(dto);
            return JsonResult.ok(result);
        }
        MaintainDto result = json.getJSONObject("data").toJavaObject(MaintainDto.class);*/

        MaintainDto result = new MaintainDto();
        result.setPatrolCoverage("86%");
        result.setDiscoverDisease("2936");
        result.setDailyMaintain("826");
        PercentageDto dto = new PercentageDto();
        dto.setRQI("94.56");
        dto.setSRI("91.58");
        dto.setPSSI("100");
        dto.setPBI("99.97");
        dto.setRDI("95.32");
        dto.setPCI("95.91");
        result.setRoad(dto);
        result.setBridge(dto);
        result.setTunnel(dto);
        return JsonResult.ok(result);
    }

    @GetMapping("/detail")
    @ApiOperation("养护详细信息")
    public JsonResult<List<MaintainDetailDto>> getMaintainDetail(){
        /*JSONObject json = cache.getJsonByHash(ElectromechanicalConstantPC.CACHE_MAINTAIN_DETAIL);
        if(json == null || json.isEmpty()){
            List<MaintainDetailDto> result = new ArrayList<>();
            MaintainDetailDto dto = new MaintainDetailDto();
            dto.setOrgName("0");
            dto.setOrgCode("0");
            dto.setLongitude("0");
            dto.setLatitude("0");
            result.add(dto);
            return JsonResult.ok(result);
        }
        List<MaintainDetailDto> result = json.getJSONArray("maintenanceOperation").toJavaList(MaintainDetailDto.class);*/

        List<MaintainDetailDto> result = new ArrayList<>();
        MaintainDetailDto dto = new MaintainDetailDto();
        dto.setOrgName("吉安管理中心");
        dto.setOrgCode("030000011");
        dto.setLongitude("116.31995637051689");
        dto.setLatitude("27.960477044132954");
        result.add(dto);
        return JsonResult.ok(result);
    }

    @GetMapping("/patrolCar")
    @ApiOperation("养护巡查车辆")
    public JsonResult<Map<String,PatrolCarDto>> getPatrolCar(){
        /*JSONObject json = cache.getJsonByHash(ElectromechanicalConstantPC.CACHE_MAINTAIN_CAR);
        if(json == null || json.isEmpty()){
            Map<String,PatrolCarDto> result = new HashMap<>();
            PatrolCarDto patrolCarDto = new PatrolCarDto();
            patrolCarDto.setOrgName("0");
            patrolCarDto.setOrgCode("0");
            patrolCarDto.setLongitude("0");
            patrolCarDto.setLatitude("0");
            patrolCarDto.setAngle("0");
            patrolCarDto.setStatus("0");
            result.put("赣A12345",patrolCarDto);
            return JsonResult.ok(result);
        }
        Map<String,PatrolCarDto> result = new HashMap<>();
        for (String key:json.keySet()) {
            PatrolCarDto car = json.getJSONObject(key).toJavaObject(PatrolCarDto.class);
            result.put(key,car);
        }*/

        Map<String,PatrolCarDto> result = new HashMap<>();
        PatrolCarDto patrolCarDto = new PatrolCarDto();
        patrolCarDto.setOrgName("吉安管理中心");
        patrolCarDto.setOrgCode("116.31995637051689");
        patrolCarDto.setLongitude("116.31995637051689");
        patrolCarDto.setLatitude("27.960477044132954");
        patrolCarDto.setAngle("45");
        patrolCarDto.setStatus("1");
        result.put("赣A12345",patrolCarDto);
        result.put("赣B12345",patrolCarDto);
        return JsonResult.ok(result);
    }

    @GetMapping("/patrolRoute")
    @ApiOperation("养护巡查路线")
    public JsonResult<Map<String,String>> getPatrolRoute(){
        /*JSONObject json = cache.getJsonByHash(ElectromechanicalConstantPC.CACHE_MAINTAIN_ROUTE);
        if(json == null || json.isEmpty()){
            Map<String,String> result = new HashMap<>();
            PatrolRouteDto patrolRouteDto = new PatrolRouteDto();
            patrolRouteDto.setRoadCode("0");
            result.put("S46",patrolRouteDto.getRoadCode());
            result.put("S47",patrolRouteDto.getRoadCode());
            return JsonResult.ok(result);
        }
        Map<String,String> result = new HashMap<>();
        for (String key : json.keySet()) {
            PatrolRouteDto route = json.getJSONObject(key).toJavaObject(PatrolRouteDto.class);
            result.put("key",route.getRoadCode());
        }*/

        Map<String,String> result = new HashMap<>();
        PatrolRouteDto patrolRouteDto = new PatrolRouteDto();
        patrolRouteDto.setRoadCode("1");
        result.put("S46",patrolRouteDto.getRoadCode());
        result.put("S47",patrolRouteDto.getRoadCode());
        return JsonResult.ok(result);
    }
}
