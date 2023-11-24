package com.kingroad.brainui.pc.bigScreen.controller;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.enums.AccidentEnum;
import com.kingroad.brainui.enums.PeriodEnum;
import com.kingroad.brainui.pc.bigScreen.dto.*;
import com.kingroad.brainui.pc.bigScreen.service.IDisPatchService;
import com.kingroad.brainui.pc.cacheEntity.basics.*;
import com.kingroad.brainui.pc.cacheEntity.basics.inside.*;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import com.kingroad.brainui.tool.cache.util.RedisUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Api(tags = "大屏调度云")
@RestController
@RequestMapping("bigScreen/dispatch")
public class DispatchController {

    @Autowired
    private CacheUtil cacheUtil;
    
    @Autowired
    private RedisUtil redisUtil;

    @Value("${rescue.weatherFilter}")
    private String weatherFilter;

    @Autowired
    private PermissionService permissionService;

    @Resource
    private IDisPatchService disPatchService;

    /**
     * 管理里程
     * @return
     */
    @GetMapping("/getManagementMileage")
    @ApiOperation("管理里程")
    public JsonResult<ManagementMileageCache> getManagementMileage() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();

        ManagementMileageCache result =
                RedisCacheConvertUtils.getCacheWithSuffix(() ->
                        RedisCacheConvertUtils.getCache(ManagementMileageCache.class), "_" + orgCode);

