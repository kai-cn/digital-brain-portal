package com.kingroad.brainui.pc.safetySupervision.controller;

import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.pc.cacheEntity.business.CacheRescueCar;
import com.kingroad.brainui.pc.cacheEntity.business.CacheRescueDetail;
import com.kingroad.brainui.pc.cacheEntity.business.inside.SafPointDto;
import com.kingroad.brainui.pc.electromechanical.dto.BreakdownDto;
import com.kingroad.brainui.pc.electromechanical.dto.ElectromechanicalDto;
import com.kingroad.brainui.pc.maintain.dto.ClassDto;
import com.kingroad.brainui.pc.maintain.dto.MaintainDto;
import com.kingroad.brainui.pc.maintain.dto.PercentageDto;
import com.kingroad.brainui.pc.safetySupervision.dto.*;
import com.kingroad.brainui.pc.tollAge.dto.TollFeeDto;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;

@Slf4j
@Api(tags = "安监业务")
@RestController
@RequestMapping("pc/safetySupervision")
public class SafetySupervisionController {
    @Autowired
    private CacheUtil cache;

    @GetMapping("/count")
    @ApiOperation("底部数据统计/大屏左侧安监车辆救援/大屏右侧土建养护数据")
    public JsonResult<CountDto> getSafetySupervision(){
        CountDto countDto = new CountDto();
        /*SafetySupervisionDto result;
        MaintainDto result2;
        ElectromechanicalDto result3;
        JSONObject CacheSafetySupervision = cache.getJsonByHash(ElectromechanicalConstantPC.CacheSafetySupervision);
        JSONObject CACHE_MAINTAIN = cache.getJsonByHash(ElectromechanicalConstantPC.CACHE_MAINTAIN);
        JSONObject CACHE_ELECTROMECHANICAL = cache.getJsonByHash(ElectromechanicalConstantPC.CACHE_ELECTROMECHANICAL);
        if(CacheSafetySupervision == null || CacheSafetySupervision.isEmpty()){
            result = new SafetySupervisionDto("0","0","0","0");
            result2 = new MaintainDto("86%","2936","826",new PercentageDto("94.56","91.58","100","99.97","95.32","95.91"),new PercentageDto("94.56","91.58","100","99.97","95.32","95.91"),new PercentageDto("94.56","91.58","100","99.97","95.32","95.91"));
            result3 = new ElectromechanicalDto("0","0","0",new BreakdownDto("0","0","0"));
            return JsonResult.ok(countDto);
        }
        result = CacheSafetySupervision.getJSONObject("data").toJavaObject(SafetySupervisionDto.class);
        result2 = CACHE_MAINTAIN.getJSONObject("data").toJavaObject(MaintainDto.class);
        result3 = CACHE_ELECTROMECHANICAL.getJSONObject("data").toJavaObject(ElectromechanicalDto.class);
        countDto.setSafetySupervisionDto(result);
        countDto.setMaintainDto(result2);
        countDto.setElectromechanicalDto(result3);*/

        SafetySupervisionDto result = new SafetySupervisionDto(new StatisticsDto("481","98.3%","94.8%","95.9%"));
        MaintainDto result2 = new MaintainDto(new com.kingroad.brainui.pc.maintain.dto.StatisticsDto("86%","2936","826"),new PercentageDto("94.56","91.58","100","99.97","95.32","95.91"),new ClassDto("10","9","8","7","6","5"),new ClassDto("5","6","7","8","9","10"));
        ElectromechanicalDto result3 = new ElectromechanicalDto(new com.kingroad.brainui.pc.electromechanical.dto.StatisticsDto("97.7%","268","196"),new BreakdownDto("134","134","134"));
        TollFeeDto tollFeeDto = new TollFeeDto();
        tollFeeDto.setYesterdayFee("0");
        tollFeeDto.setTollTop1("");
        tollFeeDto.setSectionTop1("");
        tollFeeDto.setETCFee("0");
        tollFeeDto.setSectionTop1("0");
        tollFeeDto.setUpOrDown("0%");

        countDto.setSafetySupervisionDto(result);
        countDto.setMaintainDto(result2);
        countDto.setElectromechanicalDto(result3);
        countDto.setTollFeeDto(tollFeeDto);
        return JsonResult.ok(countDto);
    }

