package com.kingroad.brainui.pc.bigScreen.controller;

import com.kingroad.brainui.pc.bigScreen.dto.YdDto;
import com.kingroad.brainui.pc.cacheEntity.basics.CacheDutyInfo;
import com.kingroad.brainui.pc.cacheEntity.basics.RoadAsserCache;
import com.kingroad.brainui.pc.cacheEntity.basics.inside.DutyInfoDto;
import com.kingroad.brainui.pc.cacheEntity.business.CacheConstructManage;
import com.kingroad.brainui.pc.cacheEntity.business.CacheEquipmentOnline;
import com.kingroad.brainui.pc.cacheEntity.business.CacheInvestmentProgress;
import com.kingroad.brainui.pc.cacheEntity.section.SectionYdStatistic;
import com.kingroad.brainui.pc.cacheEntity.servicearea.CacheAllCarFlow;
import com.kingroad.brainui.pc.cacheEntity.toll.CacheScreenAllCarFlow;
import com.kingroad.brainui.pc.cacheEntity.toll.CacheTollYDStatistic;
import com.kingroad.brainui.pc.safetySupervision.dto.BigScreenConstructDto;
import com.kingroad.brainui.pc.safetySupervision.dto.BigScreenInvestmentDto;
import com.kingroad.brainui.pc.safetySupervision.dto.BigScreenOnlineDto;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaPopupVehicleDto;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaRightBoardDto;
import com.kingroad.brainui.pc.servicearea.service.ServiceAreaService;
import com.kingroad.brainui.pc.servicearea.service.ServiceAreaVehicleService;
import com.kingroad.brainui.pc.tollAge.dto.BigScreenLeftFlowDataDto;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.text.DecimalFormat;
import java.util.List;
import java.util.Map;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/12/15 09:15
 */
@Slf4j
@Api(tags = "大屏首页")
@RestController
@RequestMapping("bigScreen")
public class BigScreenController {

    @Autowired
    private ServiceAreaService service;

    @Autowired
    private ServiceAreaVehicleService serviceAreaVehicleService;

    @GetMapping("/getHighwayAssets")
    @ApiOperation("公路资产")
    public JsonResult<RoadAsserCache> getHighwayAssets() {
        RoadAsserCache cache = RedisCacheConvertUtils.getCache(RoadAsserCache.class);
        return JsonResult.ok(cache);
    }

    @GetMapping("/getPersonnelOnDuty")
    @ApiOperation("值班人员")
    public JsonResult<List<DutyInfoDto>> getPersonnelOnDuty() {
        CacheDutyInfo cache = RedisCacheConvertUtils.getCache(CacheDutyInfo.class);
        List<DutyInfoDto> jt = cache.getJt();
        List<DutyInfoDto> lw = cache.getLw();
        jt.addAll(lw);
        return JsonResult.ok(jt);
    }

    @GetMapping("/getServiceOperate")
    @ApiOperation("右侧服务区运营")
    public JsonResult<ServiceAreaRightBoardDto> getServiceOperate() {
        ServiceAreaRightBoardDto serviceAreaRightBoardDto = service.rightBoard();
        return JsonResult.ok(serviceAreaRightBoardDto);
    }

    @GetMapping("/getBigScreenVehicle")
    @ApiOperation("左下两客一危")
    public JsonResult<ServiceAreaPopupVehicleDto> getBigScreenVehicle() {
        ServiceAreaPopupVehicleDto bigScreenVehicle = serviceAreaVehicleService.getBigScreenVehicle();
        return JsonResult.ok(bigScreenVehicle);
    }

