package com.kingroad.brainui.pc.tollAge.controller;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.dtflys.forest.exceptions.ForestRuntimeException;
import com.google.common.collect.Lists;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.pc.tollAge.dto.*;
import com.kingroad.brainui.pc.tollAge.service.TollageService;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.web.flow.client.TrafficFlowService;
import com.kingroad.brainui.web.video.util.CameraSignUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.DateFormatUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Slf4j
@Api(tags = "收費站出入口流量信息")
@RestController
@RequestMapping("pc/tollage")
public class TollageController {
    @Autowired
    private CacheUtil cache;

    @Autowired
    private PermissionService permissionService;

    @Resource
    private TrafficFlowService trafficFlowService;

    @Autowired
    private TollageService tollageService;

    @GetMapping("queryTodayTollFlowDetail/{dateTime}")
    @ApiOperation("当日出入口总流量")
    public JsonResult<TodayTollFlowDetailDto> queryTodayTollFlowDetail(@ApiParam(value = "dateTime格式: xxxx-xx-xx", required = true) @PathVariable String dateTime) {
        TodayTollFlowDetailDto result = new TodayTollFlowDetailDto();
        List<Integer> todayDayTollFlow = Lists.newArrayList();
        List<Integer> yesterdayTollFlow = Lists.newArrayList();
        List<Integer> lastYearOfToday = Lists.newArrayList();
        List<String> compareLastDay = Lists.newArrayList();
        List<String> compareLastYear = Lists.newArrayList();
        List<String> time = Lists.newArrayList();

        // 获取用户权限信息
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        if(null == permissionInfo){
            return JsonResult.ok(result);
        }

        JSONObject  dailyCacheJson = Optional.ofNullable(cache.getJsonByHashCache(ElectromechanicalConstant.FLOW_CACHE + "_" + permissionInfo.getOrgCode(), "DAILY_CACHE")).orElse(new JSONObject());

        String dayPercent = dailyCacheJson.getString("dayPercent");
        Integer lastDayFlow = dailyCacheJson.getInteger("lastDayFlow");
        JSONArray hourFlows = dailyCacheJson.getJSONArray("hourFlows");
        if(null != hourFlows){
            hourFlows.stream().forEach(hourFlow -> {
                Integer todayDayTollFlowByTime = JSONObject.parseObject(JSON.toJSONString(hourFlow)).getInteger("todayFlow");
                Integer yesterdayTollFlowByTime = JSONObject.parseObject(JSON.toJSONString(hourFlow)).getInteger("lastDayFlow");
                Integer lastYearOfTodayByTime = JSONObject.parseObject(JSON.toJSONString(hourFlow)).getInteger("lastYearFlow");
                String hour = JSONObject.parseObject(JSON.toJSONString(hourFlow)).getString("hour");

                if ((null!=todayDayTollFlowByTime && null!=hour) && (todayDayTollFlowByTime != 0 || hour.equals("00:00"))){
                    todayDayTollFlow.add(todayDayTollFlowByTime);
                }
                yesterdayTollFlow.add(yesterdayTollFlowByTime);
                lastYearOfToday.add(lastYearOfTodayByTime);
                /*环比*/
                compareLastDay.add(getCompare(todayDayTollFlowByTime, yesterdayTollFlowByTime));
                /*同比*/
                compareLastYear.add(getCompare(todayDayTollFlowByTime, lastYearOfTodayByTime));
                time.add(hour);

            });
        }

        // 获取除当日/昨日以外的流量信息
        List<Integer> selectedDayFlow = Lists.newArrayList();
        String now = LocalDate.now().toString();
        String yesterday = LocalDate.now().minusDays(1).toString();
        String selectedDay = StringUtils.isEmpty(dateTime) ? now:dateTime;
        if(!now.equals(selectedDay) && !yesterday.equals(selectedDay)){
            TreeMap<String, String> header = getSignHeader();
            TreeMap<String, Object> param = new TreeMap<>();
            param.put("orgCode", permissionInfo.getOrgCode());
            param.put("orgLevel", permissionInfo.getOrgLevel());
            param.put("timeDate", dateTime);
            // 加入签名
            CameraSignUtils.sign(header, param);
            try {
                // 发送请求
                JSONObject resource = trafficFlowService.getDay(header, param);

                if(!resource.getInteger("code").equals(JsonResult.STATUS_CODE_OK)) return JsonResult.error("日出入口流量数据请求失败");
                JSONArray list = resource.getJSONArray("list");
                List<Integer> hour = new ArrayList<>();
                if(CollectionUtil.isNotEmpty(list)){
                    hour = list.stream().map(item -> JSONObject.parseObject(String.valueOf(item)).getInteger("hour")).collect(Collectors.toList());
                    List<Integer> selectedDayFlowTemp = list.stream().map(item -> JSONObject.parseObject(String.valueOf(item)).getInteger("flow")).collect(Collectors.toList());
                    if(!hour.contains(0)){
                        selectedDayFlow.add(0);
                    }
                    selectedDayFlow.addAll(selectedDayFlowTemp);
                }
                result.setSelectedDayTollFlow(selectedDayFlow);
            } catch (ForestRuntimeException e) {
                log.error("日出入口流量数据请求失败！", e);
                return JsonResult.error("日出入口流量数据请求超时!");
            }
        }

        result.setTodayDayTollFlow(todayDayTollFlow);
        result.setYesterdayTollFlow(yesterdayTollFlow);
        result.setLastYearOfToday(lastYearOfToday);
        result.setCompareLastDay(compareLastDay);
        result.setCompareLastYear(compareLastYear);
        result.setDayPercent(dayPercent == null ? "0" : dayPercent);
        result.setLastDayFlow(lastDayFlow == null ? 0 : lastDayFlow);
        result.setTime(time.size() == 0 ? time : time.subList(0,time.size()-1));
        return JsonResult.ok(result);
    }

