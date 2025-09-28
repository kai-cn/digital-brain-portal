package com.kingroad.brainui.pc.bigscreen.controller;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.*;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.dtflys.forest.exceptions.ForestRuntimeException;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.enums.HolidayEnum;
import com.kingroad.brainui.pc.bigscreen.dto.*;
import com.kingroad.brainui.pc.bigscreen.service.IDisPatchNewService;
import com.kingroad.brainui.pc.cacheentity.basics.*;
import com.kingroad.brainui.pc.cacheentity.basics.inside.*;
import com.kingroad.brainui.pc.cacheentity.basics.inside.inside.DayFlowsDto;
import com.kingroad.brainui.pc.cacheentity.basics.inside.inside.HourFlowDto;
import com.kingroad.brainui.pc.cacheentity.basics.inside.inside.YearFlowDto;
import com.kingroad.brainui.pc.cacheentity.business.*;
import com.kingroad.brainui.pc.cacheentity.business.inside.MainStatisticsDto;
import com.kingroad.brainui.pc.cacheentity.section.SectionYdStatistic;
import com.kingroad.brainui.pc.cacheentity.toll.CacheScreenAllCarFlow;
import com.kingroad.brainui.pc.cacheentity.toll.CacheTollYDStatistic;
import com.kingroad.brainui.pc.constant.ServiceAreaConstant;
import com.kingroad.brainui.pc.maintain.dto.*;
import com.kingroad.brainui.pc.maintain.service.MaintainService;
import com.kingroad.brainui.pc.monitor.dto.MonitorOnlineDto;
import com.kingroad.brainui.pc.monitor.service.MonitorService;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.pc.safetySupervision.dto.BigScreenConstructDto;
import com.kingroad.brainui.pc.safetySupervision.dto.BigScreenInvestmentDto;
import com.kingroad.brainui.pc.safetySupervision.dto.BigScreenOnlineDto;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaPopupVehicleDto;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaRightBoardDto;
import com.kingroad.brainui.pc.servicearea.service.ServiceAreaService;
import com.kingroad.brainui.pc.servicearea.service.ServiceAreaVehicleService;
import com.kingroad.brainui.pc.tollage.dto.BigScreenLeftFlowDataDto;
import com.kingroad.brainui.pc.tollage.dto.TrafficFlowDto;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import com.kingroad.brainui.utils.EncryptUtils;
import com.kingroad.brainui.utils.ReflectBeanUtil;
import com.kingroad.brainui.web.flow.client.TrafficFlowService;
import com.kingroad.brainui.web.video.util.CameraSignUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Collectors;

/**
 * @author jiaokunpeng
 * @date 2021/12/15 09:15
 */
@Slf4j
@Api(tags = "大屏首页")
@RestController
@RequestMapping("bigScreen")
public class BigScreenController {

    @Resource
    private ServiceAreaService service;

    @Resource
    private CacheUtil cacheUtil;

    @Resource
    private ServiceAreaVehicleService serviceAreaVehicleService;

    @Resource
    private MaintainService maintainService;

    @Resource
    private MonitorService monitorService;

    @Resource
    private PermissionService permissionService;

    @Resource
    private TrafficFlowService trafficFlowService;

    @Resource
    private IDisPatchNewService disPatchNewService;

    @GetMapping("/getHighwayAssets")
    @ApiOperation("公路资产-数据统计")
    public JsonResult<RoadAsserCache> getHighwayAssets() {
        RoadAsserCache cache = RedisCacheConvertUtils.getCache(RoadAsserCache.class);
        if(StrUtil.isNotEmpty(cache.getAccount())){
            BigDecimal bigDecimal = new BigDecimal(cache.getAccount());
            BigDecimal decimal = bigDecimal.multiply(new BigDecimal("100")).setScale(2, RoundingMode.HALF_UP);
            cache.setAccount(decimal.toString());
        }
        return JsonResult.ok(cache);
    }

    @GetMapping("/getHighwayAssets/info")
    @ApiOperation("公路资产-桥梁基础信息(列表)")
    public JsonResult<List<BridgeInfoDto>> getHighwayAssetsInfo() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        List<String> sectionCodes = Arrays.asList(permissionInfo.getSectionCode().split(","));

