package com.kingroad.brainui.pc.safetySupervision.controller;

import com.kingroad.brainui.pc.cacheEntity.business.CacheElectromechanical;
import com.kingroad.brainui.pc.cacheEntity.business.CacheMaintain;
import com.kingroad.brainui.pc.cacheEntity.business.CacheSafetySupervision;
import com.kingroad.brainui.pc.cacheEntity.toll.CacheTollFee;
import com.kingroad.brainui.pc.electromechanical.dto.ElectromechanicalDto;
import com.kingroad.brainui.pc.maintain.dto.MaintainDto;
import com.kingroad.brainui.pc.safetySupervision.dto.CountDto;
import com.kingroad.brainui.pc.safetySupervision.dto.SafetySupervisionDto;
import com.kingroad.brainui.pc.tollAge.dto.TollFeeDto;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import com.kingroad.brainui.utils.ReflectBeanUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@Api(tags = "pc底部数据")
@RestController
@RequestMapping("pc")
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
        CacheTollFee cache4 = RedisCacheConvertUtils.getCache(CacheTollFee.class);

        ReflectBeanUtil.copy(cache,SafetySupervisionDto.class);

        result2.setStatistics(cache2.getStatistics());
        result2.setRoad(cache2.getRoad());
        result2.setBridge(cache2.getBridge());
        result2.setTunnel(cache2.getTunnel());

        result3.setStatistics(cache3.getStatistics());
        result3.setBreakdownDetail(cache3.getBreakdownDetail());

        tollFeeDto.setYesterdayFee(cache4.getYesterdayFee().toString());
        tollFeeDto.setTollTop1(cache4.getTollTop1());
        tollFeeDto.setTollTop1Fee(cache4.getTollTop1Fee().toString());
        tollFeeDto.setSectionTop1(cache4.getSectionTop1());
        tollFeeDto.setSectionTop1Fee(cache4.getSectionTop1Fee().toString());
        tollFeeDto.setEtcFee(cache4.getEtcFee().toString());
        tollFeeDto.setOtherFee(cache4.getOtherFee().toString());
        tollFeeDto.setUpOrDown(cache4.getUpOrDown().toString());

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




}
