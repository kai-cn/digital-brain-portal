package com.kingroad.brainui.pc.electromechanical.controller;

import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.pc.electromechanical.dto.*;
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
@RequestMapping("pc/electromechanical")
public class ElectromechanicalController {
    @Autowired
    private CacheUtil cache;

    @GetMapping("/count")
    @ApiOperation("机电数据统计")
    public JsonResult<ElectromechanicalDto> getElectromechanical(){
        /*JSONObject json = cache.getJsonByHash(ElectromechanicalConstantPC.CACHE_ELECTROMECHANICAL);
        if(json == null || json.isEmpty()){
            ElectromechanicalDto result = new ElectromechanicalDto();
            result.setOnlineEquipment("0");
            result.setBreakdownCount("0");
            result.setMaintainCount("0");
            BreakdownDto breakdownDto = new BreakdownDto();
            breakdownDto.setSlightCount("0");
            breakdownDto.setGeneralCount("0");
            breakdownDto.setSeriousCount("0");
            result.setBreakdownDetail(breakdownDto);
            return JsonResult.ok(result);
        }
        ElectromechanicalDto result = json.getJSONObject("data").toJavaObject(ElectromechanicalDto.class);*/

        ElectromechanicalDto result = new ElectromechanicalDto();
        result.setOnlineEquipment("97.7%");
        result.setBreakdownCount("268");
        result.setMaintainCount("196");
        BreakdownDto breakdownDto = new BreakdownDto();
        breakdownDto.setSlightCount("134");
        breakdownDto.setGeneralCount("134");
        breakdownDto.setSeriousCount("134");
        result.setBreakdownDetail(breakdownDto);
        return JsonResult.ok(result);
    }

    @GetMapping("/detail")
    @ApiOperation("机电详细信息")
    public JsonResult<Map<String,List<PointDto>>> getElectromechanicalDetail(){
        /*JSONObject json = cache.getJsonByHash(ElectromechanicalConstantPC.CACHE_ELECTROMECHANICAL_DETAIL);
        if(json == null || json.isEmpty()){
            Map<String,List<PointDto>> result = new HashMap<>();
            List<PointDto> slight = new ArrayList<>();
            List<PointDto> general = new ArrayList<>();
            List<PointDto> serious = new ArrayList<>();
            PointDto pointDto = new PointDto();
            pointDto.setOrgName("0");
            pointDto.setOrgCode("0");
            pointDto.setLongitude("0");
            pointDto.setLatitude("0");
            pointDto.setStatus("0");
            slight.add(pointDto);
            general.add(pointDto);
            serious.add(pointDto);
            result.put("slightPoint",slight);
            result.put("generalPoint",general);
            result.put("seriousPoint",serious);
            return JsonResult.ok(result);
        }
        Map<String,List<PointDto>> result = new HashMap<>();
        List<PointDto> slightPoint = json.getJSONArray("slightPoint").toJavaList(PointDto.class);
        List<PointDto> generalPoint = json.getJSONArray("generalPoint").toJavaList(PointDto.class);
        List<PointDto> seriousPoint = json.getJSONArray("seriousPoint").toJavaList(PointDto.class);
        result.put("slightPoint",slightPoint);
        result.put("generalPoint",generalPoint);
        result.put("seriousPoint",seriousPoint);*/

        Map<String,List<PointDto>> result = new HashMap<>();
        List<PointDto> slight = new ArrayList<>();
        List<PointDto> general = new ArrayList<>();
        List<PointDto> serious = new ArrayList<>();
        PointDto pointDto = new PointDto();
        pointDto.setOrgName("吉安管理中心");
        pointDto.setOrgCode("030000011");
        pointDto.setLongitude("116.31995637051689");
        pointDto.setLatitude("27.960477044132954");
        pointDto.setStatus("1");
        slight.add(pointDto);
        general.add(pointDto);
        serious.add(pointDto);
        result.put("slightPoint",slight);
        result.put("generalPoint",general);
        result.put("seriousPoint",serious);
        return JsonResult.ok(result);
    }

    @GetMapping("/patrolCar")
    @ApiOperation("机电巡查车辆")
    public JsonResult<Map<String,PatrolCarDto>> getElectromechanicalCar(){
        /*JSONObject json = cache.getJsonByHash(ElectromechanicalConstantPC.CACHE_ELECTROMECHANICAL_CAR);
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
            result.put("赣B12345",patrolCarDto);
            return JsonResult.ok(result);
        }
        Map<String,PatrolCarDto> result = new HashMap<>();
        for (String key : json.keySet()) {
            PatrolCarDto car = json.getJSONObject(key).toJavaObject(PatrolCarDto.class);
            result.put(key,car);
        }*/

        Map<String,PatrolCarDto> result = new HashMap<>();
        PatrolCarDto patrolCarDto = new PatrolCarDto();
        patrolCarDto.setOrgName("吉安管理中心");
        patrolCarDto.setOrgCode("030000011");
        patrolCarDto.setLongitude("116.31995637051689");
        patrolCarDto.setLatitude("27.960477044132954");
        patrolCarDto.setAngle("45");
        patrolCarDto.setStatus("1");
        result.put("赣A12345",patrolCarDto);
        result.put("赣B12345",patrolCarDto);
        return JsonResult.ok(result);
    }
}