    @GetMapping("/online")
    @ApiOperation("大屏机电养护在线率")
    public JsonResult<BigScreenOnlineDto> getOnline() {
        CacheEquipmentOnline cache = RedisCacheConvertUtils.getCache(CacheEquipmentOnline.class);
        BigScreenOnlineDto result = new BigScreenOnlineDto();
        result.setGantryOnlinRate(cache.getGantryOnlinRate());
        result.setLaneOnlinRate(cache.getLaneOnlinRate());
        result.setBoardOnlinRate(cache.getBoardOnlinRate());
        result.setVedioOnlinRate(cache.getVedioOnlinRate());

        /*BigScreenOnlineDto result = new BigScreenOnlineDto();
        result.setGantryOnlinRate("87.7%");
        result.setLaneOnlinRate("72.4%");
        result.setBoardOnlinRate("93.8%");
        result.setVedioOnlinRate("68.5%");*/
        return JsonResult.ok(result);
    }


    @GetMapping("/construct")
    @ApiOperation("大屏建管工程")
    public JsonResult<BigScreenConstructDto> getConstruct() {
        CacheConstructManage cache = RedisCacheConvertUtils.getCache(CacheConstructManage.class);
        BigScreenConstructDto result = new BigScreenConstructDto();
        result.setTotalMileage(cache.getTotalMileage());
        result.setProposeNum(cache.getProposeConstruct());
        result.setUnderConstruct(cache.getUnderConstruct());

        /*BigScreenConstructDto result = new BigScreenConstructDto();
        ConstructManageDto constructDetailDto = new ConstructManageDto("3", "3", "0");
        result.setTotalMileage("1076");
        result.setProposeNum(constructDetailDto);
        result.setUnderConstruct(constructDetailDto);*/
        return JsonResult.ok(result);
    }


    @GetMapping("/investment")
    @ApiOperation("大屏投资进度")
    public JsonResult<BigScreenInvestmentDto> getInvestment() {
        CacheInvestmentProgress cache = RedisCacheConvertUtils.getCache(CacheInvestmentProgress.class);
        BigScreenInvestmentDto result = new BigScreenInvestmentDto();
        result.setTotalInvestmentAmount(cache.getTotalInvestmentAmount());
        result.setMonthInvestmentAmountDto(cache.getMonthInvestmentAmount());

        /*List<MonthInvestmentAmountDto> list = new ArrayList<>();
        MonthInvestmentAmountDto dto1 = new MonthInvestmentAmountDto("一月", "90");
        MonthInvestmentAmountDto dto2 = new MonthInvestmentAmountDto("二月", "100");
        MonthInvestmentAmountDto dto3 = new MonthInvestmentAmountDto("三月", "20");
        MonthInvestmentAmountDto dto4 = new MonthInvestmentAmountDto("四月", "50");
        MonthInvestmentAmountDto dto5 = new MonthInvestmentAmountDto("五月", "80");
        MonthInvestmentAmountDto dto6 = new MonthInvestmentAmountDto("六月", "60");
        MonthInvestmentAmountDto dto7 = new MonthInvestmentAmountDto("七月", "90");
        MonthInvestmentAmountDto dto8 = new MonthInvestmentAmountDto("八月", "100");
        MonthInvestmentAmountDto dto9 = new MonthInvestmentAmountDto("九月", "20");
        MonthInvestmentAmountDto dto10 = new MonthInvestmentAmountDto("十月", "50");
        MonthInvestmentAmountDto dto11 = new MonthInvestmentAmountDto("十一月", "80");
        MonthInvestmentAmountDto dto12 = new MonthInvestmentAmountDto("十二月", "60");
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
        result.setMonthInvestmentAmountDto(list);*/
        return JsonResult.ok(result);
    }

