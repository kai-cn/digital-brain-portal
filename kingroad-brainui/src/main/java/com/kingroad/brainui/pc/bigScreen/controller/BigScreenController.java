package com.kingroad.brainui.pc.bigScreen.controller;

import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.pc.bigScreen.dto.*;
import com.kingroad.brainui.pc.cacheEntity.basics.*;
import com.kingroad.brainui.pc.cacheEntity.basics.inside.BoundaryFlowDto;
import com.kingroad.brainui.pc.cacheEntity.basics.inside.CityFlowDto;
import com.kingroad.brainui.pc.cacheEntity.basics.inside.DutyInfoDto;
import com.kingroad.brainui.pc.cacheEntity.basics.inside.inside.DayFlowsDto;
import com.kingroad.brainui.pc.cacheEntity.basics.inside.inside.HourFlowDto;
import com.kingroad.brainui.pc.cacheEntity.basics.inside.inside.YearFlowDto;
import com.kingroad.brainui.pc.cacheEntity.business.*;
import com.kingroad.brainui.pc.cacheEntity.section.SectionYdStatistic;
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
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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

    @GetMapping("/getHighwayAssets/info")
    @ApiOperation("(无缓存)公路资产-桥梁基础信息、技术状况评定")
    public JsonResult<List<CacheBridgeInfo>> getHighwayAssetsInfo() {
        List<CacheBridgeInfo> bridgeInfoList = new ArrayList<>();
        Map<String, CacheBridgeInfo> cacheToMap = RedisCacheConvertUtils.getCacheToMap(CacheBridgeInfo.class);
        cacheToMap.forEach((k,v) -> {
            CacheBridgeInfo cacheBridgeInfo = cacheToMap.get(k);
            bridgeInfoList.add(cacheBridgeInfo);
        });

        /*String[] pic = {"a.jpg","b.jpg"};
        CacheBridgeInfo cacheBridgeInfo = new CacheBridgeInfo("G123123123213","高架桥","南昌西管理中心","03800000","116.31995637051689","27.960477044132954","金抚","K398+333","主线桥","一类桥","9000KM","2011.09","公路I级","2011.09","定期检查","2类","1类","2类","2类",pic);
        CacheBridgeInfo cacheBridgeInfo2 = new CacheBridgeInfo("G123123123214","高架桥2","南昌管理中心","03800001","120.31995637051689","30.960477044132954","金抚","K398+333","主线桥","一类桥","9000KM","2011.09","公路I级","2011.09","定期检查","2类","1类","2类","2类",pic);
        bridgeInfoList.add(cacheBridgeInfo);
        bridgeInfoList.add(cacheBridgeInfo2);*/
        return JsonResult.ok(bridgeInfoList);
    }

    @GetMapping("/getCarFlowData/{key}")
    @ApiOperation("全路网车流量")
    public JsonResult<FlowCacheDto> getCarFlowData(@ApiParam("1:中秋,2:清明,3:五一,4:春节,5:国庆,6:端午,7:元旦") @PathVariable int key){
        FlowCacheDto result = new FlowCacheDto();
        CarFlowCache cache = RedisCacheConvertUtils.getCache(CarFlowCache.class);
        List<CacheHolDayFlow> holDayFlowData = getHolDayFlowData(key);
        List<CacheHolDayFlow> holDayFlowList = ReflectBeanUtil.copyList(holDayFlowData, CacheHolDayFlow.class);

        List<HourFlowDto> hourFlows = cache.getDailyCache().getHourFlows();
        List<DayFlowsDto> dayFlows = cache.getMonthlyCache().getDayFlows();
        List<YearFlowDto> yearlyCache = cache.getYearlyCache();
        List<FlowCacheDaliy> daliyList = ReflectBeanUtil.copyList(hourFlows, FlowCacheDaliy.class);
        List<FlowCacheMonthly> monthlyList = ReflectBeanUtil.copyList(dayFlows, FlowCacheMonthly.class);
        List<FlowCacheYearly> yearlyList = ReflectBeanUtil.copyList(yearlyCache, FlowCacheYearly.class);

        result.setDaliys(daliyList);
        result.setMonthlies(monthlyList);
        result.setYearlies(yearlyList);
        result.setHolDayFlows(holDayFlowList);
        return JsonResult.ok(result);
    }

    @GetMapping("/getHolDayFlowData")
    @ApiOperation("全路网车流量(节假日)")
    public List<CacheHolDayFlow> getHolDayFlowData(int key){
        String holDayKey = null;
        int dayCount = 0;
        switch(key){
            case 1:
                holDayKey = "中秋_5";
                dayCount = 3; break;
            case 2:
                holDayKey = "清明_2";
                dayCount = 3; break;
            case 3:
                holDayKey = "五一_3";
                dayCount = 7; break;
            case 4:
                holDayKey = "春节_1";
                dayCount = 9; break;
            case 5:
                holDayKey = "国庆_6";
                dayCount = 9; break;
            case 6:
                holDayKey = "端午_4";
                dayCount = 4; break;
            case 7:
                holDayKey = "元旦_0";
                dayCount = 5; break;
        }
        List<CacheHolDayFlow> resultList = new ArrayList<>();
        Map<String, List<CacheHolDayFlow>> cacheToMap = RedisCacheConvertUtils.getCacheListToMap(CacheHolDayFlow.class);
        String finalHolDayKey = holDayKey;
        int finalDayCount = dayCount;
        cacheToMap.keySet().forEach(k -> {
            if(finalHolDayKey.equals(k)){
                List<CacheHolDayFlow> list = cacheToMap.get(k);
                //前一天,第一天...,后一天
                for (int i = 0; i < list.size(); i++) {
                    String day = null;
                    switch (i){
                        case 0:
                            day = "前一天"; break;
                        case 3:
                        case 4:
                        case 5:
                        case 7:
                        case 9:
                            day = "后一天"; break;
                        default:
                            log.error("");
                            break;
                    }
                    list.get(i).setDate(day);
                }
                resultList.addAll(list);
            }
        });
        return resultList;
    }

    @GetMapping("/getBoundaryCityFlowRankData")
    @ApiOperation("路网动态-省界总及出入口车流量")
    public JsonResult<BoundaryCityFlowRankCache> getBoundaryCityFlowRankData(){
        BoundaryCityFlowRankCache result = new BoundaryCityFlowRankCache();
        BoundaryCityFlowRankCache cache = RedisCacheConvertUtils.getCache(BoundaryCityFlowRankCache.class);
        List<BoundaryFlowDto> boundaryFlowDtos = cache.getBoundaryFlowList();
        List<CityFlowDto> cityFlowDtos = cache.getCityFlowList();

        result.setBoundaryFlowList(boundaryFlowDtos);
        result.setCityFlowList(cityFlowDtos);
        return JsonResult.ok(result);
    }

    @GetMapping("/getManageCenterFlowRankData")
    @ApiOperation("路网动态-中心车流量")
    public JsonResult<List<ManageCenterFlowRankCache>> getManageCenterFlowRankData(){
        List<ManageCenterFlowRankCache> result = new ArrayList<>();
        Map<String, ManageCenterFlowRankCache> cacheToMap = RedisCacheConvertUtils.getCacheToMap(ManageCenterFlowRankCache.class);
        cacheToMap.forEach((k,v) -> {
            ManageCenterFlowRankCache cache = cacheToMap.get(k);
            result.add(cache);
        });
        return JsonResult.ok(result);
    }

    @GetMapping("/getSafetySupervisionData")
    @ApiOperation("车辆救援")
    public JsonResult<CacheSafetySupervision> getSafetySupervisionData(){
        CacheSafetySupervision cache = RedisCacheConvertUtils.getCache(CacheSafetySupervision.class);
        return JsonResult.ok(cache);
    }

    @GetMapping("/GantryBlockMileagesData")
    @ApiOperation("区间车速")
    public JsonResult<CacheGantryBlockMileages> getGantryBlockMileagesData(){
        CacheGantryBlockMileages cache = RedisCacheConvertUtils.getCache(CacheGantryBlockMileages.class);
        return JsonResult.ok(cache);
    }

    @GetMapping("/getCurrentCarFlowData")
    @ApiOperation("实时路况(当日出、入口车流量)")
    public JsonResult<CacheCarFlow> getCurrentCarFlowData(){
        CacheCarFlow cache = RedisCacheConvertUtils.getCache(CacheCarFlow.class);
        return JsonResult.ok(cache);
    }

    @GetMapping("/getCurrentCarFlowSectionData")
    @ApiOperation("实时路况(区间车速描点示意道路拥堵情况及区间车速详情)")
    public JsonResult<List<CacheGantryRangeSpeed>> getCurrentCarFlowSectionData(){
        List<CacheGantryRangeSpeed> result = new ArrayList<>();
//        JSONObject cache_gantry_range_speed = cacheUtil.getJsonByHash("CACHE_GANTRY_RANGE_SPEED");
//        Object paths = cache_gantry_range_speed.get("paths");
        Map<String, CacheGantryRangeSpeed> cacheToMap = RedisCacheConvertUtils.getCacheToMap(CacheGantryRangeSpeed.class);
        cacheToMap.forEach((k,v) -> {
            CacheGantryRangeSpeed cacheGantryRangeSpeed = cacheToMap.get(k);
            result.add(cacheGantryRangeSpeed);
        });
        return JsonResult.ok(result);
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
