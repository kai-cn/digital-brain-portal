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
@Api(tags = "机电业务")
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
            BreakdownDto breakdownDto = new BreakdownDto("0","0","0");
            ElectromechanicalDto result = new ElectromechanicalDto("0","0","0",breakdownDto);
            return JsonResult.ok(result);
        }
        ElectromechanicalDto result = json.getJSONObject("data").toJavaObject(ElectromechanicalDto.class);*/

        StatisticsDto statisticsDto = new StatisticsDto("97.7%","268","196");
        BreakdownDto breakdownDto = new BreakdownDto("134","134","134");
        ElectromechanicalDto result = new ElectromechanicalDto(statisticsDto,breakdownDto);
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
            PointDto pointDto = new PointDto("0","0","0","0","0");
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
        List<PointDto> pointList = new ArrayList<>();
        PointDto pointDto = new PointDto("0","吉安管理中心","030000011","116.31995637051689","27.960477044132954","1");
        PointDto pointDto2 = new PointDto("1","九江管理中心","030000011","116.31995637051689","27.960477044132954","1");
        PointDto pointDto3 = new PointDto("2","南昌管理中心","030000011","116.31995637051689","27.960477044132954","1");
        pointList.add(pointDto);
        pointList.add(pointDto2);
        pointList.add(pointDto3);
        result.put("point",pointList);
        return JsonResult.ok(result);
    }

    @GetMapping("/patrolCar")
    @ApiOperation("机电巡查车辆")
    public JsonResult<Map<String,PatrolCarDto>> getElectromechanicalCar(){
        /*JSONObject json = cache.getJsonByHash(ElectromechanicalConstantPC.CACHE_ELECTROMECHANICAL_CAR);
        if(json == null || json.isEmpty()){
            Map<String,PatrolCarDto> result = new HashMap<>();
            PatrolCarDto patrolCarDto = new PatrolCarDto("0","0","0","0","0","0");
            result.put("赣Axxxx",patrolCarDto);
            result.put("赣Bxxxx",patrolCarDto);
            return JsonResult.ok(result);
        }
        Map<String,PatrolCarDto> result = new HashMap<>();
        for (String key : json.keySet()) {
            PatrolCarDto car = json.getJSONObject(key).toJavaObject(PatrolCarDto.class);
            result.put(key,car);
        }*/

        Map<String,PatrolCarDto> result = new HashMap<>();
        PatrolCarDto patrolCarDto = new PatrolCarDto("吉安管理中心","030000011","116.31995637051689","27.960477044132954","45","1");
        result.put("赣A12345",patrolCarDto);
        result.put("赣B12345",patrolCarDto);
        return JsonResult.ok(result);
    }
}