        List<MaintainBridgeInfo> bridgeInfoList = new ArrayList<>();
        Map<String, MaintainBridgeInfo> cacheToMap = RedisCacheConvertUtils.getCacheToMap(MaintainBridgeInfo.class);
        cacheToMap.forEach((k,v) -> {
            MaintainBridgeInfo cacheBridgeInfo = cacheToMap.get(k);
            cacheBridgeInfo.setKeyCode(k);
            cacheBridgeInfo.setBridgeType(v.getBridgeType());
            if(StringUtils.isNotBlank(cacheBridgeInfo.getBridgePicString())){
                String[] split = cacheBridgeInfo.getBridgePicString().split(",");
                for (int i = 0; i < split.length; i++) {
                    if("null".equals(split[i].trim())){
                        split[i] = split[i].replace("null", "").trim();
                    }
                }
                cacheBridgeInfo.setBridgePic(split);
            }
            if(StringUtils.isNotBlank(cacheBridgeInfo.getBridgeType()) && sectionCodes.contains(cacheBridgeInfo.getSectionCode())){
                bridgeInfoList.add(cacheBridgeInfo);
            }
        });
        List<BridgeInfoDto> resultList = ReflectBeanUtil.copyList(bridgeInfoList, BridgeInfoDto.class);
        return JsonResult.ok(resultList);
    }

    @GetMapping("/getHighwayAssets/info/{keyCode}")
    @ApiOperation("公路资产-桥梁基础信息(详情)")
    public JsonResult<MaintainBridgeInfo> getHighwayAssetsDetail(@ApiParam(value = "桥梁编号", required = true) @PathVariable String keyCode) {
        if(StringUtils.isEmpty(keyCode)){
            return JsonResult.error("桥梁编号不能为空");
        }
        MaintainBridgeInfo result = new MaintainBridgeInfo();
        Map<String, MaintainBridgeInfo> cacheToMap = RedisCacheConvertUtils.getCacheToMap(MaintainBridgeInfo.class);
        cacheToMap.forEach((k,v) -> {
            if(keyCode.equals(k)){
                MaintainBridgeInfo cacheBridgeInfo = cacheToMap.get(k);
                if(StringUtils.isNotBlank(cacheBridgeInfo.getBridgePicString())){
                    String[] split = cacheBridgeInfo.getBridgePicString().replace("[", "").replace("]", "").split(",");
                    for (int i = 0; i < split.length; i++) {
                        if("null".equals(split[i].trim())){
                            split[i] = split[i].replace("null", "").trim();
                        }
                    }
                    cacheBridgeInfo.setBridgePic(split);
                }
                ReflectBeanUtil.copy(cacheBridgeInfo,result);
            }
        });
        return JsonResult.ok(result);
    }

    @GetMapping("/getCarFlowData")
    @ApiOperation("全路网车流量(日月年)")
    public JsonResult<FlowCacheDto> getCarFlowData(){
        FlowCacheDto result = new FlowCacheDto();

        //获取权限
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();

        CarFlowCache cache = RedisCacheConvertUtils.getCacheWithSuffix(() -> RedisCacheConvertUtils.getCache(CarFlowCache.class), "_" + orgCode);

        //获取当前时间
        Calendar instance = Calendar.getInstance();
        int monthInt = instance.get(Calendar.MONTH)+1;
        int dayInt = instance.get(Calendar.DAY_OF_MONTH);

        List<HourFlowDto> hourFlows = cache.getDailyCache().getHourFlows();
        List<DayFlowsDto> dayFlows = cache.getMonthlyCache().getDayFlows();
        List<YearFlowDto> yearlyCache = cache.getYearlyCache();
        List<FlowCacheDaliy> daliyList = ReflectBeanUtil.copyList(hourFlows, FlowCacheDaliy.class);
        List<FlowCacheMonthly> monthlyList = ReflectBeanUtil.copyList(dayFlows, FlowCacheMonthly.class);
        List<FlowCacheYearly> yearlyList = ReflectBeanUtil.copyList(yearlyCache, FlowCacheYearly.class);
        String defaultValue = "0";
        daliyList.forEach(o -> {
            o.setTodayFlow(Optional.ofNullable(o.getTodayFlow()).orElse(""));
            if(defaultValue.equals(o.getTodayFlow())) {o.setTodayFlow("");}
            o.setLastDayFlow(Optional.ofNullable(o.getLastDayFlow()).orElse(""));
            if(defaultValue.equals(o.getLastDayFlow())) {o.setLastDayFlow("");}
            o.setLastYearFlow(Optional.ofNullable(o.getLastYearFlow()).orElse(""));
            if(defaultValue.equals(o.getLastYearFlow())) {o.setLastYearFlow("");}
            o.setLastDayPercent(Optional.ofNullable(o.getLastDayPercent()).orElse(""));
            o.setLastYearPercent(Optional.ofNullable(o.getLastYearPercent()).orElse(""));
        });
        monthlyList.forEach(o -> {
            if(dayInt > Integer.parseInt(o.getDay())){
                o.setCurrentFlow(Optional.ofNullable(o.getCurrentFlow()).orElse(""));
                if(defaultValue.equals(o.getCurrentFlow())) {o.setCurrentFlow("");}
            }else{
                o.setCurrentFlow("");
            }
            o.setLastFlow(Optional.ofNullable(o.getLastFlow()).orElse(""));
            if(defaultValue.equals(o.getLastFlow())) {o.setLastFlow("");}
            o.setLastYearFlow(Optional.ofNullable(o.getLastYearFlow()).orElse(""));
            if(defaultValue.equals(o.getLastYearFlow())) {o.setLastYearFlow("");}
            o.setLastPencent(Optional.ofNullable(o.getLastPencent()).orElse(""));
            o.setNetChargeFlows(Optional.ofNullable(o.getNetChargeFlows()).orElse(""));
            if(defaultValue.equals(o.getNetChargeFlows())) {o.setNetChargeFlows("");}
        });
        yearlyList.forEach(o -> {
            if(monthInt > Integer.parseInt(o.getMonth())){
                o.setCurrent(Optional.ofNullable(o.getCurrent()).orElse(""));
                if(defaultValue.equals(o.getCurrent())) {o.setCurrent("");}
            }else{//设置为空
                o.setCurrent("");
            }
            o.setLast(Optional.ofNullable(o.getLast()).orElse(""));
            if(defaultValue.equals(o.getLast())) {o.setLast("");}
        });

        //日流量
        result.setDayPercent(cache.getDailyCache().getDayPercent());
        result.setLastDayFlow(cache.getDailyCache().getLastDayFlow());
        result.setDaliys(daliyList);
        //月流量
        result.setLastMonthTotal(cache.getMonthlyCache().getLastMonthTotal());
        result.setMonthTotalPercent(cache.getMonthlyCache().getMonthTotalPercent());
        result.setMonthAverage(cache.getMonthlyCache().getMonthAverage());
        result.setYearAverage(cache.getMonthlyCache().getYearAverage());
        result.setMonthlies(monthlyList);
        //年流量
        result.setYearlies(yearlyList);
        return JsonResult.ok(result);
    }

    @GetMapping("/getHolDayFlowData/{key}")
    @ApiOperation("全路网车流量(节假日)")
    public JsonResult<List<CacheHolDayFlow>> getHolDayFlowData(@ApiParam(value = "0:春运期间(不包含在最近节假日接口内),1:中秋,2:清明,3:五一,4:春节,5:国庆,6:端午,7:元旦", required = true) @PathVariable int key){
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();

        List<CacheHolDayFlow> resultList = new ArrayList<>();
        Map<String, List<CacheHolDayFlow>> cacheToMap =
                RedisCacheConvertUtils.getCacheWithSuffix(() -> RedisCacheConvertUtils.getCacheListToMap(CacheHolDayFlow.class), "_" + orgCode);

        if(CollectionUtil.isNotEmpty(cacheToMap)){
            Set<String> set = cacheToMap.keySet();
            String holDayKey = "";
            int dayCount = 0;
            if(0 == key)
            {
                JSONObject cyFlow = cacheUtil.getJsonByHash("CACHE_CUNYUN_FLOW");
                TrafficFlowDto currentYearDto = querySpringFestivalTravelData(permissionInfo,"2025-01-14","2025-02-22");

                resultList = handlerSftData(cyFlow, currentYearDto);
                return JsonResult.ok(resultList);
            }
            else {
                String nameByCode = HolidayEnum.getNameByCode(key + "");
                assert nameByCode != null;
                for (String s : set) {
                    if(s.contains(nameByCode))
                    {
                        holDayKey = s;
                        dayCount = cacheToMap.get(s).size()-2; break;
                    }
                }
            }
            //节日名称
            String finalHolDayKey = holDayKey;
            //实际假期天数
            int finalDayCount = dayCount;
            List<CacheHolDayFlow> finalResultList = resultList;
            cacheToMap.keySet().forEach(k -> {
                if(finalHolDayKey.equals(k)){
                    List<CacheHolDayFlow> list = cacheToMap.get(k);
                    for (int i = 0; i < list.size(); i++) {
                        // 替换字段(前一天,第一天...,后一天)
                        String day;
                        if(i == 0)
                        {
                            day = "前一天";
                        } else if (finalDayCount - i < 0)
                        {
                            day = "后一天";
                        }else {
                            day = "第"+ arabicNumToChineseNum(i) +"天";
                        }
                        list.get(i).setDate(day);
                    }
                    finalResultList.addAll(list);
                }
            });
        }
        return JsonResult.ok(resultList);
    }

    /**
     * 获取历史节假日
     *
     * @param year 年份
     * @param key 节假日
     * @return json列表
     */
    @GetMapping("/getHolDayFlowData/{year}/{key}")
    @ApiOperation("全路网车流量(历史节假日)")
    public JsonResult<List<CacheHolDayFlow>> getHolDayFlowData(@PathVariable int year, @PathVariable int key) {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();
        String orgLevel = permissionInfo.getOrgLevel();

        List<CacheHolDayFlow> rtn = new ArrayList<>();
        if(year == 2025)
        {
            return this.getHolDayFlowData(key);
        }
        String redisKey = year + "_" + HolidayEnum.getNameByCode(String.valueOf(key));
        JSONArray array = cacheUtil.getJsonArrByHashCache(ElectromechanicalConstantPC.CACHE_HOLIDAY_FLOW + "_" + orgCode, redisKey);

        if(CollectionUtil.isNotEmpty(array))
        {
            for (int i = 0; i < array.size(); i++) {
                JSONObject jsonObject = array.getJSONObject(i);
                CacheHolDayFlow cacheHolDayFlow = new CacheHolDayFlow();
                cacheHolDayFlow.setDate(jsonObject.getString("holidayDate"));
                cacheHolDayFlow.setTotal(jsonObject.getString("flow"));
                cacheHolDayFlow.setIn(jsonObject.getString("inFlow"));
                cacheHolDayFlow.setOut(jsonObject.getString("outFlow"));
                cacheHolDayFlow.setThisYearDate(jsonObject.getString("holiday"));
                rtn.add(cacheHolDayFlow);
            }
        }
        return JsonResult.ok(rtn);
    }

    /**
     * 获取历史节假日年份列表
     * @return list
     */
    @GetMapping("/getHolDayFlowYear")
    public JsonResult<List<String>> getHolidayYearList() {
        List<String> rtn = new ArrayList<>();
        DateTime start = DateTime.of("2020", "yyyy");
        rtn.add(start.toString("yyyy"));
        for (int i = 1; i <= 5; i++) {
            DateTime date = start.offsetNew(DateField.YEAR, i);
            rtn.add(date.toString("yyyy"));
        }
        return JsonResult.ok(rtn);
    }

    private List<CacheHolDayFlow> handlerSftData(JSONObject cyFlow, TrafficFlowDto currentYearDto)
    {
        List<CacheHolDayFlow> result = new ArrayList<>();
        List<String> zps = currentYearDto.getZps();
        List<String> lss = currentYearDto.getLss();
        List<String> thisYearDates = currentYearDto.getStatisticsDate();
        JSONObject data2022 = cyFlow.getJSONObject("2022");
        JSONObject data2023 = cyFlow.getJSONObject("2023");
        JSONObject data2024 = cyFlow.getJSONObject("2024");

        JSONArray day2022Json = new JSONArray();
        JSONArray day2023Json = new JSONArray();
        JSONArray day2024Json = new JSONArray();

        JSONArray data2022Json = new JSONArray();
        JSONArray data2023Json = new JSONArray();
        JSONArray data2024Json = new JSONArray();

        handlerDataToJsonArray(data2022, day2022Json, data2022Json);
        handlerDataToJsonArray(data2023, day2023Json, data2023Json);
        handlerDataToJsonArray(data2024, day2024Json, data2024Json);

        int j = 0;
        for (int i = 0; i < 40; i++) {
            CacheHolDayFlow t = new CacheHolDayFlow();
            String day = "第" + arabicNumToChineseNum(i+1) + "天";
            if(i >= 14 && i <= 21)
            {
                day = cnFes[j];
                j++;
            }
            else if(i == 29)
            {
                day = "元宵节";
            }
            t.setDate(day);
            t.setThisYearDate(thisYearDates.get(i));
            t.setLastYearDate(day2024Json.getString(i));
            t.setLastTwoYearDate(day2023Json.getString(i));
            t.setLastThirdYearDate(day2022Json.getString(i));

            String zpss = zps.get(i);
            String total = lss.get(i);
            String lastTotal = data2024Json.getString(i);

            t.setGrowthRate(getGrowthRate(total, lastTotal));
            t.setTotal(total);
            t.setLastTotal(lastTotal);

            t.setTotalS(zpss);
            t.setLastTwoTotal(data2023Json.getString(i));
            t.setLastThirdTotal(data2022Json.getString(i));
            result.add(t);
        }
        return result;
    }

    private void handlerDataToJsonArray(JSONObject data2022, JSONArray day2022Json, JSONArray data2022Json)
    {
        for (Map.Entry<String, Object> entry : data2022.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            day2022Json.add(key);
            data2022Json.add(value);
        }
    }

    /**
     * 处理去年和今年春运数据
     * @param lastYearDto lastYear
     * @param currentYearDto currentYear
     * @return list
     */
    private List<CacheHolDayFlow> handleSpringFestivalTravelData(TrafficFlowDto lastYearDto, TrafficFlowDto currentYearDto){
        List<CacheHolDayFlow> resultList = new ArrayList<>();
        if(lastYearDto != null){
            List<String> zpsLast = lastYearDto.getZps();
            List<String> zpsCurrent = currentYearDto.getZps();
            List<String> lastYearDates = lastYearDto.getStatisticsDate();
            List<String> thisYearDates = currentYearDto.getStatisticsDate();
            int size = zpsLast.size();
            int j = 0;
            for (int i = 0; i < size; i++) {
                CacheHolDayFlow flow = new CacheHolDayFlow();
                String lastTotal = zpsLast.get(i);
                String total = zpsCurrent.get(i);
                String growthRate = getGrowthRate(total, lastTotal);
                String day = "第" + arabicNumToChineseNum(i+1) + "天";
                if(i >= 14 && i <= 21)
                {
                    day = cnFes[j];
                    j++;
                }
                else if(i == 29)
                {
                    day = "元宵节";
                }
                flow.setDate(day);
                flow.setLastYearDate(lastYearDates.get(i));
                flow.setThisYearDate(thisYearDates.get(i));
                flow.setLastTotal(lastTotal);
                flow.setTotal(total);
                flow.setGrowthRate(growthRate);
                resultList.add(flow);
            }
            return resultList;
        }
        return resultList;
    }

    @NotNull
    private String getGrowthRate(String total, String lastTotal) {
        BigDecimal bigTotal = BigDecimal.ZERO;
        if(!"".equals(total))
        {
            bigTotal = new BigDecimal(total);
        }
        BigDecimal last = new BigDecimal(lastTotal);
        BigDecimal sub = bigTotal.subtract(last);
        boolean isZero = BigDecimal.ZERO.compareTo(last) == 0 || BigDecimal.ZERO.compareTo(sub) == 0;
        //（本年-去年）/去年 * 100%
        String growthRate = isZero ? "0" :
                sub.divide(new BigDecimal(lastTotal), 5, RoundingMode.HALF_UP)
                        .multiply(new BigDecimal("100"))
                        .setScale(3, RoundingMode.HALF_UP).toPlainString();
        return growthRate;
    }

    /**
     * 查询2022、2023春运期间数据
     */
    private TrafficFlowDto querySpringFestivalTravelData(PermissionDto permissionInfo, String startTime, String endTime){
        TreeMap<String, String> header = EncryptUtils.getSignHeader();
        TreeMap<String, Object> param = new TreeMap<>();
        //总流量
        param.put("isGantry", "2");
        param.put("orgCode", permissionInfo.getOrgCode());
        param.put("inOut", "");
        param.put("orderBy", "all");
        param.put("timeMin", startTime.concat(" 00:00:00"));
        param.put("timeMax", endTime.concat(" 23:59:59"));

        TrafficFlowDto trafficFlowDto = new TrafficFlowDto();
        // 加入签名
        CameraSignUtils.sign(header, param);
        try {
            JSONObject resource = trafficFlowService.get(header, param);

            JSONObject obj = resource.getJSONObject("obj");
            JSONArray list = obj.getJSONArray("list");

            List<String> statisticsDate;
            List<String> crossName = new ArrayList<>();
            List<String> zps = new ArrayList<>();
            List<String> lss = new ArrayList<>();
            List<String> ce = new ArrayList<>();
            List<String> cf = new ArrayList<>();
            List<String> positiveRange = new ArrayList<>();
            List<String> negativeRange = new ArrayList<>();
            //获取区间日期
            DateTime start = DateUtil.parseDate(startTime);
            DateTime end = DateUtil.parseDate(endTime);
            List<String> dateList = new ArrayList<>();
            dateList.add(startTime);
            while (start.compareTo(end) < 0){
                start = DateUtil.offsetDay(start, 1);
                dateList.add(DateUtil.formatDate(start));
            }
            statisticsDate = dateList;
            Map<String, JSONObject> map = new LinkedHashMap<>();
            if(CollectionUtil.isNotEmpty(list)){
                for (int i = 0; i < list.size(); i++) {
                    JSONObject jsonObject = list.getJSONObject(i);
                    String date = jsonObject.getString("statisticsDate");
                    map.put(date, jsonObject);
                }
            }
            //判断选定日期是否缺失数据
            for (int i = 0; i < dateList.size(); i++) {
                JSONObject jsonObject = map.get(dateList.get(i));
                if(jsonObject != null){
                    BigDecimal cf1 = jsonObject.getBigDecimal("cf");
                    cf1 = cf1==null ? BigDecimal.ZERO : cf1;
                    positiveRange.add(cf1.compareTo(BigDecimal.ZERO) < 0 ? null : cf1.toString());
                    negativeRange.add(cf1.compareTo(BigDecimal.ZERO) > 0 ? null : cf1.toString());
                    zps.add(jsonObject.getString("zps")==null ? "":jsonObject.getString("zps"));
                    lss.add(jsonObject.getString("lss")==null ? "":jsonObject.getString("lss"));
                    ce.add(String.valueOf(Integer.parseInt(zps.get(i)) - Integer.parseInt(lss.get(i))));
                }else{
                    positiveRange.add(null);
                    negativeRange.add(null);
                    zps.add("");
                    lss.add("");
                }
            }

            trafficFlowDto.setLwsfCount(obj.getString("lwsfCount"));
            trafficFlowDto.setBrainCount(obj.getString("brainCount"));
            trafficFlowDto.setZce(obj.getString("zce"));
            trafficFlowDto.setZcf(obj.getString("zcf"));
            trafficFlowDto.setCrossName(crossName);
            trafficFlowDto.setStatisticsDate(statisticsDate);
            trafficFlowDto.setPositiveRange(positiveRange);
            trafficFlowDto.setNegativeRange(negativeRange);
            trafficFlowDto.setZps(zps);
            trafficFlowDto.setLss(lss);
            trafficFlowDto.setCe(ce);
            trafficFlowDto.setCf(cf);
            return trafficFlowDto;
        }catch (ForestRuntimeException e){
            log.error("春运期间数据请求失败！", e);
            return null;
        }
    }

    @GetMapping("/getRecentHoliday")
    @ApiOperation("获取最近节假日类型")
    public JsonResult<Map<String, String>> getRecentHoliday()
    {
        Map<String, String> rtn = new HashMap<>(2);
        DateTime dateTime = DateUtil.beginOfDay(DateUtil.date());

        JSONObject holidayJson = cacheUtil.getJsonByHash("CACHE_HOLIDAY");
        if(CollectionUtil.isNotEmpty(holidayJson))
        {
            String year = String.valueOf(dateTime.year());
            Set<Map.Entry<String, Object>> entries = holidayJson.entrySet();
            Optional<Map> min = Optional.empty();
            try {
                min = entries.stream().filter(s -> s.getKey().contains(year))
                        .filter(s -> null != s.getValue() && s.getValue() instanceof Map)
                        .map(v -> (Map) v.getValue())
                        .filter(m -> null != m.get("holiday") && null != m.get("holidayName"))
//                        .filter(m -> DateUtil.parseDate(m.get("holiday").toString()).compareTo(dateTime) < 0)
                        .min(Comparator.comparingLong(m -> {
                            Object holiday = m.get("holiday");
                            DateTime dateTime1 = DateUtil.parseDate(holiday.toString());
                            return DateUtil.between(dateTime, dateTime1, DateUnit.DAY);
                        }));
            } catch (DateException ex) {
                log.error("假期缓存获取异常");
            }
            if(min.isPresent())
            {
                Map map = min.get();
                Object hdObj = map.get("holidayName");
                if(null != hdObj)
                {
                    String nameByCode = HolidayEnum.getCodeByName(hdObj.toString());
                    if(null != nameByCode)
                    {
                        rtn.put("key", nameByCode);
                        rtn.put("value", hdObj.toString());
                    }
                }
            }

        }else
        {
            rtn.put("key", HolidayEnum.NEWYEAR.getCode());
            rtn.put("value", HolidayEnum.NEWYEAR.getName());
        }

        return JsonResult.ok(rtn);
    }

    private final char[] cnArr = new char[]{'一', '二', '三', '四', '五', '六', '七', '八', '九'};
    private final String[] cnFes = new String[]{ "除夕", "初一", "初二", "初三", "初四", "初五", "初六", "初七"};
    public String arabicNumToChineseNum(int arabicNum) {
        String si = String.valueOf(arabicNum);
        String sd = "";
        if (si.length() == 1) {
            if (arabicNum == 0) {
                return sd;
            }
            sd += cnArr[arabicNum - 1];
            return sd;
        }else if (si.length() == 2) {
            if (si.charAt(0) == '1') {
                sd += "十";
                if (arabicNum % 10 == 0) {
                    return sd;
                }
            } else {
                sd += (cnArr[arabicNum / 10 - 1] + "十");
            }
            sd += arabicNumToChineseNum(arabicNum % 10);
        }
        return sd;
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
    public JsonResult<List<ManageCenterFlowRankDto>> getManageCenterFlowRankData(){
        ManageCenterFlowRankCache cacheToMap = RedisCacheConvertUtils.getCache(ManageCenterFlowRankCache.class);
        return JsonResult.ok(cacheToMap.getManageCenterFlowRankDtoList());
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
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String[] split = permissionInfo.getSectionCode().split(",");
        BigDecimal inCarFlow = BigDecimal.ZERO;
        BigDecimal outCarFlow = BigDecimal.ZERO;
        String yearMonthDay = DateUtil.format(new Date(), ServiceAreaConstant.YYYY_MM_DD);

        for (String code : split) {
            JSONObject flowJson = cacheUtil.getJsonByHash(ElectromechanicalConstant.CACHE_CAR_FLOW + yearMonthDay + ":" + ElectromechanicalConstant.CACHE_CAR_FLOW + "_" + code + "_" + yearMonthDay);
            if(null != flowJson && !flowJson.isEmpty()){
                inCarFlow = inCarFlow.add(Optional.ofNullable(flowJson.getBigDecimal("in_car_flow")).orElse(BigDecimal.ZERO));
                outCarFlow = outCarFlow.add(Optional.ofNullable(flowJson.getBigDecimal("out_car_flow")).orElse(BigDecimal.ZERO));
            }
        }
        CacheCarFlow result = new CacheCarFlow();
        result.setInCarFlow(Integer.parseInt(inCarFlow.toString()));
        result.setOutCarFlow(Integer.parseInt(outCarFlow.toString()));

        return JsonResult.ok(result);
    }

    @GetMapping("/getCurrentCarFlowSectionData")
    @ApiOperation("实时路况(区间车速列表)")
    public JsonResult<List<GantryRangeSpeedDto>> getCurrentCarFlowSectionData(){
        List<GantryRangeSpeedDto> resultList = new ArrayList<>();
        Map<String, CacheGantryRangeSpeed> cacheToMap = RedisCacheConvertUtils.getCacheToMap(CacheGantryRangeSpeed.class);
        cacheToMap.forEach((k,v) -> {
            CacheGantryRangeSpeed cacheGantryRangeSpeed = cacheToMap.get(k);
            String paths = cacheGantryRangeSpeed.getPaths();
            String newPaths = paths.replace("[", "").replace("]", "");
            List<PathCoordinateDto> pathList = getPathCoordinateDtos(newPaths);
            GantryRangeSpeedDto gantryRangeSpeedDto = new GantryRangeSpeedDto();
            ReflectBeanUtil.copy(cacheGantryRangeSpeed,gantryRangeSpeedDto);
            gantryRangeSpeedDto.setPoints(pathList);
            resultList.add(gantryRangeSpeedDto);
        });
        return JsonResult.ok(resultList);
    }

    @NotNull
    private static List<PathCoordinateDto> getPathCoordinateDtos(String newPaths) {
        String[] split = newPaths.split(",");
        List<String> list = Arrays.asList(split);
        List<PathCoordinateDto> pathList = new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            PathCoordinateDto pathCoordinateDto = new PathCoordinateDto();
            if((i+2)%2==0){
                pathCoordinateDto.setLatitude(list.get(i));
                pathCoordinateDto.setLongitude(list.get(i+1));
            }else{
                pathCoordinateDto.setLongitude(list.get(i));
                pathCoordinateDto.setLatitude(list.get(i-1));
            }
            pathList.add(pathCoordinateDto);
            i++;
        }
        return pathList;
    }

    @GetMapping("/getCurrentCarFlowSectionData/{startCode}/{endCode}")
    @ApiOperation("实时路况(区间车速详情)")
    public JsonResult<GantryRangeSpeedDto> getCurrentCarFlowSectionDetail(@ApiParam("startCode:起始门架编码,endCode:终点门架编码") @PathVariable String startCode, @PathVariable String endCode){
        if(StringUtils.isEmpty(startCode) || StringUtils.isEmpty(endCode)){
            return JsonResult.error("起始门架编码和终点门架编码不能为空");
        }
        AtomicBoolean flag = new AtomicBoolean(false);
        GantryRangeSpeedDto result = new GantryRangeSpeedDto();
        String gantryCode = startCode.concat("_").concat(endCode);
        Map<String, CacheGantryRangeSpeed> cacheToMap = RedisCacheConvertUtils.getCacheToMap(CacheGantryRangeSpeed.class);
        cacheToMap.keySet().forEach(k -> {
            if(gantryCode.equals(k)){
                CacheGantryRangeSpeed cacheGantryRangeSpeed = cacheToMap.get(k);
                List<HousrSpeedDto> nearTowHousrSpeedList = cacheGantryRangeSpeed.getNearTowHousrSpeed();
                nearTowHousrSpeedList.forEach(o -> o.setTime(o.getTime().substring(10,16)));
                String paths = cacheGantryRangeSpeed.getPaths();
                String newPaths = paths.replace("[", "").replace("]", "");
                List<PathCoordinateDto> pathList = getPathCoordinateDtos(newPaths);
                ReflectBeanUtil.copy(cacheGantryRangeSpeed,result);
                flag.set(true);
                result.setPoints(pathList);
            }
        });
        if(flag.get()){
            return JsonResult.ok(result);
        }else{
            return JsonResult.error("实时路况缓存失效");
        }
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

    @Deprecated
    @GetMapping("/getServiceOperate")
    @ApiOperation("右侧服务区运营（已废弃）")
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

    @Deprecated
    @GetMapping("/online")
    @ApiOperation("大屏机电养护在线率（已废弃）")
    public JsonResult<BigScreenOnlineDto> getOnline() {
        CacheEquipmentOnline cache = RedisCacheConvertUtils.getCache(CacheEquipmentOnline.class);
        BigScreenOnlineDto result = new BigScreenOnlineDto();
        result.setGantryOnlinRate(cache.getGantryOnlinRate());
        result.setBoardOnlinRate(cache.getBoardOnlinRate());
        result.setVedioOnlinRate(cache.getVedioOnlinRate());
        return JsonResult.ok(result);
    }

    @GetMapping("/getEquipmentInfo")
    @ApiOperation("大屏机电养护 - 新")
    public JsonResult<List<EquipmentDetailDto>> getEquipmentInfo() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();

        CacheEquipmentInfo cacheWithSuffix = RedisCacheConvertUtils.getCacheWithSuffix(() -> RedisCacheConvertUtils.getCache(CacheEquipmentInfo.class), "_" + orgCode);
        List<EquipmentDetailDto> equipmentList = cacheWithSuffix.getEquipment();

        return JsonResult.ok(equipmentList);
    }

    @Deprecated
    @GetMapping("/construct")
    @ApiOperation("大屏建管工程（已废弃）")
    public JsonResult<BigScreenConstructDto> getConstruct() {
        CacheConstructManage cache = RedisCacheConvertUtils.getCache(CacheConstructManage.class);
        BigScreenConstructDto result = new BigScreenConstructDto();
        result.setTotalMileage(cache.getTotalMileage());
        result.setProposeNum(cache.getProposeConstruct());
        result.setUnderConstruct(cache.getUnderConstruct());
        return JsonResult.ok(result);
    }

    @GetMapping("/investment")
    @ApiOperation("大屏投资进度")
    public JsonResult<BigScreenInvestmentDto> getInvestment() {
        CacheInvestmentProgress cache = RedisCacheConvertUtils.getCache(CacheInvestmentProgress.class);
        BigScreenInvestmentDto result = new BigScreenInvestmentDto();
        result.setTotalInvestmentAmount(cache.getTotalInvestmentAmount());
        result.setMonthInvestmentAmountDto(cache.getMonthInvestmentAmount());
        return JsonResult.ok(result);
    }

    @Deprecated
    @GetMapping("/leftFlowData")
    @ApiOperation("全路网当日车流量（已废弃）")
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

    @Deprecated
    @GetMapping("/getYd")
    @ApiOperation("当日拥堵（已废弃）")
    public JsonResult<YdDto> getYd() {
        YdDto result = new YdDto();
        double sum = 0D;
        Map<String, List<CacheTollYDStatistic>> cacheListToMap = RedisCacheConvertUtils.getCacheListToMap(CacheTollYDStatistic.class);
        SectionYdStatistic sectionYdStatistic = RedisCacheConvertUtils.getCache(SectionYdStatistic.class);
        for (String key : cacheListToMap.keySet()) {
            List<CacheTollYDStatistic> cacheTollYdStatistics = cacheListToMap.get(key);
            sum += cacheTollYdStatistics.stream().mapToDouble(dto -> dto.getCloseDuration().doubleValue()).sum();
        }
        result.setTollYdNum(cacheListToMap.size() + "");
        result.setTollYdTime(new BigDecimal(Double.toString(sum)).divide(new BigDecimal(60),2, RoundingMode.HALF_UP).toString());
        result.setTollPercentage(new BigDecimal(cacheListToMap.size() * 100).divide(new BigDecimal(288),2, RoundingMode.HALF_UP).toString());
        result.setSectionYdLong(new BigDecimal(sectionYdStatistic.getCongestLength()).setScale(2, RoundingMode.HALF_UP).toString());
        result.setSectionYdTime(new BigDecimal(sectionYdStatistic.getCongestDuration()).setScale(2, RoundingMode.HALF_UP).toString());
        result.setSectionPercentage(new BigDecimal(sectionYdStatistic.getPoint()).setScale(2, RoundingMode.HALF_UP).toString());
        return JsonResult.ok(result);
    }

    @GetMapping("/getSectionYd")
    @ApiOperation("路段拥堵")
    public JsonResult<SectionYdDto> getSectionYd() {
        //获取权限
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        List<String> sectionCodes = Arrays.asList(permissionInfo.getSectionCode().split(","));

        SectionYdDto result = new SectionYdDto();
        List<SectionCongestionCache> tempList = RedisCacheConvertUtils.getCacheToMap(SectionCongestionCache.class).values().stream()
                .filter(x -> sectionCodes.contains(x.getSectionCode()))
                .filter(x -> x.getDuration().compareTo(new BigDecimal("0")) != 0)
                .collect(Collectors.toList());
        Map<String, SectionCongestionCache> tempMap = new HashMap<>(10);

        for (SectionCongestionCache co : tempList) {
            String sectionCode = co.getSectionCode();
            BigDecimal duration = co.getDuration();
            if(tempMap.containsKey(sectionCode))
            {
                SectionCongestionCache tempCo = tempMap.get(sectionCode);

                /*
                 * 合并同路线拥堵长度
                 */
                String congestLength = tempCo.getCongestLength();
                int newLength = 0;
                if(StrUtil.isNotBlank(congestLength))
                {
                    newLength = Integer.parseInt(congestLength);
                }
                String oriCongestLength = co.getCongestLength();
                int oriLength = 0;
                if(StrUtil.isNotBlank(oriCongestLength))
                {
                    oriLength = Integer.parseInt(oriCongestLength);
                }
                co.setCongestLength(String.valueOf(newLength + oriLength));
                /*
                 * 取最大的拥堵时间
                 */
                BigDecimal tempDura = tempCo.getDuration();
                if(tempDura.compareTo(duration) > 0)
                {
                    duration = tempDura;
                }
                co.setDuration(duration);

            }
            co.setDurationString(getHm(duration));
            tempMap.put(sectionCode, co);
        }
        List<SectionCongestionCache> collect = tempMap.values().stream()
                .sorted(Comparator.comparing(SectionCongestionCache::getDuration))
                .collect(Collectors.toList());

        BigDecimal total = BigDecimal.ZERO;
        int num = 0;
        for (SectionCongestionCache co : collect) {
            total = total.add(co.getDuration());
            num++;
        }
        result.setYdList(collect);
        result.setYdTotalTime(total.divide(new BigDecimal(60),2, RoundingMode.DOWN).toString());
        result.setYdTotalNum(String.valueOf(num));
        return JsonResult.ok(result);
    }

    public String getHm(BigDecimal num){
        String hour = num.divide(new BigDecimal("60"), 0, RoundingMode.DOWN).toString();
        String minute = num.remainder(new BigDecimal("60")).toString();
        return "0".equals(hour)?minute+"分钟":hour+"小时"+minute+"分钟";
    }

    /**
     * 土建养护统计
     * used 养护云pc，养护云大屏
     *
     * @return json
     */
    @GetMapping("/getMaintainStatistics")
    @ApiOperation("获取土建养护统计")
    public JsonResult<MaintainDto> getMaintainStatistics(){
        return JsonResult.ok(this.maintainService.getBigScreenMaintainStatistics());
    }

    @GetMapping("/getMaintainInfoList")
    @ApiOperation("获取养护信息")
    public JsonResult<MaintainInfoListDto> getMaintainInfoList(){
        MaintainInfoListDto maintainInfoListDto = new MaintainInfoListDto();
        // 获取统计信息
        MaintainDto maintainStatistics = this.maintainService.getBigScreenMaintainStatistics();
        MainStatisticsDto statistics = maintainStatistics.getStatistics();
        if(null != statistics){
            if(null != statistics.getPatrolCoverage()){
                statistics.setPatrolCoverage(statistics.getPatrolCoverage().replace("%", ""));
            }
            if(null != statistics.getPatrolZrCoverage()){
                statistics.setPatrolZrCoverage(statistics.getPatrolZrCoverage().replace("%", ""));
            }
        }
        // 获取维修点
        List<MaintainInfoDto> maintainInfoList = this.maintainService.getRepairDetail();
        // 获取救援车辆
        maintainInfoList.addAll(this.maintainService.getMaintainCar());
        maintainInfoListDto.setMaintainInfoList(maintainInfoList);
        maintainInfoListDto.setStatistics(maintainStatistics.getStatistics());
        return JsonResult.ok(maintainInfoListDto);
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

    @Deprecated
    @GetMapping("/getEquipmentOnline")
    @ApiOperation("获取设备的在线率（已废弃）")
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

    /**
     * 首页——绿能地图
     * @return json
     */
    @GetMapping("/getGreenEneMap")
    @ApiOperation("首页——绿能地图")
    public JsonResult<?> getGreenEneMap() {
        return JsonResult.ok(disPatchNewService.getGreenEneMap());
    }

    /**
     * 新大屏首页左侧
     * @return json
     */
    @GetMapping("/getNewScreenLeft")
    @ApiOperation("新大屏首页左侧")
    public JsonResult<?> getNewScreenLeft() {
        return JsonResult.ok(disPatchNewService.getNewScreenLeft());
    }

}
