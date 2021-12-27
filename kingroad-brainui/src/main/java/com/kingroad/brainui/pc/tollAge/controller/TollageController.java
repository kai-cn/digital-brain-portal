package com.kingroad.brainui.pc.tollAge.controller;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.google.common.collect.Lists;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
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

import java.util.List;

@Slf4j
@Api(tags = "收費站出入口流量信息")
@RestController
@RequestMapping("pc/tollage")
public class TollageController {
    @Autowired
    private CacheUtil cache;

    @GetMapping("queryTodayTollFlowDetail")
    @ApiOperation("当日出入口总流量")
    public JsonResult<TodayTollFlowDetailDto> queryTodayTollFlowDetail(){
        TodayTollFlowDetailDto result = new TodayTollFlowDetailDto();
        List<Integer> todayDayTollFlow = Lists.newArrayList();
        List<Integer> yesterdayTollFlow = Lists.newArrayList();
        List<Integer> lastYearOfToday = Lists.newArrayList();
        List<String> time = Lists.newArrayList();
        JSONObject dailyCacheJson = cache.getJsonByHashCache(ElectromechanicalConstant.FLOW_CACHE, "DAILY_CACHE");

        String dayPercent = dailyCacheJson.getString("dayPercent");
        Integer lastDayFlow = dailyCacheJson.getInteger("lastDayFlow");
        JSONArray hourFlows = dailyCacheJson.getJSONArray("hourFlows");
        hourFlows.stream().forEach(hourFlow->{

            Integer todayDayTollFlowByTime = ((JSONObject)hourFlow).getInteger("todayFlow");
            Integer yesterdayTollFlowByTime = ((JSONObject)hourFlow).getInteger("lastDayFlow");
            Integer lastYearOfTodayByTime = ((JSONObject)hourFlow).getInteger("lastYearFlow");
            String hour = ((JSONObject)hourFlow).getString("hour");

            todayDayTollFlow.add(todayDayTollFlowByTime);
            yesterdayTollFlow.add(yesterdayTollFlowByTime);
            lastYearOfToday.add(lastYearOfTodayByTime);
            time.add(hour);

        });
        result.setTodayDayTollFlow(todayDayTollFlow);
        result.setYesterdayTollFlow(yesterdayTollFlow);
        result.setLastYearOfToday(lastYearOfToday);
        result.setDayPercent(dayPercent);
        result.setLastDayFlow(lastDayFlow);

        return JsonResult.ok(result);
    }

    @GetMapping("queryYearTollFlowDetail")
    @ApiOperation("本年出入口总流量")
    public JsonResult<YearTollFlowDetailDto> queryYearTollFlowDetail(){
		/*YearTollFlowDetailDto result = new YearTollFlowDetailDto();
		List<Integer> currentYearTollFlow = Lists.newArrayList();
		List<Integer> lastYearTollFlow = Lists.newArrayList();
		List<String> time = Lists.newArrayList();

		JSONObject yearlyCacheJson = cache.getJsonByHashCache(ElectromechanicalConstant.FLOW_CACHE, "YEARLY_CACHE");

		Integer currentYearFlowByTime = yearlyCacheJson.getInteger("current");
		Integer lastYearTollFlowByTime =
		Integer lastDayFlow = dailyCacheJson.getInteger("lastDayFlow");
		JSONArray hourFlows = dailyCacheJson.getJSONArray("hourFlows");
		hourFlows.stream().forEach(hourFlow->{

			Integer todayDayTollFlowByTime = ((JSONObject)hourFlow).getInteger("todayFlow");
			Integer yesterdayTollFlowByTime = ((JSONObject)hourFlow).getInteger("lastDayFlow");
			Integer lastYearOfTodayByTime = ((JSONObject)hourFlow).getInteger("lastYearFlow");
			String hour = ((JSONObject)hourFlow).getString("hour");

			todayDayTollFlow.add(todayDayTollFlowByTime);
			yesterdayTollFlow.add(yesterdayTollFlowByTime);
			lastYearOfToday.add(lastYearOfTodayByTime);
			time.add(hour);

		});
		result.setTodayDayTollFlow(todayDayTollFlow);
		result.setYesterdayTollFlow(yesterdayTollFlow);
		result.setLastYearOfToday(lastYearOfToday);
		result.setDayPercent(dayPercent);
		result.setLastDayFlow(lastDayFlow);

		return JsonResult.ok(result);*/
        return null;
    }

    @GetMapping("queryMonthTollFlowDetail")
    @ApiOperation("本月出入口总流量")
    public JsonResult<MonthTollFlowDetailDto> queryMonthTollFlowDetail(){
        return null;
    }

    @GetMapping("queryTodayTollFlowSummary")
    @ApiOperation("出入口总流量概览")
    public JsonResult<TodayTollFlowSummaryDto> queryTodayTollFlowSummary(){
        return null;
    }
}
