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
            PercentageDto dto = new PercentageDto("0","0","0","0","0","0");
            MaintainDto result = new MaintainDto("0%","0","0",dto,dto,dto);
            return JsonResult.ok(result);
        }
        MaintainDto result = json.getJSONObject("data").toJavaObject(MaintainDto.class);*/

        StatisticsDto statisticsDto = new StatisticsDto("86%","2936","826");
        PercentageDto percentageDto = new PercentageDto("94.56","91.58","100","99.97","95.32","95.91");
        ClassDto classDto = new ClassDto("10","10","10","10","10","10");
        ClassDto classDto2 = new ClassDto("9","9","9","9","9","9");
        MaintainDto result = new MaintainDto(statisticsDto,percentageDto,classDto,classDto2);

        return JsonResult.ok(result);
    }

    @GetMapping("/detail")
    @ApiOperation("养护详细信息")
    public JsonResult<MaintainDetailDto> getMaintainDetail(){
        /*JSONObject json = cache.getJsonByHash(ElectromechanicalConstantPC.CACHE_MAINTAIN_DETAIL);
        if(json == null || json.isEmpty()){
            List<MaintainDetailDto> result = new ArrayList<>();
            MaintainDetailDto dto = new MaintainDetailDto("0","0","0","0");
            result.add(dto);
            return JsonResult.ok(result);
        }
        List<MaintainDetailDto> result = json.getJSONArray("maintenanceOperation").toJavaList(MaintainDetailDto.class);*/

        MaintainDetailDto result = new MaintainDetailDto();
        List<OperationPoint> pointList = new ArrayList<>();
        OperationPoint dto = new OperationPoint("吉安管理中心","030000011","116.31995637051689","27.960477044132954");
        pointList.add(dto);
        result.setMaintenanceOperation(pointList);
        return JsonResult.ok(result);
    }

    @GetMapping("/patrolCar")
    @ApiOperation("养护巡查车辆")
    public JsonResult<Map<String,PatrolCarDto>> getPatrolCar(){
        /*JSONObject json = cache.getJsonByHash(ElectromechanicalConstantPC.CACHE_MAINTAIN_CAR);
        if(json == null || json.isEmpty()){
            Map<String,PatrolCarDto> result = new HashMap<>();
            PatrolCarDto patrolCarDto = new PatrolCarDto("0","0","0","0","0","0");
            result.put("赣Axxxx",patrolCarDto);
            return JsonResult.ok(result);
        }
        Map<String,PatrolCarDto> result = new HashMap<>();
        for (String key:json.keySet()) {
            PatrolCarDto car = json.getJSONObject(key).toJavaObject(PatrolCarDto.class);
            result.put(key,car);
        }*/

        Map<String,PatrolCarDto> result = new HashMap<>();
        PatrolCarDto patrolCarDto = new PatrolCarDto("吉安管理中心","030000011","116.31995637051689","27.960477044132954","45","1");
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
            PatrolRouteDto patrolRouteDto = new PatrolRouteDto("0");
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
        PatrolRouteDto patrolRouteDto = new PatrolRouteDto("1");
        result.put("S46",patrolRouteDto.getRoadCode());
        result.put("S47",patrolRouteDto.getRoadCode());
        return JsonResult.ok(result);
    }
}
