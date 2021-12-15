package com.kingroad.brainui.pc.safetySupervision.controller;

import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.pc.safetySupervision.dto.RescueCarDto;
import com.kingroad.brainui.pc.safetySupervision.dto.RescueDetailDto;
import com.kingroad.brainui.pc.safetySupervision.dto.SafetySupervisionDto;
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
@Api(tags = "安监业务")
@RestController
@RequestMapping("pc/safetySupervision")
public class SafetySupervisionController {
    @Autowired
    private CacheUtil cache;

    @GetMapping("/count")
    @ApiOperation("安监数据统计")
    public JsonResult<SafetySupervisionDto> getSafetySupervision(){
        /*JSONObject json = cache.getJsonByHash(ElectromechanicalConstantPC.CACHE_SAFETY_SUPERVISION);
        if(json == null || json.isEmpty()){
            SafetySupervisionDto dto = new SafetySupervisionDto();
            dto.setPresentRescue("0");
            dto.setAcceptProbability("0");
            dto.setPresentProbability("0");
            dto.setUnobstructedProbability("0");
            return JsonResult.ok(dto);
        }
        SafetySupervisionDto result = json.getJSONObject("data").toJavaObject(SafetySupervisionDto.class);*/

        SafetySupervisionDto result = new SafetySupervisionDto();
        result.setPresentRescue("481");
        result.setAcceptProbability("98.3%");
        result.setPresentProbability("94.8%");
        result.setUnobstructedProbability("95.9%");
        return JsonResult.ok(result);
    }

    @GetMapping("/rescueDetail")
    @ApiOperation("救援详细信息")
    public JsonResult<Map<String,List<RescueDetailDto>>> getResuceDetail(){
        Map<String,List<RescueDetailDto>> result = new HashMap<>();
        /*JSONObject CACHE_RESCUE_DETAIL = cache.getJsonByHash(ElectromechanicalConstantPC.CACHE_RESCUE_DETAIL);
        if(CACHE_RESCUE_DETAIL == null || CACHE_RESCUE_DETAIL.isEmpty()){
            List<RescueDetailDto> accidentPoint = new ArrayList<>();
            List<RescueDetailDto> troublePoint = new ArrayList<>();
            RescueDetailDto dto = new RescueDetailDto();
            dto.setOrgName("0");
            dto.setOrgCode("0");
            dto.setLongitude("0");
            dto.setLatitude("0");
            dto.setStatus("0");
            accidentPoint.add(dto);
            troublePoint.add(dto);
            result.put("accidentPoint",accidentPoint);
            result.put("troublePoint",troublePoint);
            return JsonResult.ok(result);
        }
        List<RescueDetailDto> accidentPoint = CACHE_RESCUE_DETAIL.getJSONArray("accidentPoint").toJavaList(RescueDetailDto.class);
        List<RescueDetailDto> troublePoint = CACHE_RESCUE_DETAIL.getJSONArray("troublePoint").toJavaList(RescueDetailDto.class);
        result.put("accidentPoint",accidentPoint);
        result.put("troublePoint",troublePoint);*/

        List<RescueDetailDto> accidentPoint = new ArrayList<>();
        List<RescueDetailDto> troublePoint = new ArrayList<>();
        RescueDetailDto dto = new RescueDetailDto();
        dto.setOrgName("吉安管理中心");
        dto.setOrgCode("030000011");
        dto.setLongitude("116.31995637051689");
        dto.setLatitude("27.960477044132954");
        dto.setStatus("1");
        accidentPoint.add(dto);
        troublePoint.add(dto);
        result.put("accidentPoint",accidentPoint);
        result.put("troublePoint",troublePoint);
        return JsonResult.ok(result);
    }

    @GetMapping("/rescueCar")
    @ApiOperation("救援车辆信息")
    public JsonResult<Map<String,RescueCarDto>> getRescueCar(){
        /*JSONObject json = cache.getJsonByHash(ElectromechanicalConstantPC.CACHE_RESCUE_CAR);
        if(json == null || json.isEmpty()){
            Map<String,RescueCarDto> result = new HashMap<>();
            RescueCarDto rescueCarDto = new RescueCarDto();
            rescueCarDto.setOrgName("0");
            rescueCarDto.setOrgCode("0");
            rescueCarDto.setLongitude("0");
            rescueCarDto.setLatitude("0");
            rescueCarDto.setAngle("0");
            rescueCarDto.setStatus("0");
            result.put("0",rescueCarDto);
            return JsonResult.ok(result);
        }
        Map<String,RescueCarDto> result = new HashMap<>();
        for (String key : json.keySet()) {
            RescueCarDto car = json.getJSONObject(key).toJavaObject(RescueCarDto.class);
            result.put(key,car);
        }*/

        Map<String,RescueCarDto> result = new HashMap<>();
        RescueCarDto rescueCarDto = new RescueCarDto();
        rescueCarDto.setOrgName("吉安管理中心");
        rescueCarDto.setOrgCode("030000011");
        rescueCarDto.setLongitude("116.31995637051689");
        rescueCarDto.setLatitude("27.960477044132954");
        rescueCarDto.setAngle("45");
        rescueCarDto.setStatus("1");
        result.put("赣A12345",rescueCarDto);
        result.put("赣B12345",rescueCarDto);
        return JsonResult.ok(result);
    }


}
