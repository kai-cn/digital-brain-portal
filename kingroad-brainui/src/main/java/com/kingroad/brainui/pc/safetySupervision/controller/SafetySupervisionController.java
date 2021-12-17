package com.kingroad.brainui.pc.safetySupervision.controller;

import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.pc.electromechanical.dto.BreakdownDto;
import com.kingroad.brainui.pc.electromechanical.dto.ElectromechanicalDto;
import com.kingroad.brainui.pc.maintain.dto.ClassDto;
import com.kingroad.brainui.pc.maintain.dto.MaintainDto;
import com.kingroad.brainui.pc.maintain.dto.PercentageDto;
import com.kingroad.brainui.pc.safetySupervision.dto.*;
import com.kingroad.brainui.pc.tollAge.dto.TollFeeDto;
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
    @ApiOperation("底部数据统计")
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
    public JsonResult<Map<String,List<RescueDetailDto>>> getResuceDetail(){
        /*JSONObject CacheRescueDetail = cache.getJsonByHash(ElectromechanicalConstantPC.CacheRescueDetail);
        if(CacheRescueDetail == null || CacheRescueDetail.isEmpty()){
            Map<String,List<RescueDetailDto>> result = new HashMap<>();
            List<RescueDetailDto> accidentPoint = new ArrayList<>();
            List<RescueDetailDto> troublePoint = new ArrayList<>();
            RescueDetailDto dto = new RescueDetailDto("吉安管理中心","030000011","116.31995637051689","27.960477044132954","1");
            accidentPoint.add(dto);
            troublePoint.add(dto);
            result.put("accidentPoint",accidentPoint);
            result.put("troublePoint",troublePoint);
            return JsonResult.ok(result);
        }
        List<RescueDetailDto> accidentPoint = CacheRescueDetail.getJSONArray("accidentPoint").toJavaList(RescueDetailDto.class);
        List<RescueDetailDto> troublePoint = CacheRescueDetail.getJSONArray("troublePoint").toJavaList(RescueDetailDto.class);
        result.put("accidentPoint",accidentPoint);
        result.put("troublePoint",troublePoint);*/

        Map<String,List<RescueDetailDto>> result = new HashMap<>();
        List<RescueDetailDto> accidentPoint = new ArrayList<>();
        List<RescueDetailDto> troublePoint = new ArrayList<>();
        RescueDetailDto dto = new RescueDetailDto("吉安管理中心","030000011","116.31995637051689","27.960477044132954","1");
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
            RescueCarDto rescueCarDto = new RescueCarDto("吉安管理中心","030000011","116.31995637051689","27.960477044132954","45","1");
            result.put("赣A12345",rescueCarDto);
            result.put("赣B12345",rescueCarDto);
            return JsonResult.ok(result);
        }
        Map<String,RescueCarDto> result = new HashMap<>();
        for (String key : json.keySet()) {
            RescueCarDto car = json.getJSONObject(key).toJavaObject(RescueCarDto.class);
            result.put(key,car);
        }*/

        Map<String,RescueCarDto> result = new HashMap<>();
        RescueCarDto rescueCarDto = new RescueCarDto("吉安管理中心","030000011","116.31995637051689","27.960477044132954","45","1");
        result.put("赣A12345",rescueCarDto);
        result.put("赣B12345",rescueCarDto);
        return JsonResult.ok(result);
    }


}
