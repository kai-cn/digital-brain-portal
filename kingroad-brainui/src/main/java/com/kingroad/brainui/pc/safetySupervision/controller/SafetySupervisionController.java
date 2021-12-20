package com.kingroad.brainui.pc.safetySupervision.controller;

import com.kingroad.brainui.pc.cacheEntity.business.inside.*;
import com.kingroad.brainui.pc.electromechanical.dto.ElectromechanicalDto;
import com.kingroad.brainui.pc.maintain.dto.MaintainDto;
import com.kingroad.brainui.pc.safetySupervision.dto.*;
import com.kingroad.brainui.pc.tollAge.dto.TollFeeDto;
import com.kingroad.brainui.resultutils.JsonResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Api(tags = "pc底部数据")
@RestController
@RequestMapping("pc/safetySupervision")
public class SafetySupervisionController {

    @GetMapping("/count")
    @ApiOperation("pc底部数据统计/大屏左侧安监车辆救援/大屏右侧土建养护数据")
    public JsonResult<CountDto> getSafetySupervision(){
        /*CountDto countDto = new CountDto();
        SafetySupervisionDto result = new SafetySupervisionDto();
        MaintainDto result2 = new MaintainDto();
        ElectromechanicalDto result3 = new ElectromechanicalDto();
        TollFeeDto tollFeeDto = new TollFeeDto();
        CacheSafetySupervision cache = RedisCacheConvertUtils.getCache(CacheSafetySupervision.class);
        CacheMaintain cache2 = RedisCacheConvertUtils.getCache(CacheMaintain.class);
        CacheElectromechanical cache3 = RedisCacheConvertUtils.getCache(CacheElectromechanical.class);
        CacheTollFee cacheToll = RedisCacheConvertUtils.getCache(CacheTollFee.class);

        result.setStatistics(cache.getStatistics());

        result2.setStatistics(cache2.getStatistics());
        result2.setRoad(cache2.getRoad());
        result2.setBridge(cache2.getBridge());
        result2.setTunnel(cache2.getTunnel());

        result3.setStatistics(cache3.getStatistics());
        result3.setBreakdownDetail(cache3.getBreakdownDetail());

        tollFeeDto.setYesterdayFee(cacheToll.getYesterdayFee());
        tollFeeDto.setTollTop1(cacheToll.getTollTop1());
        tollFeeDto.setSectionTop1(cacheToll.getSectionTop1());
        tollFeeDto.setETCFee(cacheToll.getETCFee());
        tollFeeDto.setOtherFee(cacheToll.getOtherFee());
        tollFeeDto.setUpOrDown(cacheToll.getUpOrDown());

        countDto.setSafetySupervisionDto(result);
        countDto.setMaintainDto(result2);
        countDto.setElectromechanicalDto(result3);
        countDto.setTollFeeDto(tollFeeDto);*/


        CountDto countDto = new CountDto();
        SafetySupervisionDto result = new SafetySupervisionDto(new SafStatisticsDto("481","98.3%","94.8%","95.9%"));
        MaintainDto result2 = new MaintainDto(new MainStatisticsDto("86%","2936","826"),new MainRoadDto("94.56","91.58","100","99.97","95.32","95.91"),new MainClassDto("10","9","8","7","6","5"),new MainClassDto("5","6","7","8","9","10"));
        ElectromechanicalDto result3 = new ElectromechanicalDto(new EleStatisticsDto("97.7%","268","196"),new EleBreakdownDetailDto("134","134","134"));
        TollFeeDto tollFeeDto = new TollFeeDto();
        tollFeeDto.setYesterdayFee("0");
        tollFeeDto.setTollTop1("");
        tollFeeDto.setTollTop1Fee("");
        tollFeeDto.setSectionTop1("");
        tollFeeDto.setSectionTop1Fee("");
        tollFeeDto.setEtcFee("0");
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
    public JsonResult<Map<String,List<SafPointDto>>> getRescueDetail(){
        /*Map<String, CacheRescueDetail> cacheToMap = RedisCacheConvertUtils.getCacheToMap(CacheRescueDetail.class);
        CacheRescueDetail cache = RedisCacheConvertUtils.getCache(CacheRescueDetail.class);
        Map<String,List<SafPointDto>> result = new HashMap<>();
        if(cacheToMap.size()==0){
            List<SafPointDto> accidentPoint = new ArrayList<>();
            List<SafPointDto> troublePoint = new ArrayList<>();
            SafPointDto dto = new SafPointDto();
            accidentPoint.add(dto);
            troublePoint.add(dto);
            result.put("accidentPoint",accidentPoint);
            result.put("troublePoint",troublePoint);
            return JsonResult.ok(result);
        }
        List<SafPointDto> accidentList = cache.getTroublePoint();
        List<SafPointDto> troubleList = cache.getTroublePoint();
        result.put("accidentPoint",accidentList);
        result.put("troublePoint",troubleList);*/

        Map<String,List<SafPointDto>> result = new HashMap<>();
        List<SafPointDto> accidentPoint = new ArrayList<>();
        List<SafPointDto> troublePoint = new ArrayList<>();
        SafPointDto dto = new SafPointDto("金抚","200R50046360791000","116.31995637051689","27.960477044132954","1");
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
        RescueCarDto rescueCarDto = new RescueCarDto("金抚","200R50046360791000","116.31995637051689","27.960477044132954","45","1");
        result.put("赣A12345",rescueCarDto);
        result.put("赣B12345",rescueCarDto);
        return JsonResult.ok(result);
    }


    @GetMapping("/online")
    @ApiOperation("大屏机电养护在线率")
    public JsonResult<BigScreenOnlineDto> getOnline(){
        /*Map<String, CacheEquipmentOnline> cacheToMap = RedisCacheConvertUtils.getCacheToMap(CacheEquipmentOnline.class);
        CacheEquipmentOnline cache = RedisCacheConvertUtils.getCache(CacheEquipmentOnline.class);
        BigScreenOnlineDto result = new BigScreenOnlineDto();
        if(cacheToMap.size()==0){
            return JsonResult.ok(result);
        }
        result.setGantryOnlinRate(cache.getGantryOnlinRate());
        result.setLaneOnlinRate(cache.getLaneOnlinRate());
        result.setBoardOnlinRate(cache.getBoardOnlinRate());
        result.setVedioOnlinRate(cache.getVedioOnlinRate());*/

        BigScreenOnlineDto result = new BigScreenOnlineDto();
        result.setGantryOnlinRate("87.7%");
        result.setLaneOnlinRate("72.4%");
        result.setBoardOnlinRate("93.8%");
        result.setVedioOnlinRate("68.5%");
        return JsonResult.ok(result);
    }


    @GetMapping("/construct")
    @ApiOperation("大屏建管工程")
    public JsonResult<BigScreenConstructDto> getConstruct(){
        /*Map<String, CacheConstructManage> cacheToMap = RedisCacheConvertUtils.getCacheToMap(CacheConstructManage.class);
        CacheConstructManage cache = RedisCacheConvertUtils.getCache(CacheConstructManage.class);
        BigScreenConstructDto result = new BigScreenConstructDto();
        if(cacheToMap.size()==0){
            ConstructManageDto dto = new ConstructManageDto();
            result.setProposeNum(dto);
            result.setUnderConstruct(dto);
            return JsonResult.ok(result);
        }
        result.setTotalMileage(cache.getTotalMileage());
        result.setProposeNum(cache.getProposeConstruct());
        result.setUnderConstruct(cache.getUnderConstruct());*/

        BigScreenConstructDto result = new BigScreenConstructDto();
        ConstructManageDto constructDetailDto = new ConstructManageDto("3","3","0");
        result.setTotalMileage("1076");
        result.setProposeNum(constructDetailDto);
        result.setUnderConstruct(constructDetailDto);
        return JsonResult.ok(result);
    }


    @GetMapping("/investment")
    @ApiOperation("大屏投资进度")
    public JsonResult<BigScreenInvestmentDto> getInvestment(){
        /*Map<String, CacheInvestmentProgress> cacheToMap = RedisCacheConvertUtils.getCacheToMap(CacheInvestmentProgress.class);
        CacheInvestmentProgress cache = RedisCacheConvertUtils.getCache(CacheInvestmentProgress.class);
        BigScreenInvestmentDto result = new BigScreenInvestmentDto();
        if(cacheToMap.size()==0){
            List<MonthInvestmentAmountDto> list = new ArrayList<>();
            MonthInvestmentAmountDto dto = new MonthInvestmentAmountDto();
            list.add(dto);
            list.add(dto);
            list.add(dto);
            list.add(dto);
            list.add(dto);
            list.add(dto);
            list.add(dto);
            list.add(dto);
            list.add(dto);
            list.add(dto);
            list.add(dto);
            list.add(dto);
            result.setMonthInvestmentAmountDto(list);
            return JsonResult.ok(result);
        }
        result.setTotalInvestmentAmount(cache.getTotalInvestmentAmount());
        result.setMonthInvestmentAmountDto(cache.getMonthInvestmentAmount());*/

        List<MonthInvestmentAmountDto> list = new ArrayList<>();
        MonthInvestmentAmountDto dto1 = new MonthInvestmentAmountDto("一月","90");
        MonthInvestmentAmountDto dto2 = new MonthInvestmentAmountDto("二月","100");
        MonthInvestmentAmountDto dto3 = new MonthInvestmentAmountDto("三月","20");
        MonthInvestmentAmountDto dto4 = new MonthInvestmentAmountDto("四月","50");
        MonthInvestmentAmountDto dto5 = new MonthInvestmentAmountDto("五月","80");
        MonthInvestmentAmountDto dto6 = new MonthInvestmentAmountDto("六月","60");
        MonthInvestmentAmountDto dto7 = new MonthInvestmentAmountDto("七月","90");
        MonthInvestmentAmountDto dto8 = new MonthInvestmentAmountDto("八月","100");
        MonthInvestmentAmountDto dto9 = new MonthInvestmentAmountDto("九月","20");
        MonthInvestmentAmountDto dto10 = new MonthInvestmentAmountDto("十月","50");
        MonthInvestmentAmountDto dto11 = new MonthInvestmentAmountDto("十一月","80");
        MonthInvestmentAmountDto dto12 = new MonthInvestmentAmountDto("十二月","60");
        list.add(dto1);
        list.add(dto2);
        list.add(dto3);
        list.add(dto4);
        list.add(dto5);
        list.add(dto6);
        list.add(dto7);
        list.add(dto8);
        list.add(dto9);
        list.add(dto10);
        list.add(dto11);
        list.add(dto12);
        BigScreenInvestmentDto result = new BigScreenInvestmentDto();
        result.setTotalInvestmentAmount("296.6");
        result.setMonthInvestmentAmountDto(list);
        return JsonResult.ok(result);
    }

}
