package com.kingroad.brainui.pc.bigScreen.controller;

import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.pc.bigScreen.dto.*;
import com.kingroad.brainui.pc.cacheEntity.basics.*;
import com.kingroad.brainui.pc.cacheEntity.basics.inside.DutyInfoDto;
import com.kingroad.brainui.pc.cacheEntity.basics.inside.MonitorStatisticDto;
import com.kingroad.brainui.pc.cacheEntity.business.CacheConstructManage;
import com.kingroad.brainui.pc.cacheEntity.business.CacheEquipmentOnline;
import com.kingroad.brainui.pc.cacheEntity.business.CacheInvestmentProgress;
import com.kingroad.brainui.pc.cacheEntity.business.CacheNewConstructManage;
import com.kingroad.brainui.pc.cacheEntity.section.SectionYdStatistic;
import com.kingroad.brainui.pc.cacheEntity.servicearea.CacheAllCarFlow;
import com.kingroad.brainui.pc.cacheEntity.toll.CacheScreenAllCarFlow;
import com.kingroad.brainui.pc.cacheEntity.toll.CacheTollYDStatistic;
import com.kingroad.brainui.pc.maintain.dto.*;
import com.kingroad.brainui.pc.maintain.service.MaintainService;
import com.kingroad.brainui.pc.monitor.dto.MonitorOnlineDto;
import com.kingroad.brainui.pc.monitor.service.MonitorService;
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
import com.kingroad.brainui.utils.ReflectBeanUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.constraints.NotEmpty;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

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
    private CacheUtil cacheUtil;

    @Autowired
    private ServiceAreaVehicleService serviceAreaVehicleService;

    @Autowired
    private MaintainService maintainService;

    @Autowired
    private MonitorService monitorService;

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

        JSONObject jsonByHash = cacheUtil.getJsonByHash("CACHE_PC_SCREEN_CAR_FLOW_" + new SimpleDateFormat("yyyyMMdd").format(new Date()));
        CacheScreenAllCarFlow cache = jsonByHash.toJavaObject(CacheScreenAllCarFlow.class);

        double carFlow = Double.parseDouble(cache.getCarFlow());
        double truckFlow = Double.parseDouble(cache.getTruckFlow());
        double flow = carFlow + truckFlow;
        DecimalFormat decimalFormat = new DecimalFormat("0.0");
        String car = (decimalFormat.format(carFlow * 10 / flow));
        String truck = (decimalFormat.format(truckFlow * 10 / flow));


        BigScreenLeftFlowDataDto bigScreenLeftFlowDataDto = new BigScreenLeftFlowDataDto();
        bigScreenLeftFlowDataDto.setCarFlow(cache.getCarFlow());
        bigScreenLeftFlowDataDto.setDayFlow(String.valueOf(Integer.parseInt(cache.getCarFlow()) + Integer.parseInt(cache.getTruckFlow())));
        bigScreenLeftFlowDataDto.setEtcFlow(cache.getEtcFlow());
        bigScreenLeftFlowDataDto.setInProvince(cache.getInJxFlow());
        bigScreenLeftFlowDataDto.setMtcFlow(cache.getMtcFlow());
        bigScreenLeftFlowDataDto.setOutProvince(cache.getOutJxFlow());
        bigScreenLeftFlowDataDto.setProportion(car + ":" + truck);
        bigScreenLeftFlowDataDto.setTollInFlow(cache.getTollInFlow());
        bigScreenLeftFlowDataDto.setTollOutFlow(cache.getTollOutFlow());
        bigScreenLeftFlowDataDto.setTruckFlow(cache.getTruckFlow());
        return JsonResult.ok(bigScreenLeftFlowDataDto);
    }

    @GetMapping("/getYd")
    @ApiOperation("当日拥堵")
    public JsonResult<YdDto> getYd() {
        YdDto result = new YdDto();
        Double sum = 0.0;
        Map<String, List<CacheTollYDStatistic>> cacheListToMap = RedisCacheConvertUtils.getCacheListToMap(CacheTollYDStatistic.class);
        SectionYdStatistic sectionYdStatistic = RedisCacheConvertUtils.getCache(SectionYdStatistic.class);
        for (String key : cacheListToMap.keySet()) {
            List<CacheTollYDStatistic> cacheTollYDStatistics = cacheListToMap.get(key);
            sum += cacheTollYDStatistics.stream().mapToDouble(dto -> dto.getCloseDuration().doubleValue()).sum();
        }
        result.setTollYdNum(cacheListToMap.size() + "");
        result.setTollYdTime(new BigDecimal(sum.toString()).divide(new BigDecimal(60),2,BigDecimal.ROUND_HALF_UP).toString());
        result.setTollPercentage(new BigDecimal(cacheListToMap.size() * 100).divide(new BigDecimal(288),2,BigDecimal.ROUND_HALF_UP).toString());
        result.setSectionYdLong(new BigDecimal(sectionYdStatistic.getCongestLength()).setScale(2,BigDecimal.ROUND_HALF_UP).toString());
        result.setSectionYdTime(new BigDecimal(sectionYdStatistic.getCongestDuration()).setScale(2,BigDecimal.ROUND_HALF_UP).toString());
        result.setSectionPercentage(new BigDecimal(sectionYdStatistic.getPoint()).setScale(2,BigDecimal.ROUND_HALF_UP).toString());
        return JsonResult.ok(result);
    }

    @GetMapping("/getSectionYd")
    @ApiOperation("路段拥堵")
    public JsonResult<SectionYdDto> getSectionYd() {
        SectionYdDto result = new SectionYdDto();
        List<SectionYdTimeRank> collect = RedisCacheConvertUtils.getCacheToMap(SectionYdTimeRank.class).values().stream()
                .sorted(Comparator.comparing(x -> x.getRank()))
                .filter(x -> x.getDuration().compareTo(new BigDecimal("0")) != 0)
                .collect(Collectors.toList());
        final BigDecimal[] bigDecimal = {new BigDecimal("0")};
        final Integer[] num = {0};
        collect.forEach(dto -> {
            /*dto.setDuration(dto.getDuration().multiply(new BigDecimal("60")).setScale(0,BigDecimal.ROUND_DOWN));*/
            bigDecimal[0] = bigDecimal[0].add(dto.getDuration());
            if (dto.getDuration().compareTo(new BigDecimal("0")) == 1){
                num[0]++;
            }
            dto.setDurationString(getHM(dto.getDuration()));
        });
        result.setYdList(collect);
        result.setYdTotalTime(bigDecimal[0].divide(new BigDecimal("60"),2,BigDecimal.ROUND_DOWN).toString());
        result.setYdTotalNum(num[0].toString());
        return JsonResult.ok(result);
    }

    public String getHM(BigDecimal num){
        String hour = num.divide(new BigDecimal("60"), 0, BigDecimal.ROUND_DOWN).toString();
        String minute = num.remainder(new BigDecimal("60")).toString();
        return "0".equals(hour)?minute+"分钟":hour+"小时"+minute+"分钟";
    }


    @GetMapping("/getMaintainStatistics")
    @ApiOperation("获取土建养护统计")
    public JsonResult<MaintainDto> getMaintainStatistics(){
        return JsonResult.ok(this.maintainService.getBigScreenMaintainStatistics());
    }


    @GetMapping("/getMaintainInfoList")
    @ApiOperation("获取养护信息")
    public JsonResult<MaintainInfoDto> getMaintainInfoList(){
        MaintainInfoDto maintainInfoDto = new MaintainInfoDto();
        maintainInfoDto.setPatrolCarList(this.maintainService.getMaintainCar());
        maintainInfoDto.setMaintainRepairDetailList(this.maintainService.getRepairDetail());
        return JsonResult.ok(maintainInfoDto);
    }

    @GetMapping("/getMaintainCarDetails")
    @ApiOperation("获取养护车辆详情")
    public JsonResult<PatrolCarDto> getMaintainCarDetails(@Validated MaintainParam param){
        String patrolCar = param.getPatrolCar();
        return JsonResult.ok(this.maintainService.getMaintainCarDetail(patrolCar));
    }


    @GetMapping("/getMaintainRepairDetails")
    @ApiOperation("获取维修作业点详情")
    public JsonResult<MaintainRepairDetailDto> getMaintainRepairDetails(String maintainId){
        if(StrUtil.isEmpty(maintainId)){
            return JsonResult.error("参数不能为空");
        }
        return JsonResult.ok(this.maintainService.getRepairDetailDetail(maintainId));
    }

    @GetMapping("/getEquipmentOnline")
    @ApiOperation("获取设备的在线率")
    public JsonResult<EquipmentOnlineDto> getEquipmentOnline(){
        return JsonResult.ok(this.maintainService.getEquipmentOnline());
    }


    @GetMapping("/getMonitorOnlineStatistic")
    @ApiOperation("获取监控在线率")
    public JsonResult<MonitorOnlineDto> getMonitorOnlineStatistic(){
        return JsonResult.ok(this.monitorService.getMonitorOnlineStatistic());
    }


    @GetMapping("/getPartyConstruct")
    @ApiOperation("获取党建信息")
    public JsonResult<PartyConstructDto> getPartyConstruct(){
        PartyConstructCache partyConstructCache = RedisCacheConvertUtils.getCache(PartyConstructCache.class);
        return JsonResult.ok(ReflectBeanUtil.copy(partyConstructCache, PartyConstructDto.class));
    }

    @GetMapping("/newConstruct")
    @ApiOperation("新建管工程")
    public JsonResult<NewConstructManageDto> getNewConstruct() {
        CacheNewConstructManage cache = RedisCacheConvertUtils.getCache(CacheNewConstructManage.class);
        return JsonResult.ok(ReflectBeanUtil.copy(cache, NewConstructManageDto.class));
    }

}