    @GetMapping("queryYearTollFlowDetail")
    @ApiOperation("本年出入口总流量")
    public JsonResult<YearTollFlowDetailDto> queryYearTollFlowDetail() {
        YearTollFlowDetailDto result = new YearTollFlowDetailDto();
        List<Integer> currentYearTollFlow = Lists.newLinkedList();
        List<Integer> lastYearTollFlow = Lists.newLinkedList();
        List<String> time = Lists.newArrayList();
        String[] months = {"01","02","03","04","05","06","07","08","09","10","11","12"};

        // 获取用户权限信息
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        if(null == permissionInfo){
            return JsonResult.ok(result);
        }

        JSONArray  yearlyCacheJsonArray = Optional.ofNullable(cache.getJsonArrByHashCache(ElectromechanicalConstant.FLOW_CACHE + "_" + permissionInfo.getOrgCode(), "YEARLY_CACHE")).orElse(new JSONArray());

        for (int i=0; i<12; i++) {
            time.add(months[i]+"月");
            int finalI = i;
            yearlyCacheJsonArray.stream().forEach(value -> {
                Map mapValue = (HashMap) value;
                if (months[finalI].equals(mapValue.get("month"))){
                    Integer current = mapValue.get("current") == null ? 0 : (Integer) mapValue.get("current");
                    if(current==0) current=null;
                    Integer last = mapValue.get("last") == null ? 0 : (Integer) mapValue.get("last");
                    if(last==0) last=null;
                    currentYearTollFlow.add(current);
                    lastYearTollFlow.add(last);
                }
            });
            if (currentYearTollFlow.size()<i+1){
                currentYearTollFlow.add(0);
                lastYearTollFlow.add(0);
            }
        }

        result.setCurrentYearTollFlow(currentYearTollFlow);
        result.setLastYearTollFlow(lastYearTollFlow);
        result.setTime(time);

        return JsonResult.ok(result);
    }