    @GetMapping("/leftFlowData")
    @ApiOperation("全路网当日车流量")
    public JsonResult<BigScreenLeftFlowDataDto> getBigScreenLeftFlowData() {

//        CacheScreenAllCarFlow cache = RedisCacheConvertUtils.getCache(CacheScreenAllCarFlow.class);
//
//        double carFlow = Double.parseDouble(cache.getCarFlow());
//        double truckFlow = Double.parseDouble(cache.getTruckFlow());
//        double flow = carFlow + truckFlow;
//        DecimalFormat decimalFormat = new DecimalFormat("0.0");
//        String car = (decimalFormat.format(carFlow * 10 / flow));
//        String truck = (decimalFormat.format(truckFlow * 10 / flow));
//
//
//        BigScreenLeftFlowDataDto bigScreenLeftFlowDataDto = new BigScreenLeftFlowDataDto();
//        bigScreenLeftFlowDataDto.setCarFlow(cache.getCarFlow());
//        bigScreenLeftFlowDataDto.setDayFlow(cache.getCarFlow() + cache.getTruckFlow());
//        bigScreenLeftFlowDataDto.setEtcFlow(cache.getEtcFlow());
//        bigScreenLeftFlowDataDto.setInProvince(cache.getInJxFlow());
//        bigScreenLeftFlowDataDto.setMtcFlow(cache.getMtcFlow());
//        bigScreenLeftFlowDataDto.setOutProvince(cache.getOutJxFlow());
//        bigScreenLeftFlowDataDto.setProportion(car + ":" + truck);
//        bigScreenLeftFlowDataDto.setTollInFlow(cache.getTollInFlow());
//        bigScreenLeftFlowDataDto.setTollOutFlow(cache.getTollOutFlow());
//        bigScreenLeftFlowDataDto.setTruckFlow(cache.getTruckFlow());

        CacheAllCarFlow cache = RedisCacheConvertUtils.getCache(CacheAllCarFlow.class);
        int carFlow = 2987776;
        int truckFlow = 1324335;
        int flow = 4312111;
        DecimalFormat decimalFormat = new DecimalFormat("0.0");

        String car = (decimalFormat.format((double) carFlow * 10 / (double) flow));
        String truck = (decimalFormat.format((double) truckFlow * 10 / (double) flow));
        BigScreenLeftFlowDataDto bigScreenLeftFlowDataDtoTest = new BigScreenLeftFlowDataDto();
        bigScreenLeftFlowDataDtoTest.setDayFlow(cache.getCurPassFlow() + cache.getCurServFlow());
        bigScreenLeftFlowDataDtoTest.setCarFlow(String.valueOf(carFlow));
        bigScreenLeftFlowDataDtoTest.setTruckFlow(String.valueOf(truckFlow));
        bigScreenLeftFlowDataDtoTest.setProportion(car + ":" + truck);
        bigScreenLeftFlowDataDtoTest.setInProvince("234325");
        bigScreenLeftFlowDataDtoTest.setOutProvince("126854");
        bigScreenLeftFlowDataDtoTest.setTollInFlow("453214");
        bigScreenLeftFlowDataDtoTest.setTollOutFlow("345356");
        bigScreenLeftFlowDataDtoTest.setEtcFlow("2608976");
        bigScreenLeftFlowDataDtoTest.setMtcFlow("1632423");
        return JsonResult.ok(bigScreenLeftFlowDataDtoTest);
    }

    @GetMapping("/getYd")
    @ApiOperation("当日拥堵")
    public JsonResult<YdDto> getYd() {
        YdDto result = new YdDto();
        Double sum = 0.0;
        Map<String, List<CacheTollYDStatistic>> cacheListToMap = RedisCacheConvertUtils.getCacheListToMap(CacheTollYDStatistic.class);
        SectionYdStatistic sectionYdStatistic = RedisCacheConvertUtils.getCache(SectionYdStatistic.class);
        for (String key:cacheListToMap.keySet()) {
            List<CacheTollYDStatistic> cacheTollYDStatistics = cacheListToMap.get(key);
            sum += cacheTollYDStatistics.stream().mapToDouble(dto -> dto.getCloseDuration().doubleValue()).sum();
        }
        result.setTollYdNum(cacheListToMap.size()+"");
        result.setTollYdTime((sum/60.0)+"");
        result.setTollPercentage((cacheListToMap.size()*100/288)+"");
        result.setSectionYdLong(sectionYdStatistic.getCongestLength());
        result.setSectionYdTime(sectionYdStatistic.getCongestDuration());
        result.setSectionPercentage(sectionYdStatistic.getPoint());
        return JsonResult.ok(result);
    }
}
