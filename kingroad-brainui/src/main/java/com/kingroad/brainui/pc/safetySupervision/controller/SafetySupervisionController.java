package com.kingroad.brainui.pc.safetySupervision.controller;

import com.kingroad.brainui.pc.cacheEntity.business.CacheElectromechanical;
import com.kingroad.brainui.pc.cacheEntity.business.CacheMaintain;
import com.kingroad.brainui.pc.cacheEntity.business.CacheSafetySupervision;
import com.kingroad.brainui.pc.cacheEntity.toll.CacheTollFee;
import com.kingroad.brainui.pc.electromechanical.dto.ElectromechanicalDto;
import com.kingroad.brainui.pc.maintain.dto.MaintainDto;
import com.kingroad.brainui.pc.safetySupervision.dto.CountDto;
import com.kingroad.brainui.pc.safetySupervision.dto.RescueCarDto;
import com.kingroad.brainui.pc.safetySupervision.dto.RescueDetailDto;
import com.kingroad.brainui.pc.safetySupervision.dto.SafetySupervisionDto;
import com.kingroad.brainui.pc.tollAge.dto.TollFeeDto;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Api(tags = "pc底部数据")
@RestController
@RequestMapping("pc/safetySupervision")
public class SafetySupervisionController {

    @GetMapping("/count")
    @ApiOperation("pc底部数据统计/大屏左侧安监车辆救援/大屏右侧土建养护数据")
    public JsonResult<CountDto> getSafetySupervision(){
        CountDto countDto = new CountDto();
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
        tollFeeDto.setTollTop1Fee(cacheToll.getTollTop1Fee());
        tollFeeDto.setSectionTop1(cacheToll.getSectionTop1());
        tollFeeDto.setSectionTop1Fee(cacheToll.getSectionTop1Fee());
        tollFeeDto.setEtcFee(cacheToll.getETCFee());
        tollFeeDto.setOtherFee(cacheToll.getOtherFee());
        tollFeeDto.setUpOrDown(cacheToll.getUpOrDown());

        countDto.setSafetySupervisionDto(result);
        countDto.setMaintainDto(result2);
        countDto.setElectromechanicalDto(result3);
        countDto.setTollFeeDto(tollFeeDto);


        /*CountDto countDto = new CountDto();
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
        tollFeeDto.setOtherFee("0");
        tollFeeDto.setUpOrDown("0%");

        countDto.setSafetySupervisionDto(result);
        countDto.setMaintainDto(result2);
        countDto.setElectromechanicalDto(result3);
        countDto.setTollFeeDto(tollFeeDto);*/
        return JsonResult.ok(countDto);
    }

    @GetMapping("/rescueDetail")
    @ApiOperation("安监救援详情")
    public JsonResult<List<RescueDetailDto>> getRescueDetail(){
        /*List<RescueDetailDto> result = new ArrayList<>();
        CacheRescueDetail cache = RedisCacheConvertUtils.getCache(CacheRescueDetail.class);
        List<SafPointDto> accidentPoint = cache.getAccidentPoint();
        for (SafPointDto dto : accidentPoint) {
            RescueDetailDto rescueDetailDto = new RescueDetailDto();
            rescueDetailDto.setType("1");
            rescueDetailDto.setSectionCode(dto.getSectionCode());
            rescueDetailDto.setSectionName(dto.getSectionName());
            rescueDetailDto.setLongitude(dto.getLongitude());
            rescueDetailDto.setLatitude(dto.getLatitude());
            rescueDetailDto.setStatus(dto.getStatus());
            result.add(rescueDetailDto);
        }
        List<SafPointDto> troublePoint = cache.getTroublePoint();
        for (SafPointDto dto : troublePoint) {
            RescueDetailDto rescueDetailDto = new RescueDetailDto();
            rescueDetailDto.setType("2");
            rescueDetailDto.setSectionCode(dto.getSectionCode());
            rescueDetailDto.setSectionName(dto.getSectionName());
            rescueDetailDto.setLongitude(dto.getLongitude());
            rescueDetailDto.setLatitude(dto.getLatitude());
            rescueDetailDto.setStatus(dto.getStatus());
            result.add(rescueDetailDto);
        }*/

        List<RescueDetailDto> result = new ArrayList<>();
        List<RescueDetailDto> accidentPoint = new ArrayList<>();
        List<RescueDetailDto> troublePoint = new ArrayList<>();
        RescueDetailDto dto = new RescueDetailDto("1","金抚","200R50046360791000","116.31995637051689","27.960477044132954","1");
        RescueDetailDto dto2 = new RescueDetailDto("2","金抚","200R50046360791000","116.31995637051689","27.960477044132954","1");
        accidentPoint.add(dto);
        accidentPoint.add(dto);
        troublePoint.add(dto2);
        result.addAll(accidentPoint);
        result.addAll(troublePoint);
        return JsonResult.ok(result);
    }


    @GetMapping("/rescueCar")
    @ApiOperation("安监救援车辆")
    public JsonResult<List<RescueCarDto>> getRescueCar(){
        /*Map<String, CacheRescueCar> cacheToMap = RedisCacheConvertUtils.getCacheToMap(CacheRescueCar.class);
        List<RescueCarDto> result = new ArrayList<>();
        for (String key:cacheToMap.keySet()) {
            RescueCarDto rescueCarDto = new RescueCarDto();
            rescueCarDto.setCarNo(key);
            rescueCarDto.setOrgCode(cacheToMap.get(key).getOrgCode());
            rescueCarDto.setOrgName(cacheToMap.get(key).getOrgName());
            rescueCarDto.setLongitude(cacheToMap.get(key).getLongitude());
            rescueCarDto.setLatitude(cacheToMap.get(key).getLatitude());
            rescueCarDto.setAngle(cacheToMap.get(key).getAngle());
            rescueCarDto.setStatus(cacheToMap.get(key).getStatus());
            result.add(rescueCarDto);
        }*/

        List<RescueCarDto> result = new ArrayList<>();
        RescueCarDto rescueCarDto = new RescueCarDto("赣A6666","金抚","200R50046360791000","116.31995637051689","27.960477044132954","45","1");
        result.add(rescueCarDto);
        return JsonResult.ok(result);
    }




}