    @GetMapping("queryMonthTollFlowDetail")
    @ApiOperation("本月出入口总流量(31日)")
    public JsonResult<MonthTollFlowDetailDto> queryMonthTollFlowDetail(@ApiParam(value = "历史月 [格式:yyyy-MM]")
                                                                           @RequestParam(required = false) String historyMonth) {
        MonthTollFlowDetailDto result = new MonthTollFlowDetailDto();
        List<Integer> currentMonthTollFlow = Lists.newArrayList();
        List<Integer> lastMonthTollFlow = Lists.newArrayList();
        List<Integer> lastYearOfMonthTollFlow = Lists.newArrayList();
        List<Integer> netChargeFlows = Lists.newArrayList();
        List<String> compareLastMonth = Lists.newArrayList();
        List<String> compareLastYear = Lists.newArrayList();

        // 获取用户权限信息
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        if(null == permissionInfo){
            return JsonResult.ok(result);
        }

        List<String> time = Lists.newArrayList();
        for (int i=1; i<=31; i++){
            time.add(i+"");
        }

        boolean isHistoryMonth = false;
        JSONObject monthlyCache;
        if(StringUtils.isNotEmpty(historyMonth)){
            // 选定月日期
            DateTime selectedMonth = DateUtil.parse(historyMonth, "yyyy-MM");
            // 当月日期
            DateTime thisMonth = DateUtil.parse(DateUtil.today(), "yyyy-MM");
            if(thisMonth.compareTo(selectedMonth) <= 0){
                monthlyCache = Optional.ofNullable(cache.getJsonByHashCache(ElectromechanicalConstant.FLOW_CACHE + "_" + permissionInfo.getOrgCode(), "MONTHLY_CACHE")).orElse(new JSONObject());
            }else{
                // 历史月
                isHistoryMonth = true;
                TreeMap<String, String> header = getSignHeader();
                TreeMap<String, Object> param = new TreeMap<>();
                param.put("orgCode", permissionInfo.getOrgCode());
                param.put("orgLevel", permissionInfo.getOrgLevel());
                param.put("inOut", "");
                param.put("timeMonth", historyMonth);

                CameraSignUtils.sign(header, param);
                try {
                    JSONObject resource = trafficFlowService.getHistoryMonth(header, param);
                    if(!resource.getInteger("code").equals(JsonResult.STATUS_CODE_OK)) return JsonResult.error("历史月车流量数据请求失败");
                    monthlyCache = resource.getJSONObject("obj");
                } catch (ForestRuntimeException e) {
                    log.error("历史月车流量数据请求失败！", e);
                    return JsonResult.error("历史月车流量数据请求失败！");
                }
            }
        }else{
            monthlyCache = Optional.ofNullable(cache.getJsonByHashCache(ElectromechanicalConstant.FLOW_CACHE + "_" + permissionInfo.getOrgCode(), "MONTHLY_CACHE")).orElse(new JSONObject());
        }


        String monthTotalPercent = monthlyCache.getString("monthTotalPercent");
        Integer lastMonthTotal = monthlyCache.getInteger("lastMonthTotal");
        String monthAverage = monthlyCache.getString("monthAverage");
        String yearAverage = monthlyCache.getString("yearAverage");
        JSONArray jsonArray = monthlyCache.getJSONArray("dayFlows");

        // 获取上月总天数
        int lastMonthDays = StringUtils.isEmpty(historyMonth) ? getDayOfMonth(-1):getLastSelectMonth(historyMonth);
        if(null != jsonArray){
            boolean finalIsHistoryMonth = isHistoryMonth;
            AtomicInteger i = new AtomicInteger(1);
            jsonArray.stream().forEach(item -> {
                i.getAndIncrement();
                // 本月
                Integer currentMonthTollFlowByTime = JSONObject.parseObject(JSON.toJSONString(item)).getInteger("currentFlow");
                Integer currentMonthTollFlowByTime1 = currentMonthTollFlowByTime;
                /*if(currentMonthTollFlowByTime==0){
                    currentMonthTollFlowByTime=null;
                }*/
                // 上月
                Integer lastMonthTollFlowByTime = JSONObject.parseObject(JSON.toJSONString(item)).getInteger("lastFlow");
                Integer lastMonthTollFlowByTime1 = lastMonthTollFlowByTime;
                /*if(lastMonthTollFlowByTime==0){
                    lastMonthTollFlowByTime=null;
                }*/
                // 去年本月
                Integer lastYearOfMonthTollFlowByTime = JSONObject.parseObject(JSON.toJSONString(item)).getInteger("lastYearFlow");
                Integer lastYearOfMonthTollFlowByTime1 = lastYearOfMonthTollFlowByTime;
                /*if(lastYearOfMonthTollFlowByTime==0){
                    lastYearOfMonthTollFlowByTime=null;
                }*/
                // 联网收费
                Integer netChargeFlowsByTime = JSONObject.parseObject(JSON.toJSONString(item)).getInteger(finalIsHistoryMonth ? "currentLwsfFlow" : "netChargeFlows");
                /*if(netChargeFlowsByTime==0){
                    netChargeFlowsByTime=null;
                }*/
                String day = JSONObject.parseObject(JSON.toJSONString(item)).getString("day");
                if(finalIsHistoryMonth){
                    currentMonthTollFlow.add(currentMonthTollFlowByTime);
                }else{
                    int dayOfMonth = LocalDate.now().getDayOfMonth();
                    // 判断缓存数据是否超出当前月日期
                    if(dayOfMonth>=i.get()){
                        currentMonthTollFlow.add(currentMonthTollFlowByTime);
                    }else{
                        currentMonthTollFlow.add(null);
                    }
                }

                if(finalIsHistoryMonth){
                    lastMonthTollFlow.add(lastMonthTollFlowByTime);
                }else if(lastMonthTollFlow.size() < lastMonthDays){
                    lastMonthTollFlow.add(lastMonthTollFlowByTime);
                }
                lastYearOfMonthTollFlow.add(lastYearOfMonthTollFlowByTime);
                netChargeFlows.add(netChargeFlowsByTime);
                /*环比*/
                compareLastMonth.add(getCompare(currentMonthTollFlowByTime1, lastMonthTollFlowByTime1));
                /*同比*/
                compareLastYear.add(getCompare(currentMonthTollFlowByTime1, lastYearOfMonthTollFlowByTime1));
            });
        }

        lastMonthTotal = lastMonthTotal == null ? 0 : lastMonthTotal;
        //上月日均: 上月总流量(万辆)/上月天数
        String lastMonthAverage = new BigDecimal(lastMonthTotal).divide(new BigDecimal("10000")).divide(new BigDecimal(lastMonthDays), 2, BigDecimal.ROUND_HALF_UP).toPlainString();
        //环比: (本月日均-上月日均)/上月日均
        String compare;
        BigDecimal cur = new BigDecimal(monthAverage).divide(new BigDecimal("10000"), 2, BigDecimal.ROUND_HALF_UP);
        BigDecimal subtract = cur.subtract(new BigDecimal(lastMonthAverage));
        if(BigDecimal.ZERO.compareTo(subtract)==0 || BigDecimal.ZERO.compareTo(new BigDecimal(lastMonthAverage))==0){
            compare = "0";
        }else{
            BigDecimal bigDecimal = subtract.multiply(new BigDecimal("100")).divide(new BigDecimal(lastMonthAverage),2,BigDecimal.ROUND_HALF_UP);
            compare = bigDecimal.toPlainString();
        }

        result.setCurrentMonthTollFlow(currentMonthTollFlow);
        result.setLastMonthTollFlow(lastMonthTollFlow);
        result.setLastYearOfMonthTollFlow(lastYearOfMonthTollFlow);
        result.setNetChargeFlows(netChargeFlows);
        result.setCompareLastMonth(compareLastMonth);
        result.setCompareLastYear(compareLastYear);
        result.setTime(time);
        result.setLastMonthTotal(lastMonthTotal);
        result.setLastMonthAverage(lastMonthAverage);
        result.setCompare(compare);
        if("NaN".equals(monthTotalPercent)){
            monthAverage = "0";
        }
        result.setMonthTotalPercent(monthTotalPercent == null ? "0" : monthTotalPercent);
        if("NaN".equals(monthAverage)){
            monthAverage = "0";
        }
        result.setMonthAverage(new DecimalFormat("#######0.00").format(new BigDecimal(monthAverage).divide(new BigDecimal(10000))));
        if("NaN".equals(yearAverage)){
            yearAverage = "0";
        }
        result.setYearAverage(new DecimalFormat("#######0.00").format(new BigDecimal(yearAverage).divide(new BigDecimal(10000))));
        return JsonResult.ok(result);
    }