        return JsonResult.ok(result);
    }

    /**
     * 救援大队
     * @return
     */
    @GetMapping("/getRescueTeam")
    @ApiOperation("救援大队")
    public JsonResult<RescueTeamCache> getRescueTeam() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();

        RescueTeamCache result =
                RedisCacheConvertUtils.getCacheWithSuffix(() ->
                        RedisCacheConvertUtils.getCache(RescueTeamCache.class), "_" + orgCode);

        return JsonResult.ok(result);
    }

    /**
     * 待命人车
     * @return
     */
    @GetMapping("/getStandbyCarAndPerson")
    @ApiOperation("待命人车")
    public JsonResult<StandbyCarAndPersonCache> getStandbyCarAndPerson() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();

        StandbyCarAndPersonCache result =
                RedisCacheConvertUtils.getCacheWithSuffix(() ->
                        RedisCacheConvertUtils.getCache(StandbyCarAndPersonCache.class), "_" + orgCode);

        return JsonResult.ok(result);
    }

    /**
     * 救援人员构成
     * @return
     */
    @GetMapping("/getRescuePersonComposition")
    @ApiOperation("救援人员构成")
    public JsonResult<RescuePersonCompositionCache> getRescuePersonComposition() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();

        RescuePersonCompositionCache cacheWithSuffix =
                RedisCacheConvertUtils.getCacheWithSuffix(() ->
                        RedisCacheConvertUtils.getCache(RescuePersonCompositionCache.class), "_" + orgCode);

        return JsonResult.ok(cacheWithSuffix);
    }

    /**
     * 救援车辆构成占比
     * @return
     */
    @GetMapping("/getRescueCarComposition")
    @ApiOperation("救援车辆构成占比")
    public JsonResult<RescueCarCompositionCache> getRescueCarComposition() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();

        RescueCarCompositionCache cacheWithSuffix =
                RedisCacheConvertUtils.getCacheWithSuffix(() ->
                        RedisCacheConvertUtils.getCache(RescueCarCompositionCache.class), "_" + orgCode);

        return JsonResult.ok(cacheWithSuffix);
    }

    /**
     * 救援工单概况
     * @param params
     * @return
     */
    @GetMapping("/getRescueWorkOrderCondition")
    @ApiOperation("救援工单概况")
    public JsonResult<List<StagnationPointInfo>> getRescueWorkOrderCondition(@Validated RescueOrderDto params) {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();

        if (StrUtil.isEmpty(params.getCodeType()) || params.getTimeType()==null) {
            return JsonResult.error("请求参数不能为空");
        }

        JSONObject jsonByHash = cacheUtil.getJsonByHashCache(ElectromechanicalConstantPC.CACHE_RESCUE_WORK_ORDER_SUMMARY + "_" + orgCode, params.getCodeType());
        RescueWorkOrderConditionDetail result = jsonByHash.toJavaObject(RescueWorkOrderConditionDetail.class);

        List<StagnationPointInfo> resultList = new ArrayList<>();
        if(BeanUtil.isEmpty(result)){
            resultList.add(new StagnationPointInfo());
            return JsonResult.ok(resultList);
        }

        switch (params.getTimeType()){
            case 1:
                resultList.addAll(result.getStatisticsByYear());
                break;
            case 2:
                resultList.addAll(result.getStatisticsByMonth());
                break;
            case 3:
                resultList.addAll(result.getStatisticsByDay());
                break;
            default:
                return JsonResult.error("日期参数错误");
        }

        return JsonResult.ok(resultList);
    }

    /**
     * 驻点基础数据-列表
     * @return
     */
    @GetMapping("/getStagnationPointData")
    @ApiOperation("驻点基础数据-列表")
    public JsonResult<List<StagnationPoint>> getStagnationPointData(){
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();

        Map<String, StagnationPoint> cacheToMap =
                RedisCacheConvertUtils.getCacheWithSuffix(() ->
                        RedisCacheConvertUtils.getCacheToMap(StagnationPoint.class), "_" + orgCode);

        List<StagnationPoint> resultList = new ArrayList<>();
        cacheToMap.forEach((k, v) -> resultList.add(v));

        return JsonResult.ok(resultList);
    }

    /**
     * 驻点基础数据-详情
     * @param pointId
     * @return
     */
    @GetMapping("/getStagnationPointData/{pointId}")
    @ApiOperation("驻点基础数据-详情")
    public JsonResult<StagnationPointDetail> getStagnationPointDetail(@ApiParam(name = "pointId", value = "驻点id")@PathVariable String pointId){
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();

        StagnationPointDetail rtn = RedisCacheConvertUtils.getCacheWithSuffix(() ->
                RedisCacheConvertUtils.getCacheByKey(pointId, StagnationPointDetail.class), "_" + orgCode);
        if(null != rtn)
        {
            List<PersonConfigDto> personConfigDto = rtn.getPersonConfig();
            Integer personCount = personConfigDto.stream().filter(v -> NumberUtil.isNumber(v.getConfigItemValue()))
                    .map(d -> Integer.parseInt(d.getConfigItemValue())).reduce(0, Integer::sum);
            rtn.setPersonCount(String.valueOf(personCount));
            List<PersonConfigDto> vehicleConfig = rtn.getVehicleConfig();
            Integer vehicleCount = vehicleConfig.stream().filter(v -> NumberUtil.isNumber(v.getConfigItemValue()))
                    .map(d -> Integer.parseInt(d.getConfigItemValue())).reduce(0, Integer::sum);
            rtn.setVehicleCount(String.valueOf(vehicleCount));
            SectionScopeDto serviceScope = rtn.getServiceScope();
            String mileage = serviceScope.getMileage();
            if(StrUtil.isNotEmpty(mileage))
            {
                String k = mileage.replaceAll("K", "").replaceAll("\\+", ".");
                serviceScope.setMileage(k);
            }
            List<SectionDto> temp = serviceScope.getSectionScope();
            List<SectionDto> collect = temp.stream().filter(i -> StrUtil.isNotEmpty(i.getRoadName())).collect(Collectors.toList());
            serviceScope.setSectionScope(collect);
        }
        return JsonResult.ok(rtn);
    }


    /**
     * 救援实时统计数据
     * @return JsonResult
     */
    @GetMapping("/getRealTimeStatistic")
    @ApiOperation("救援实时统计数据")
    public JsonResult<RealTimeStatisticCache> getRealTimeStatistic() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();

        RealTimeStatisticCache result =
                RedisCacheConvertUtils.getCacheWithSuffix(() ->
                        RedisCacheConvertUtils.getCache(RealTimeStatisticCache.class), "_" + orgCode);

        return JsonResult.ok(result);
    }

    /**
     * 频发时段统计
     * @return JsonResult
     */
    @GetMapping("/getFrequentTimeCountCache/{period}")
    @ApiOperation("频发时段统计")
    public JsonResult<Map<String, List<TimeCountDto>>> getFrequentTimeCountCache(@ApiParam(name = "period", value = "year:年,month:月,day:日")@PathVariable String period) {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgLevel = permissionInfo.getOrgLevel();
        String orgCode = permissionInfo.getOrgCode();

        FrequentTimeCountCache result =
                RedisCacheConvertUtils.getCacheWithSuffix(() ->
                        RedisCacheConvertUtils.getCache(FrequentTimeCountCache.class), "_" + orgCode);
        Map<String, List<TimeCountDto>> rtn = new HashMap<>();
        if (null != result) {
            if (PeriodEnum.YEAR.getCode().equals(period)) {
                List<TimeCountDto> countAccidentByYear = result.getCountAccidentByYear();
                List<TimeCountDto> countFaultByYear = result.getCountFaultByYear();
                List<TimeCountDto> countTotalByYear = result.getCountTotalByYear();
                rtn.put(AccidentEnum.ACCIDENT.getCode(), countAccidentByYear);
                rtn.put(AccidentEnum.FAULT.getCode(), countFaultByYear);
                rtn.put(AccidentEnum.TOTAL.getCode(), countTotalByYear);
            } else if (PeriodEnum.MONTH.getCode().equals(period)) {
                List<TimeCountDto> countAccidentByYear = result.getCountAccidentByMonth();
                List<TimeCountDto> countFaultByYear = result.getCountFaultByMonth();
                List<TimeCountDto> countTotalByYear = result.getCountTotalByMonth();
                rtn.put(AccidentEnum.ACCIDENT.getCode(), countAccidentByYear);
                rtn.put(AccidentEnum.FAULT.getCode(), countFaultByYear);
                rtn.put(AccidentEnum.TOTAL.getCode(), countTotalByYear);
            } else if (PeriodEnum.DAY.getCode().equals(period)) {
                List<TimeCountDto> countAccidentByYear = result.getCountAccidentByDay();
                List<TimeCountDto> countFaultByYear = result.getCountFaultByDay();
                List<TimeCountDto> countTotalByYear = result.getCountTotalByDay();
                rtn.put(AccidentEnum.ACCIDENT.getCode(), countAccidentByYear);
                rtn.put(AccidentEnum.FAULT.getCode(), countFaultByYear);
                rtn.put(AccidentEnum.TOTAL.getCode(), countTotalByYear);
            }
        }
        return JsonResult.ok(rtn);
    }

    /**
     * 救援处理时长分布
     * @return JsonResult
     */
    @GetMapping("/getRescueDurDistCache/{period}/{accident}")
    @ApiOperation("救援处理时长分布")
    public JsonResult<List<DurationDisDto>> getRescueDurDistCache(@ApiParam(name = "period", value = "year:年,month:月") @PathVariable String period,
                                                                @ApiParam(name = "accident", value = "accident:事故,fault:故障") @PathVariable String accident) {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();

        RescueDurDistCache result =
                RedisCacheConvertUtils.getCacheWithSuffix(() ->
                        RedisCacheConvertUtils.getCache(RescueDurDistCache.class), "_" + orgCode);

        List<DurationDisDto> rtn = new ArrayList<>();
        if(null != result)
        {
            if (PeriodEnum.YEAR.getCode().equals(period) && AccidentEnum.ACCIDENT.getCode().equals(accident)) {
                rtn = result.getCountByYearWithAccident();
            } else if (PeriodEnum.YEAR.getCode().equals(period) && AccidentEnum.FAULT.getCode().equals(accident)) {
                rtn = result.getCountByYearWithFault();
            } else if (PeriodEnum.MONTH.getCode().equals(period) && AccidentEnum.ACCIDENT.getCode().equals(accident)) {
                rtn = result.getCountByMonthWithAccident();
            } else if (PeriodEnum.MONTH.getCode().equals(period) && AccidentEnum.FAULT.getCode().equals(accident)) {
                rtn = result.getCountByMonthWithFault();
            }
        }
        return JsonResult.ok(rtn);
    }

    /**
     * 重大救援事件类型
     * @return JsonResult
     */
    @GetMapping("/getMajorRescueEventsCache")
    @ApiOperation("重大救援事件类型")
    public JsonResult<MajorRescueEventsCache> getMajorRescueEventsCache() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();

        MajorRescueEventsCache result =
                RedisCacheConvertUtils.getCacheWithSuffix(() ->
                        RedisCacheConvertUtils.getCache(MajorRescueEventsCache.class), "_" + orgCode);

        return JsonResult.ok(result);
    }

    /**
     * 事件车辆类型构成
     * @return JsonResult
     */
    @GetMapping("/getAccidentCountByCarCache/{period}/{accident}")
    @ApiOperation("事件车辆类型构成")
    public JsonResult<List<CarTypeDto>> getAccidentCountByCarCache(@ApiParam(name = "period", value = "year:年,month:月") @PathVariable String period,
                                                                          @ApiParam(name = "accident", value = "accident:事故,fault:故障") @PathVariable String accident) {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();

        AccidentCountByCarCache result =
                RedisCacheConvertUtils.getCacheWithSuffix(() ->
                        RedisCacheConvertUtils.getCache(AccidentCountByCarCache.class), "_" + orgCode);

        List<CarTypeDto> rtn = new ArrayList<>();
        if(null != result)
        {
            if (PeriodEnum.YEAR.getCode().equals(period) && AccidentEnum.ACCIDENT.getCode().equals(accident)) {
                rtn = result.getCountByYearWithAccident();
            } else if (PeriodEnum.YEAR.getCode().equals(period) && AccidentEnum.FAULT.getCode().equals(accident)) {
                rtn = result.getCountByYearWithFault();
            } else if (PeriodEnum.MONTH.getCode().equals(period) && AccidentEnum.ACCIDENT.getCode().equals(accident)) {
                rtn = result.getCountByMonthWithAccident();
            } else if (PeriodEnum.MONTH.getCode().equals(period) && AccidentEnum.FAULT.getCode().equals(accident)) {
                rtn = result.getCountByMonthWithFault();
            }
        }
        return JsonResult.ok(rtn);
    }

    /**
     * 频发路段统计
     * @return JsonResult
     */
    @GetMapping("/getFrequentSectionCountCache/{period}/{accident}")
    @ApiOperation("频发路段统计")
    public JsonResult<List<SectionCountDto>> getFrequentSectionCountCache(@ApiParam(name = "period", value = "year:年,month:月") @PathVariable String period,
                                                                          @ApiParam(name = "accident", value = "accident:事故,fault:故障") @PathVariable String accident) {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();

        FrequentSectionCountCache result =
                RedisCacheConvertUtils.getCacheWithSuffix(() ->
                        RedisCacheConvertUtils.getCache(FrequentSectionCountCache.class), "_" + orgCode);

        List<SectionCountDto> rtn = new ArrayList<>();
        if(null != result)
        {
            if (PeriodEnum.YEAR.getCode().equals(period) && AccidentEnum.ACCIDENT.getCode().equals(accident)) {
                rtn = result.getCountByYearWithAccident();
                if(CollectionUtil.isNotEmpty(rtn))
                {
                    rtn.sort((o1, o2) -> (Integer.parseInt(o1.getTheNum()) >= Integer.parseInt(o2.getTheNum()) ? -1 : 1));
                }
            } else if (PeriodEnum.YEAR.getCode().equals(period) && AccidentEnum.FAULT.getCode().equals(accident)) {
                rtn = result.getCountByYearWithFault();
                if(CollectionUtil.isNotEmpty(rtn))
                {
                    rtn.sort((o1, o2) -> (Integer.parseInt(o1.getTheNum()) >= Integer.parseInt(o2.getTheNum()) ? -1 : 1));
                }
            } else if (PeriodEnum.MONTH.getCode().equals(period) && AccidentEnum.ACCIDENT.getCode().equals(accident)) {
                rtn = result.getCountByMonthWithAccident();
                if(CollectionUtil.isNotEmpty(rtn))
                {
                    rtn.sort((o1, o2) -> (Integer.parseInt(o1.getTheNum()) >= Integer.parseInt(o2.getTheNum()) ? -1 : 1));
                }
            } else if (PeriodEnum.MONTH.getCode().equals(period) && AccidentEnum.FAULT.getCode().equals(accident)) {
                rtn = result.getCountByMonthWithFault();
                if(CollectionUtil.isNotEmpty(rtn))
                {
                    rtn.sort((o1, o2) -> (Integer.parseInt(o1.getTheNum()) >= Integer.parseInt(o2.getTheNum()) ? -1 : 1));
                }
            }
        }
        return JsonResult.ok(rtn);
    }

    /**
     * 事故及救援车辆列表
     * @return json
     */
    @ApiOperation("事故及救援车辆列表")
    @GetMapping("/getAccAndRescueCar")
    public JsonResult<List<AccidentEventWithVehicleDto>> getRescueCar() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        List<AccidentEventWithVehicleDto> rtn = disPatchService.getAccidentEventWithVehicle(permissionInfo);
        return JsonResult.ok(rtn);
    }

    /**
     * 救援工单详情
     * @param rescueNo
     * @return
     */
    @ApiOperation("救援工单详情")
    @GetMapping("/getAccAndRescueCarDetail/{rescueNo}")
    public JsonResult<AccidentEventWithVehicleDetailDto> getRescueCarDetail(@ApiParam(name = "rescueNo", value = "救援工单号")@PathVariable String rescueNo)
    {
        AccidentEventWithVehicleDetailDto rtn = new AccidentEventWithVehicleDetailDto();
        if(StrUtil.isNotEmpty(rescueNo))
        {
//            TimeInterval interval = new TimeInterval();
//            interval.start();
            JSONObject rescue = cacheUtil.getJsonByHashCache(ElectromechanicalConstant.CACHE_RESCUE_ORDER_DETAIL, rescueNo);
            if (null != rescue) {
                rtn = rescue.toJavaObject(AccidentEventWithVehicleDetailDto.class);
//                log.info("故障1：" + interval.intervalMs() + "");
                if(null != rtn)
                {
                    String typename = rtn.getTypename();
                    if ("事故".equals(typename)) {
                        rtn.setTypeCode("1");
                    } else if ("故障".equals(typename)) {
                        rtn.setTypeCode("2");
                    }
                    disPatchService.handleDetails(rtn);
                }
            }
            return JsonResult.ok(rtn);
        }else
        {
            return JsonResult.error("救援工单缓存已失效！");
        }
    }

    @ApiOperation("救援工单车载视频详情")
    @GetMapping("/getAccAndRescueCarUrl/{rescueNo}")
    public JsonResult<List<String>> getRescueCarUrl(@ApiParam(name = "rescueNo", value = "救援工单号")@PathVariable String rescueNo)
    {
        List<String> urlList = new ArrayList<>();
        if(StrUtil.isNotEmpty(rescueNo))
        {
            JSONObject rescue = cacheUtil.getJsonByHashCache(ElectromechanicalConstant.CACHE_RESCUE_ORDER_DETAIL, rescueNo);
            if (null != rescue) {
                AccidentEventWithVehicleDetailDto rtn = rescue.toJavaObject(AccidentEventWithVehicleDetailDto.class);
                if(null != rtn)
                {
                    List<DispatchDetailDto> dispath = rtn.getDispath();
                    if (CollectionUtil.isNotEmpty(dispath)) {
                        DispatchDetailDto dto = dispath.get(0);
                        String cp = dto.getDispatchvehiclename();
                        String isFacility = dto.getIsFacility();
                        if("1".equals(isFacility))
                        {
                            urlList = disPatchService.getUrlList(cp);
                        }
                    }
                }
            }
            return JsonResult.ok(urlList);
        }else
        {
            return JsonResult.error("救援工单缓存已失效！");
        }
    }

    /**
     * 天气实况
     * @return
     */
    @ApiOperation("天气实况")
    @GetMapping("/getWeatherInfo")
    public JsonResult<List<WeatherInfoDto>> getWeatherInfo()
    {
        List<JSONObject> o = (List<JSONObject>)redisUtil.get(ElectromechanicalConstant.CACHE_DISTRICTS_WEATHER);
        List<WeatherInfoDto> list = new ArrayList<>();
        if(null != o) {
            List<String> collect = Arrays.stream(weatherFilter.split(",")).collect(Collectors.toList());
            for (JSONObject jsonObject : o) {
                WeatherInfoDto temp = jsonObject.toJavaObject(WeatherInfoDto.class);
                if (!collect.contains(temp.getWeather())) {
                    list.add(temp);
                }
            }
        }
        return JsonResult.ok(list);
    }

    /**
     * 频发路段
     * @return
     */
    @ApiOperation("频发路段")
    @GetMapping("/getFrequentIncident")
    public JsonResult<List<SectionIndDto>> getFrequentIncident()
    {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();

        FreqIncidCache cacheWithSuffix = RedisCacheConvertUtils.getCacheWithSuffix(() ->
                RedisCacheConvertUtils.getCache(FreqIncidCache.class), "_" + orgCode);
        List<SectionIndDto> list = cacheWithSuffix.getList();
        return JsonResult.ok(list);
    }

    /**
     * 隐患排查、隐患整改、隐患排名
     * @return JsonResult
     */
    @ApiOperation("隐患排查、隐患整改、隐患排名数据")
    @GetMapping("/getSafetyHazardInfo")
    public JsonResult<SafetyHazardInfoCache> getSafetyHazardInfo() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();

        SafetyHazardInfoCache cacheWithSuffix = RedisCacheConvertUtils.getCacheWithSuffix(() ->
                RedisCacheConvertUtils.getCache(SafetyHazardInfoCache.class), "_" + orgCode);
        return JsonResult.ok(cacheWithSuffix);
    }

    /**
     * 路损理赔情况
     * @return JsonResult
     */
    @ApiOperation("路损理赔情况")
    @GetMapping("/getRoadDamageClaim")
    public JsonResult<RoadDamageClaimCache> getRoadDamageClaim() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();

        RoadDamageData cacheWithSuffix = RedisCacheConvertUtils.getCacheWithSuffix(() ->
                RedisCacheConvertUtils.getCache(RoadDamageData.class), "_" + orgCode);
        return JsonResult.ok(cacheWithSuffix.getData());
    }

    /**
     * 路损理赔情况
     * @return JsonResult
     */
    @ApiOperation("网络安全信息")
    @GetMapping("/getNetSafeInfo")
    public JsonResult<List<NetSafeInfoCache>> getNetSafeInfo() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();

        List<NetSafeInfoCache> jsonByListCache = RedisCacheConvertUtils.getJsonByListCache(NetSafeInfoCache.class);
        return JsonResult.ok(jsonByListCache);
    }

}
