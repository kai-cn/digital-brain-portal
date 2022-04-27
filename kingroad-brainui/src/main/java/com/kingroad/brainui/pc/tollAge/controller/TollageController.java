package com.kingroad.brainui.pc.tollAge.controller;

import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.google.common.collect.Lists;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.pc.tollAge.dto.MonthTollFlowDetailDto;
import com.kingroad.brainui.pc.tollAge.dto.TodayTollFlowDetailDto;
import com.kingroad.brainui.pc.tollAge.dto.TodayTollFlowSummaryDto;
import com.kingroad.brainui.pc.tollAge.dto.YearTollFlowDetailDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.*;

@Slf4j
@Api(tags = "收費站出入口流量信息")
@RestController
@RequestMapping("pc/tollage")
public class TollageController {
    @Autowired
    private CacheUtil cache;

    @Autowired
    private PermissionService permissionService;

    @GetMapping("queryTodayTollFlowDetail")
    @ApiOperation("当日出入口总流量")
    public JsonResult<TodayTollFlowDetailDto> queryTodayTollFlowDetail() {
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

        JSONObject dailyCacheJson;
        if(ElectromechanicalConstantPC.PERMISSION_JT.equals(permissionInfo.getOrgLevel())
                || ElectromechanicalConstantPC.PERMISSION_LW.equals(permissionInfo.getOrgLevel())){
            dailyCacheJson = Optional.ofNullable(cache.getJsonByHashCache(ElectromechanicalConstant.FLOW_CACHE, "DAILY_CACHE")).orElse(new JSONObject());
        } else {
            dailyCacheJson = Optional.ofNullable(cache.getJsonByHashCache(ElectromechanicalConstant.FLOW_CACHE + "_" + permissionInfo.getOrgCode(), "DAILY_CACHE")).orElse(new JSONObject());
        }

        String dayPercent = dailyCacheJson.getString("dayPercent");
        Integer lastDayFlow = dailyCacheJson.getInteger("lastDayFlow");
        JSONArray hourFlows = dailyCacheJson.getJSONArray("hourFlows");
        if(null != hourFlows){
            hourFlows.stream().forEach(hourFlow -> {
                Integer todayDayTollFlowByTime = ((JSONObject) hourFlow).getInteger("todayFlow") == null ? 0 : ((JSONObject) hourFlow).getInteger("todayFlow");
                Integer yesterdayTollFlowByTime = ((JSONObject) hourFlow).getInteger("lastDayFlow") == null ? 0 : ((JSONObject) hourFlow).getInteger("lastDayFlow");
                Integer lastYearOfTodayByTime = ((JSONObject) hourFlow).getInteger("lastYearFlow") == null ? 0 : ((JSONObject) hourFlow).getInteger("lastYearFlow");
                String hour = ((JSONObject) hourFlow).getString("hour");

                if (todayDayTollFlowByTime != 0 || hour.equals("00:00")){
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

        JSONArray yearlyCacheJsonArray;
        if(ElectromechanicalConstantPC.PERMISSION_JT.equals(permissionInfo.getOrgLevel())
                || ElectromechanicalConstantPC.PERMISSION_LW.equals(permissionInfo.getOrgLevel())){
             yearlyCacheJsonArray = Optional.ofNullable(cache.getJsonArrByHashCache(ElectromechanicalConstant.FLOW_CACHE, "YEARLY_CACHE")).orElse(new JSONArray());
        } else {
            yearlyCacheJsonArray = Optional.ofNullable(cache.getJsonArrByHashCache(ElectromechanicalConstant.FLOW_CACHE + "_" + permissionInfo.getOrgCode(), "YEARLY_CACHE")).orElse(new JSONArray());
        }

        for (int i=0; i<12; i++) {
            time.add(months[i]+"月");
            int finalI = i;
            yearlyCacheJsonArray.stream().forEach(value -> {
                Map mapValue = (HashMap) value;
                if (months[finalI].equals(mapValue.get("month"))){
                    Integer current = mapValue.get("current") == null ? 0 : (Integer) mapValue.get("current");
                    Integer last = mapValue.get("last") == null ? 0 : (Integer) mapValue.get("last");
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
    public JsonResult<MonthTollFlowDetailDto> queryMonthTollFlowDetail() {
        MonthTollFlowDetailDto result = new MonthTollFlowDetailDto();
        List<Integer> currentMonthTollFlow = Lists.newArrayList();
        List<Integer> lastMonthTollFlow = Lists.newArrayList();
        List<Integer> lastYearOfMonthTollFlow = Lists.newArrayList();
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
        Integer lastMonthTotal;
        String monthTotalPercent;

        JSONObject monthlyCache;
        if(ElectromechanicalConstantPC.PERMISSION_JT.equals(permissionInfo.getOrgLevel())
                || ElectromechanicalConstantPC.PERMISSION_LW.equals(permissionInfo.getOrgLevel())){
            monthlyCache = Optional.ofNullable(cache.getJsonByHashCache(ElectromechanicalConstant.FLOW_CACHE, "MONTHLY_CACHE")).orElse(new JSONObject());
        } else {
            monthlyCache = Optional.ofNullable(cache.getJsonByHashCache(ElectromechanicalConstant.FLOW_CACHE + "_" + permissionInfo.getOrgCode(), "MONTHLY_CACHE")).orElse(new JSONObject());
        }

        monthTotalPercent = monthlyCache.getString("monthTotalPercent");
        lastMonthTotal = monthlyCache.getInteger("lastMonthTotal");
        long monthAverage = monthlyCache.getLongValue("monthAverage");
        long yearAverage = monthlyCache.getLongValue("yearAverage");
        JSONArray jsonArray = monthlyCache.getJSONArray("dayFlows");

        // 获取上月总天数
        int lastMonthDays = getDayOfMonth(-1);
        if(null != jsonArray){
            jsonArray.stream().forEach(item -> {
                Integer currentMonthTollFlowByTime = ((JSONObject) item).getInteger("currentFlow") == null ? 0 : ((JSONObject) item).getInteger("currentFlow");
                Integer lastMonthTollFlowByTime = ((JSONObject) item).getInteger("lastFlow") == null ? 0 : ((JSONObject) item).getInteger("lastFlow");
                Integer lastYearOfMonthTollFlowByTime = ((JSONObject) item).getInteger("lastYearFlow") == null ? 0 : ((JSONObject) item).getInteger("lastYearFlow");
                String day = ((JSONObject) item).getString("day");
                currentMonthTollFlow.add(currentMonthTollFlowByTime);
                if(lastMonthTollFlow.size() < lastMonthDays){
                    lastMonthTollFlow.add(lastMonthTollFlowByTime);
                }
                lastYearOfMonthTollFlow.add(lastYearOfMonthTollFlowByTime);
                /*环比*/
                compareLastMonth.add(getCompare(currentMonthTollFlowByTime, lastMonthTollFlowByTime));
                /*同比*/
                compareLastYear.add(getCompare(currentMonthTollFlowByTime, lastYearOfMonthTollFlowByTime));
            });
        }

        result.setCurrentMonthTollFlow(currentMonthTollFlow);
        result.setLastMonthTollFlow(lastMonthTollFlow);
        result.setLastYearOfMonthTollFlow(lastYearOfMonthTollFlow);
        result.setCompareLastMonth(compareLastMonth);
        result.setCompareLastYear(compareLastYear);
        result.setTime(time);
        result.setLastMonthTotal(lastMonthTotal == null ? 0 : lastMonthTotal);
        result.setMonthTotalPercent(monthTotalPercent == null ? "0" : monthTotalPercent);
        result.setMonthAverage(new DecimalFormat("#######0.00").format(new BigDecimal(monthAverage).divide(new BigDecimal(10000))));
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
        JSONObject monthlyCache;
        if(ElectromechanicalConstantPC.PERMISSION_JT.equals(permissionInfo.getOrgLevel())
                || ElectromechanicalConstantPC.PERMISSION_LW.equals(permissionInfo.getOrgLevel())){
            monthlyCache = Optional.ofNullable(cache.getJsonByHashCache(ElectromechanicalConstant.FLOW_CACHE, "MONTHLY_CACHE")).orElse(new JSONObject());
        } else {
            monthlyCache = Optional.ofNullable(cache.getJsonByHashCache(ElectromechanicalConstant.FLOW_CACHE + "_" + permissionInfo.getOrgCode(), "MONTHLY_CACHE")).orElse(new JSONObject());
        }

        String monthTotalPercent = monthlyCache.getString("monthTotalPercent");
        Integer lastMonthTotal = monthlyCache.getInteger("lastMonthTotal");
        JSONArray jsonArray = monthlyCache.getJSONArray("dayFlows");

        if(null != jsonArray){
            jsonArray.stream().forEach(item -> {
                Integer currentMonthTollFlowByTime = ((JSONObject) item).getInteger("currentFlow") == null ? 0 : ((JSONObject) item).getInteger("currentFlow");
                Integer lastMonthTollFlowByTime = ((JSONObject) item).getInteger("lastFlow") == null ? 0 : ((JSONObject) item).getInteger("lastFlow");
                Integer lastYearOfMonthTollFlowByTime = ((JSONObject) item).getInteger("lastYearFlow") == null ? 0 : ((JSONObject) item).getInteger("lastYearFlow");
                String day = ((JSONObject) item).getString("day");
                currentMonthTollFlow.add(currentMonthTollFlowByTime);
                lastMonthTollFlow.add(lastMonthTollFlowByTime);
                lastYearOfMonthTollFlow.add(lastYearOfMonthTollFlowByTime);
                /*环比*/
                compareLastMonth.add(getCompare(currentMonthTollFlowByTime, lastMonthTollFlowByTime));
                /*同比*/
                compareLastYear.add(getCompare(currentMonthTollFlowByTime, lastYearOfMonthTollFlowByTime));
            });
        }

        result.setCurrentMonthTollFlow(currentMonthTollFlow);
        result.setLastMonthTollFlow(lastMonthTollFlow);
        result.setLastYearOfMonthTollFlow(lastYearOfMonthTollFlow);
        result.setCompareLastMonth(compareLastMonth);
        result.setCompareLastYear(compareLastYear);
        result.setTime(time);
        result.setLastMonthTotal(lastMonthTotal == null ? 0 : lastMonthTotal);
        result.setMonthTotalPercent(monthTotalPercent == null ? "0" : monthTotalPercent);

        return JsonResult.ok(result);
    }

    @GetMapping("queryTodayTollFlowSummary")
    @ApiOperation("出入口总流量概览")
    public JsonResult<TodayTollFlowSummaryDto> queryTodayTollFlowSummary() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();

        TodayTollFlowSummaryDto result = new TodayTollFlowSummaryDto();
        List<Integer> todayDayTollFlow = Lists.newArrayList();
        List<String> time = Lists.newArrayList();
        JSONObject dailyCacheJson = Optional.ofNullable(cache.getJsonByHashCache(ElectromechanicalConstant.FLOW_CACHE + "_" + orgCode, "DAILY_CACHE")).orElse(new JSONObject());

        JSONArray hourFlows = dailyCacheJson.getJSONArray("hourFlows");
        hourFlows.stream().forEach(hourFlow -> {

            Integer todayDayTollFlowByTime = ((JSONObject) hourFlow).getInteger("todayFlow") == null ? 0 : ((JSONObject) hourFlow).getInteger("todayFlow");
            String hour = ((JSONObject) hourFlow).getString("hour");

            todayDayTollFlow.add(todayDayTollFlowByTime);
            time.add(hour);

        });
        result.setTodayTollFlow(todayDayTollFlow);
        result.setTime(time);
        return JsonResult.ok(result);
    }

    public String getCompare(Integer now, Integer last){
        if (last == 0 || now == 0){
            return "-";
        }else {
            BigDecimal bigDecimal = new BigDecimal((now - last)*100).divide(new BigDecimal(last),2,BigDecimal.ROUND_HALF_UP);
            return bigDecimal.toString()+"%";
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
}