    @GetMapping("queryThisMonthTollFlowDetail")
    @ApiOperation("本月出入口总流量(当月)")
    public JsonResult<MonthTollFlowDetailDto> queryThisMonthTollFlowDetail() {
        MonthTollFlowDetailDto result = new MonthTollFlowDetailDto();
        List<Integer> currentMonthTollFlow = Lists.newArrayList();
        List<Integer> lastMonthTollFlow = Lists.newArrayList();
        List<Integer> lastYearOfMonthTollFlow = Lists.newArrayList();
        List<Integer> netChargeFlows = Lists.newArrayList();
        List<String> compareLastMonth = Lists.newArrayList();
        List<String> compareLastYear = Lists.newArrayList();

        // 获取用户权限信息
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        if(null == permissionInfo){
            return JsonResult.ok(result);
        }

        List<String> time = Lists.newArrayList();
        for (int i=1; i<=getDayOfMonth(0); i++){
            time.add(i+"");
        }

        JSONObject monthlyCache = Optional.ofNullable(cache.getJsonByHashCache(ElectromechanicalConstant.FLOW_CACHE + "_" + permissionInfo.getOrgCode(), "MONTHLY_CACHE")).orElse(new JSONObject());

        String monthTotalPercent = monthlyCache.getString("monthTotalPercent");
        Integer lastMonthTotal = monthlyCache.getInteger("lastMonthTotal");
        JSONArray jsonArray = monthlyCache.getJSONArray("dayFlows");

        if(null != jsonArray){
            jsonArray.stream().forEach(item -> {
                Integer currentMonthTollFlowByTime = JSONObject.parseObject(JSON.toJSONString(item)).getInteger("currentFlow") == null ? 0 : JSONObject.parseObject(JSON.toJSONString(item)).getInteger("currentFlow");
                Integer currentMonthTollFlowByTime1 = currentMonthTollFlowByTime;
                if(currentMonthTollFlowByTime==0){
                    currentMonthTollFlowByTime=null;
                }
                Integer lastMonthTollFlowByTime = JSONObject.parseObject(JSON.toJSONString(item)).getInteger("lastFlow") == null ? 0 : JSONObject.parseObject(JSON.toJSONString(item)).getInteger("lastFlow");
                Integer lastMonthTollFlowByTime1 = lastMonthTollFlowByTime;
                if(lastMonthTollFlowByTime==0){
                    lastMonthTollFlowByTime=null;
                }
                Integer lastYearOfMonthTollFlowByTime = JSONObject.parseObject(JSON.toJSONString(item)).getInteger("lastYearFlow") == null ? 0 : JSONObject.parseObject(JSON.toJSONString(item)).getInteger("lastYearFlow");
                Integer lastYearOfMonthTollFlowByTime1 = lastYearOfMonthTollFlowByTime;
                if(lastYearOfMonthTollFlowByTime==0){
                    lastYearOfMonthTollFlowByTime=null;
                }
                Integer netChargeFlowsByTime = JSONObject.parseObject(JSON.toJSONString(item)).getInteger("netChargeFlows") == null ? 0 : JSONObject.parseObject(JSON.toJSONString(item)).getInteger("netChargeFlows");
                if(netChargeFlowsByTime==0){
                    netChargeFlowsByTime=null;
                }
                String day = JSONObject.parseObject(JSON.toJSONString(item)).getString("day");
                currentMonthTollFlow.add(currentMonthTollFlowByTime);
                lastMonthTollFlow.add(lastMonthTollFlowByTime);
                lastYearOfMonthTollFlow.add(lastYearOfMonthTollFlowByTime);
                netChargeFlows.add(netChargeFlowsByTime);
                /*环比*/
                compareLastMonth.add(getCompare(currentMonthTollFlowByTime1, lastMonthTollFlowByTime1));
                /*同比*/
                compareLastYear.add(getCompare(currentMonthTollFlowByTime1, lastYearOfMonthTollFlowByTime1));
            });
        }

        result.setCurrentMonthTollFlow(currentMonthTollFlow);
        result.setLastMonthTollFlow(lastMonthTollFlow);
        result.setLastYearOfMonthTollFlow(lastYearOfMonthTollFlow);
        result.setNetChargeFlows(netChargeFlows);
        result.setCompareLastMonth(compareLastMonth);
        result.setCompareLastYear(compareLastYear);
        result.setTime(time);
        result.setLastMonthTotal(lastMonthTotal == null ? 0 : lastMonthTotal);
        result.setMonthTotalPercent(monthTotalPercent == null ? "0" : monthTotalPercent);

        return JsonResult.ok(result);
    }