    @GetMapping("/rescueDetail")
    @ApiOperation("救援详细信息")
    public JsonResult<Map<String,List<RescueDetailPointDto>>> getResuceDetail(){
        /*Map<String, CacheRescueDetail> cacheToMap = RedisCacheConvertUtils.getCacheToMap(CacheRescueDetail.class);
        Map<String,List<RescueDetailPointDto>> result = new HashMap<>();
        List<RescueDetailPointDto> accidentPoint = new ArrayList<>();
        List<RescueDetailPointDto> troublePoint = new ArrayList<>();
        if(cacheToMap.size()==0){
            RescueDetailPointDto dto = new RescueDetailPointDto();
            accidentPoint.add(dto);
            troublePoint.add(dto);
            result.put("accidentPoint",accidentPoint);
            result.put("troublePoint",troublePoint);
            return JsonResult.ok(result);
        }*/


        Map<String,List<RescueDetailPointDto>> result = new HashMap<>();
        List<RescueDetailPointDto> accidentPoint = new ArrayList<>();
        List<RescueDetailPointDto> troublePoint = new ArrayList<>();
        RescueDetailPointDto dto = new RescueDetailPointDto("吉安管理中心","030000011","116.31995637051689","27.960477044132954","1");
        accidentPoint.add(dto);
        accidentPoint.add(dto);
        troublePoint.add(dto);
        result.put("accidentPoint",accidentPoint);
        result.put("troublePoint",troublePoint);
        return JsonResult.ok(result);
    }

    @GetMapping("/rescueCar")
    @ApiOperation("救援车辆信息")
    public JsonResult<Map<String,RescueCarDto>> getRescueCar(String carNo){
        /*Map<String, CacheRescueCar> cacheToMap = RedisCacheConvertUtils.getCacheToMap(CacheRescueCar.class);
        Map<String,RescueCarDto> result = new HashMap<>();
        if(cacheToMap.size()==0){
            return JsonResult.ok(result);
        }
        if(carNo!=null){
            cacheToMap.forEach((k,v) -> {
                if(carNo.equals(k)){
                    RescueCarDto rescueCarDto = new RescueCarDto();
                    rescueCarDto.setOrgCode(v.getOrgCode());
                    rescueCarDto.setOrgCode(v.getOrgCode());
                    rescueCarDto.setLongitude(v.getLongitude());
                    rescueCarDto.setLatitude(v.getLatitude());
                    rescueCarDto.setAngle(v.getAngle());
                    rescueCarDto.setStatus(v.getStatus());
                    result.put(k,rescueCarDto);
                }
            });
            return JsonResult.ok(result);
        }
        cacheToMap.forEach((k,v) -> {
            RescueCarDto rescueCarDto = new RescueCarDto();
            rescueCarDto.setOrgCode(v.getOrgCode());
            rescueCarDto.setOrgCode(v.getOrgCode());
            rescueCarDto.setLongitude(v.getLongitude());
            rescueCarDto.setLatitude(v.getLatitude());
            rescueCarDto.setAngle(v.getAngle());
            rescueCarDto.setStatus(v.getStatus());
            result.put(k,rescueCarDto);
        });*/

        Map<String,RescueCarDto> result = new HashMap<>();
        RescueCarDto rescueCarDto = new RescueCarDto("吉安管理中心","030000011","116.31995637051689","27.960477044132954","45","1");
        result.put("赣A12345",rescueCarDto);
        result.put("赣B12345",rescueCarDto);
        return JsonResult.ok(result);
    }





}