    @Deprecated
    @GetMapping("queryTodayTollFlowSummary")
    @ApiOperation("出入口总流量概览（已废弃）")
    public JsonResult<TodayTollFlowSummaryDto> queryTodayTollFlowSummary() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();

        TodayTollFlowSummaryDto result = new TodayTollFlowSummaryDto();
        List<Integer> todayDayTollFlow = Lists.newArrayList();
        List<String> time = Lists.newArrayList();
        JSONObject dailyCacheJson = Optional.ofNullable(cache.getJsonByHashCache(ElectromechanicalConstant.FLOW_CACHE + "_" + orgCode, "DAILY_CACHE")).orElse(new JSONObject());

        JSONArray hourFlows = dailyCacheJson.getJSONArray("hourFlows");
        hourFlows.stream().forEach(hourFlow -> {

            Integer todayDayTollFlowByTime = JSONObject.parseObject(JSON.toJSONString(hourFlow)).getInteger("todayFlow") == null ? 0 : JSONObject.parseObject(JSON.toJSONString(hourFlow)).getInteger("todayFlow");
            String hour = JSONObject.parseObject(JSON.toJSONString(hourFlow)).getString("hour");

            todayDayTollFlow.add(todayDayTollFlowByTime);
            time.add(hour);

        });
        result.setTodayTollFlow(todayDayTollFlow);
        result.setTime(time);
        return JsonResult.ok(result);
    }

    @GetMapping("queryFlowData")
    @ApiOperation("省界/收费站车流-折线图")
    public JsonResult<TrafficFlowDto> queryFlowData(@Validated FlowQueryDto dto){
        PermissionDto permissionInfo = permissionService.getPermissionInfo();

        TreeMap<String, String> header = getSignHeader();
        TreeMap<String, Object> param = new TreeMap<>();
        param.put("isGantry", StrUtil.isEmpty(dto.getIsGantry()) ? "1":dto.getIsGantry());
        param.put("orgCode", permissionInfo.getOrgCode());
        String inOut = StrUtil.isEmpty(dto.getInout()) ? "":dto.getInout();
        if("2".equals(inOut)){
            inOut = "";
        }
        param.put("inOut", inOut);
        param.put("orderBy", StrUtil.isEmpty(dto.getOrderBy()) ? "desc":dto.getOrderBy());
        String startTime = StrUtil.isEmpty(dto.getStartTime()) ? LocalDate.now().minusDays(1).toString():dto.getStartTime();
        String endTime = StrUtil.isEmpty(dto.getEndTime()) ? LocalDate.now().toString():dto.getEndTime();
        param.put("timeMin", startTime.concat(" 00:00:00"));
        param.put("timeMax", endTime.concat(" 23:59:59"));
        String flowType = dto.getFlowType();
        flowType = StrUtil.isEmpty(flowType) ? "0" : flowType;
        flowType = "1".equals(flowType) ? "1" : ("2".equals(flowType) ? "2":"0");
        param.put("type", flowType);

        TrafficFlowDto trafficFlowDto = new TrafficFlowDto();
        // 加入签名
        CameraSignUtils.sign(header, param);
        try {
            // 发送请求
            JSONObject resource = trafficFlowService.get(header, param);
            if(resource == null){
                return JsonResult.error("省界/收费站接口数据获取失败");
            }

            if(!resource.getInteger("code").equals(JsonResult.STATUS_CODE_OK)) return JsonResult.error("省界/收费站接口数据获取失败");
            JSONObject obj = resource.getJSONObject("obj");
            JSONArray list = obj.getJSONArray("list");

            String isOrderByCe = dto.getIsOrderByCe();
            if("1".equals(isOrderByCe)){ //开启差额排序
                if("desc".equals(dto.getOrderBy())){
                    // 倒序
                    list.sort((e1, e2) -> {
                        JSONObject json1 = (JSONObject) e1;
                        JSONObject json2 = (JSONObject) e2;
                        return json2.getBigDecimal("ce").compareTo(json1.getBigDecimal("ce"));
                    });
                }else{ //正序
                    list.sort((e1, e2) -> {
                        JSONObject json1 = (JSONObject) e1;
                        JSONObject json2 = (JSONObject) e2;
                        return json1.getBigDecimal("ce").compareTo(json2.getBigDecimal("ce"));
                    });
                }
            }

            List<String> statisticsDate = new ArrayList<>();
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

            if(CollectionUtil.isNotEmpty(list)){
                if("all".equals(dto.getOrderBy())){ //总流量
                    Map<String, JSONObject> map = new LinkedHashMap<>();
                    for (int i = 0; i < list.size(); i++) {
                        JSONObject jsonObject = list.getJSONObject(i);
                        String date = jsonObject.getString("statisticsDate");
                        map.put(date, jsonObject);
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
                }else{
                    crossName = list.stream().map(item -> JSONObject.parseObject(String.valueOf(item)).getString("crossName")).limit(10).collect(Collectors.toList());
                    ce = list.stream().map(item -> JSONObject.parseObject(String.valueOf(item)).getString("ce")).limit(10).collect(Collectors.toList());
                    cf = list.stream().map(item -> JSONObject.parseObject(String.valueOf(item)).getString("cf")).limit(10).collect(Collectors.toList());
                    zps = list.stream().map(item -> JSONObject.parseObject(String.valueOf(item)).getString("zps")).limit(10).collect(Collectors.toList());
                    lss = list.stream().map(item -> JSONObject.parseObject(String.valueOf(item)).getString("lss")).limit(10).collect(Collectors.toList());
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
            return JsonResult.ok(trafficFlowDto);
        } catch (ForestRuntimeException e) {
            log.error("省界/收费站数据请求失败！", e);
            return JsonResult.error("省界/收费站接口调用异常");
        }
    }

    @GetMapping("queryOrgData")
    @ApiOperation("管理中心-收费站/门架异常-折线图")
    public JsonResult<TrafficFlowOrg> queryOrgData(@Validated FlowQueryDto dto){
        return tollageService.queryOrgData(dto);
    }

    @GetMapping("queryOrgForm")
    @ApiOperation("管理中心-收费站/门架异常-表单")
    public JsonResult<List<TrafficFlowOrgForm>> queryOrgForm(@Validated FlowQueryDto dto){
        return tollageService.queryOrgFormData(dto);
    }

    @GetMapping("downLoadOrg")
    @ApiOperation("管理中心-收费站/门架异常-数据导出")
    public void downLoadOrg(@Validated FlowQueryDto dto, HttpServletResponse response){
        tollageService.exportOrgExcel(dto, response);
    }

    @GetMapping("queryFlowDetail")
    @ApiOperation("省界/收费站车流-折线图-详情")
    public JsonResult<TrafficFlowDto> queryFlowDetail(@Validated FlowQueryDto dto){
        PermissionDto permissionInfo = permissionService.getPermissionInfo();

        TreeMap<String, String> header = getSignHeader();
        TreeMap<String, Object> param = new TreeMap<>();
        param.put("isGantry", StrUtil.isEmpty(dto.getIsGantry()) ? "1":dto.getIsGantry());
        param.put("orgCode", permissionInfo.getOrgCode());
        String inOut = StrUtil.isEmpty(dto.getInout()) ? "":dto.getInout();
        if("2".equals(inOut)){
            inOut = "";
        }
        param.put("inOut", inOut);
        param.put("orderBy", StrUtil.isEmpty(dto.getOrderBy()) ? "desc":dto.getOrderBy());
        String startTime = StrUtil.isEmpty(dto.getStartTime()) ? LocalDate.now().minusDays(1).toString():dto.getStartTime();
        String endTime = StrUtil.isEmpty(dto.getEndTime()) ? LocalDate.now().toString():dto.getEndTime();
        param.put("timeMin", startTime.concat(" 00:00:00"));
        param.put("timeMax", endTime.concat(" 23:59:59"));
        param.put("crossName", dto.getCrossName());
        String flowType = dto.getFlowType();
        flowType = StrUtil.isEmpty(flowType) ? "0" : flowType;
        flowType = "1".equals(flowType) ? "1" : ("2".equals(flowType) ? "2":"0");
        param.put("type", flowType);

        // 加入签名
        CameraSignUtils.sign(header, param);
        try {
            // 发送请求
            JSONObject resource = trafficFlowService.getDetail(header, param);

            if(!resource.getInteger("code").equals(JsonResult.STATUS_CODE_OK)) return JsonResult.error("省界/收费站接口数据获取失败");
            JSONObject obj = resource.getJSONObject("obj");
            JSONArray list = obj.getJSONArray("list");

            List<String> statisticsDate = new ArrayList<>();
            List<String> zps = new ArrayList<>();
            List<String> lss = new ArrayList<>();
            List<String> ce = new ArrayList<>();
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

            if(CollectionUtil.isNotEmpty(list)){
                Map<String, JSONObject> map = new LinkedHashMap<>();
                for (int i = 0; i < list.size(); i++) {
                    JSONObject jsonObject = list.getJSONObject(i);
                    String date = jsonObject.getString("statistics_date");
                    map.put(date, jsonObject);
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
                        ce.add("");
                    }
                }
            }
            TrafficFlowDto trafficFlowDto = new TrafficFlowDto();
            trafficFlowDto.setLwsfCount(obj.getString("lwsfCount"));
            trafficFlowDto.setBrainCount(obj.getString("brainCount"));
            trafficFlowDto.setZce(obj.getString("zce"));
            trafficFlowDto.setZcf(obj.getString("zcf"));
            trafficFlowDto.setStatisticsDate(statisticsDate);
            trafficFlowDto.setZps(zps);
            trafficFlowDto.setLss(lss);
            trafficFlowDto.setCe(ce);
            trafficFlowDto.setPositiveRange(positiveRange);
            trafficFlowDto.setNegativeRange(negativeRange);
            return JsonResult.ok(trafficFlowDto);
        } catch (Exception e) {
            log.error("省界/收费站详情接口请求失败！", e);
            return JsonResult.error("省界/收费站详情接口请求异常");
        }
    }

    @GetMapping("queryFlowData/form")
    @ApiOperation("省界/收费站车流-表单")
    public JsonResult<JSONObject> queryGantryData(@Validated FlowQueryDto dto, Integer pageSize, Integer pageNum){
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        return tollageService.queryFlowFormData(permissionInfo, dto, pageSize, pageNum);
    }

    @GetMapping("queryFlowData/downLoad")
    @ApiOperation("省界/收费站车流-数据导出")
    public void downLoad(@Validated FlowQueryDto dto, HttpServletResponse response){
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        tollageService.exportExcel(permissionInfo, dto, response);
    }

    @GetMapping("queryFlowFee")
    @ApiOperation("收费车流量分析")
    public JsonResult<FeeFlowDto> queryFlowFeeData(FeeFlowQueryDto dto)
    {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        TreeMap<String, String> header = getSignHeader();
        TreeMap<String, Object> param = new TreeMap<>();

        String nowDateStr = DateUtil.formatDate(DateUtil.date());

        String startTime = StrUtil.isEmpty(dto.getStartTime()) ? nowDateStr : dto.getStartTime();
        String endTime = StrUtil.isEmpty(dto.getEndTime()) ? nowDateStr : dto.getEndTime();
        param.put("timeMin", startTime);
        param.put("timeMax", endTime);
        // 权限判断
        if(null != permissionInfo)
        {
            param.put("orgCode", permissionInfo.getOrgCode());
            param.put("orgLevel", permissionInfo.getOrgLevel());
        }
        // 流量标识isBrain，0联网收费流量，1数字大脑流量
        param.put("isBrain", "0");
        CameraSignUtils.sign(header, param);

        /*
         * 获取查询区间的所有日期
         */
        DateTime start = DateUtil.parseDate(startTime);
        DateTime end = DateUtil.parseDate(endTime);
        List<String> dateList = new ArrayList<>();
        dateList.add(startTime);
        while (start.compareTo(end) < 0)
        {
            start = DateUtil.offsetDay(start, 1);
            dateList.add(DateUtil.formatDate(start));
        }

        try{
            JSONObject flow = trafficFlowService.getFlow(header, param);
            JSONObject fee = trafficFlowService.getFee(header, param);
            param.put("isBrain", "1");
            JSONObject flow1 = trafficFlowService.getFlow(header, param);
            log.info(fee.toJSONString());
            List<BigDecimal> flowLw = handlerResult(flow, dateList, "date", "flow", null);
            List<BigDecimal> flowBrain = handlerResult(flow1, dateList, "date", "flow", null);
            List<BigDecimal> feeAct = handlerResult(fee, dateList, "date", "fee", false);
            List<BigDecimal> feePre = handlerResult(fee, dateList, "date", "fee", true);
            FeeFlowDto fd = new FeeFlowDto();
            fd.setFlowLw(flowLw);
            fd.setFlowBrain(flowBrain);
            fd.setFeeAct(feeAct);
            fd.setFeePre(feePre);
            fd.setDateList(dateList);
            return JsonResult.ok(fd);
        }catch (Exception e) {
            log.error("收费车流量分析请求失败！", e);
            return JsonResult.error(e.getMessage());
        }
    }

    @GetMapping("getCeCfDict")
    @ApiOperation("查询差额差幅字典")
    public JsonResult<JSONArray> getCeCfDict(){
        JSONArray array = tollageService.queryDict();
        return JsonResult.ok(array);
    }

    // 获取签名用头部
    private TreeMap<String, String> getSignHeader() {
        TreeMap<String, String> header = new TreeMap<>();
        header.put("appID", "APL");
        header.put("nonce", RandomStringUtils.randomAlphabetic(12));
        header.put("timestamp", DateFormatUtils.format(new Date(), "yyyyMMddHHmmss"));
        header.put("secretKey", "45d6a321-fcba-4d38-9595-c04ffe90a6c6");
        return header;
    }

    public String getCompare(Integer now, Integer last){
        if (null==last || null==now || last == 0 || now == 0){
            return "-";
        }else {
            BigDecimal bigDecimal = new BigDecimal(now).subtract(new BigDecimal(last)).multiply(new BigDecimal("100")).divide(new BigDecimal(last),2,BigDecimal.ROUND_HALF_UP);
            return bigDecimal.toPlainString()+"%";
        }
    }

    /**
     * 原：0 表示本月
     * 先: 1表示本月
     * 为不影响原调用方法，设置月份时 做 +1 操作
     * @param add 1表示本月
     * @return 最大天数
     */
    public int getDayOfMonth(int add){
        Calendar aCalendar = Calendar.getInstance();
        // 设置月份
        aCalendar.add(Calendar.MONTH, add + 1);
        //获取这个月的前一天,即上个月的最后一天.
        aCalendar.set(Calendar.DAY_OF_MONTH, 0);
        // 获取一个月最后一天的日期
        return aCalendar.getActualMaximum(Calendar.DAY_OF_MONTH);
    }

    /**
     * 获取选定历史月上一个月的总天数
     * @return
     */
    public int getLastSelectMonth(String month){
        DateTime parse = DateUtil.parse(month,"yyyy-MM");
        DateTime lastMonth = DateUtil.endOfMonth(DateUtil.offsetMonth(parse, -1));
        return lastMonth.getField(DateField.DAY_OF_MONTH);
    }

    /**
     * 处理返回值
     * @param res 待处理json
     * @param dateList 日期集合
     * @param dateField 日期字段
     * @param numberField 数值字段
     * @param isForecast 是否排除实得
     * @return 数值集合
     */
    private List<BigDecimal> handlerResult(JSONObject res, List<String> dateList, String dateField, String numberField, Boolean isForecast)
    {
        List<BigDecimal> rtn = new ArrayList<>();
        Integer code = res.getInteger("code");
        if(JsonResult.STATUS_CODE_OK == code)
        {
            JSONArray list = res.getJSONArray("list");
            if(null != list && list.size() > 0)
            {
                Map<String, BigDecimal> map = new LinkedHashMap<>();
                for (int i = 0; i < list.size(); i++) {
                    JSONObject json = list.getJSONObject(i);
                    String str = json.getString(dateField).trim();
                    BigDecimal num = json.getBigDecimal(numberField);

                    // 是否处理收费数值
                    if(null != isForecast)
                    {
                        // 0实得，1预测
                        String forecast = json.getString("isForecast");
                        // 排除实得
                        if(isForecast && !"1".equals(forecast))
                        {
                            num = null;
                        }
                        // 排除预测
                        else if(!isForecast && !"0".equals(forecast))
                        {
                            num = null;
                        }
                    }
                    if(StrUtil.isNotEmpty(str) && null != num)
                    {
                        map.put(str, num);
                    }
                }

                // 处理无值的日期
                for (String s : dateList) {
                    BigDecimal num = null;
                    if(map.containsKey(s))
                    {
                        num = map.get(s);
                    }
                    rtn.add(num);
                }
            }
        }
        return rtn;
    }
}
