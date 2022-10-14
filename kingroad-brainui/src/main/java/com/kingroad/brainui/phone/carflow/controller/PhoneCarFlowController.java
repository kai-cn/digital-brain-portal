package com.kingroad.brainui.phone.carflow.controller;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.exception.BusinessException;
import com.kingroad.brainui.phone.carflow.dto.*;
import com.kingroad.brainui.resultutils.JsonResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
@Api(tags = "移动端车流量")
@RestController
@RequestMapping("phone/carflow")
@Slf4j
public class PhoneCarFlowController {

	@Autowired
	private CacheUtil cache;

	enum CarFLowEnum{
		MONTH_DAY, MONTH, DAY,;
	}

	enum DateFormat{

		BEFORE, AFTER;
	}

	enum CarDayTypeEnum{
		DAY, MONTH, HOLDAY;
	}

	enum CarDayFlowLineEnum{
		DAY, WEEK, MONTH, YEAR,;
	}

	enum CarFlowLineEnum{
		DAY, MONTH, YEAR, NATIONAL, MIDAUTUMN, DRAGON, MAYDAY, MEMORIAL, CHINESENEWYEAR, NEWYEAR,;
	}

	enum FlowTypeEnum{
		NOW, LAST,;
	}

	@GetMapping("totalCarFlow")
	@ApiOperation("详情_日 / 月 总通行车流")
	public JsonResult<PhoneTotalCarFlowDto> getTotalCarFlow(){
		JSONObject dayFlowJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_ALL_DAY_FLOW);
		JSONObject monthFlowJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_ALL_MON_FLOW);
		PhoneTotalCarFlowDto result = new PhoneTotalCarFlowDto();
		BigDecimal startFlow = new BigDecimal(0);
		result.setDayFlow(getCarTotalFlow(dayFlowJson, startFlow, CarFLowEnum.DAY));
		result.setMonthFlow(getCarTotalFlow(monthFlowJson, startFlow, CarFLowEnum.MONTH));
		return JsonResult.ok(result);
	}

	@GetMapping("carDayFlow")
	@ApiOperation("详情_单日 /月日/节日车流")
	public JsonResult<PhoneCarDayFlowDto> getCarDayFlow(){
		BigDecimal startFlow = new BigDecimal(0);
		PhoneCarDayFlowDto result = new PhoneCarDayFlowDto();
		JSONObject dayJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_PER_DAY_FLOW);
		JSONObject monthJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_MON_AVER_FLOW);
		JSONObject holDayJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_HOL_DAY_FLOW);
		result.setDayFlow(getCarDayFlow(dayJson, startFlow, CarFLowEnum.DAY, CarDayTypeEnum.DAY));
		result.setMonthFlow(getCarDayFlow(monthJson, startFlow, CarFLowEnum.MONTH, CarDayTypeEnum.MONTH));
		result.setHolDayFlow(InstallHolDay(holDayJson, startFlow));
		return JsonResult.ok(result);
	}

	@GetMapping("carDayFlowLine")
	@ApiOperation("详情_出入口车流量时间折线图")
	public JsonResult<PhoneCarDayFlowLinePhotoDto> getCarDayFlowLine(){
		JSONObject vehicleJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_VEHICLE_FLOW);
		PhoneCarDayFlowLinePhotoDto result = new PhoneCarDayFlowLinePhotoDto();
		List<String> time = initDayTime();
		int nowIndex = getNowIndex(time);
		result.setTime(time);
		result.setDayInflow(getFlows(vehicleJson.getJSONObject("dayIn"), time, nowIndex, CarDayFlowLineEnum.DAY));
		result.setDayOutflow(getFlows(vehicleJson.getJSONObject("dayOut"), time, nowIndex, CarDayFlowLineEnum.DAY));
		result.setWeekInflow(getFlows(vehicleJson.getJSONObject("weekIn"), time, nowIndex, CarDayFlowLineEnum.WEEK));
		result.setWeekOutflow(getFlows(vehicleJson.getJSONObject("weekOut"), time, nowIndex, CarDayFlowLineEnum.WEEK));
		return JsonResult.ok(result);
	}

	@GetMapping("carFlowTrendLine")
	@ApiOperation("详情_车流量趋势折线图")
	public JsonResult<PhoneCarFlowTrendLineDto> carFlowTrend(){
		PhoneCarFlowTrendLineDto result = new PhoneCarFlowTrendLineDto();
		JSONObject venhicleFlowJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_VEHICLE_FLOW);
		JSONObject holFlowJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_HOL_DAY_FLOW);
		result.setDayFlow(initCarFlowLine(venhicleFlowJson, CarFlowLineEnum.DAY, null));
		result.setMonthFlow(initCarFlowLine(venhicleFlowJson, CarFlowLineEnum.MONTH, null));
		result.setYearFlow(initCarFlowLine(venhicleFlowJson, CarFlowLineEnum.YEAR, null));
		result.setNationalFlow(initCarFlowLine(holFlowJson, CarFlowLineEnum.NATIONAL, str -> str.contains("国庆")));
		result.setMidAutumnFlow(initCarFlowLine(holFlowJson, CarFlowLineEnum.MIDAUTUMN, str -> str.contains("中秋")));
		result.setDragonFlow(initCarFlowLine(holFlowJson, CarFlowLineEnum.DRAGON, str -> str.contains("端午")));
		result.setMayDayFlow(initCarFlowLine(holFlowJson, CarFlowLineEnum.MAYDAY, str -> str.contains("五一")));
		result.setMemorialFlow(initCarFlowLine(holFlowJson, CarFlowLineEnum.MEMORIAL, str -> str.contains("清明")));
		result.setChineseNewYearFlow(initCarFlowLine(holFlowJson, CarFlowLineEnum.CHINESENEWYEAR, str -> str.contains("春节")));
		result.setNewYearFlow(initCarFlowLine(holFlowJson, CarFlowLineEnum.NEWYEAR, str -> str.contains("元旦")));
		return JsonResult.ok(result);
	}

	@GetMapping("lastDayBrief")
	@ApiOperation("详情_车流量昨日简报")
	public JsonResult<LastDayBriefDto> lastDayBrief(){
		JSONObject lastDayBriefJson = cache.getJsonByHashCache(ElectromechanicalConstant.CACHE_VEHICLE_FLOW,"lastDayBrief");
		LastDayBriefDto result = JSONObject.parseObject(lastDayBriefJson.toJSONString(), LastDayBriefDto.class);
		return JsonResult.ok(result);
	}

	private List<String> initDayTime() {
		return IntStream.range(0, 24).mapToObj(i -> {
			if(i < 10) {
				return "0" + i + ":00";
			}else {
				return i + ":00";
			}
		}).collect(Collectors.toList());
	}

	private CarFlowLineDto initCarFlowLine(JSONObject venhicleFlowJson, CarFlowLineEnum cfEnum, Predicate<String> predicate) {
		CarFlowLineDto result = new CarFlowLineDto();
		List<String> time;
		switch(cfEnum) {
		case DAY:
			time = initDayTime();
			int nowIndex = getNowIndex(time);
			result.setDate(time);
			result.setNow(getFlows(venhicleFlowJson.getJSONObject("dayTotal"), time, nowIndex, CarDayFlowLineEnum.DAY));
			result.setLast(getFlows(venhicleFlowJson.getJSONObject("monthAverageDayTotal"), time, time.size() - 1, CarDayFlowLineEnum.DAY));
			result.setYesterday(getFlows(venhicleFlowJson.getJSONObject("lastDayTotal"), time, time.size() - 1, CarDayFlowLineEnum.DAY));
			break;
		case MONTH:
			JSONArray monthArr = venhicleFlowJson.getJSONArray("currentMonth");
			JSONArray lastMonthArr = venhicleFlowJson.getJSONArray("lastMonth");
			int size = monthArr.size();
			int lastSize = lastMonthArr.size();
			time = initTimeData(size - lastSize > 0 ? monthArr : lastMonthArr);
			SimpleDateFormat beforeFormat = getFormatByFlowEnum(CarFLowEnum.MONTH_DAY, DateFormat.BEFORE);
			SimpleDateFormat afterFormat = getFormatByFlowEnum(CarFLowEnum.MONTH_DAY, DateFormat.AFTER);
			List<String> collect = time.stream().map(t -> flowDate(t, beforeFormat, afterFormat)).collect(Collectors.toList());
			result.setDate(collect);
			String format = DateTimeFormatter.ofPattern("dd日").format(LocalDateTime.now());
			nowIndex = collect.indexOf(format);
			//流量趋势分析中“当月”的今天那个点不要显示出来
			result.setNow(dayFLows(monthArr, time, nowIndex -1 ));
			result.setLast(dayFLows(lastMonthArr, time, time.size()));
			break;
		case YEAR:
			JSONArray yearArr = venhicleFlowJson.getJSONArray("currentYear");
			JSONArray lastYearArr = venhicleFlowJson.getJSONArray("lastYear");
			time = initTimeData(yearArr);
			format = DateTimeFormatter.ofPattern("yyyy-MM").format(LocalDateTime.now());
			nowIndex = time.indexOf(format);
			result.setNow(dayFLows(yearArr, time, nowIndex));
			result.setLast(dayFLows(lastYearArr, time, time.size()));
			beforeFormat = getFormatByFlowEnum(CarFLowEnum.MONTH, DateFormat.BEFORE);
			afterFormat = getFormatByFlowEnum(CarFLowEnum.MONTH, DateFormat.AFTER);
			result.setDate(time.stream().map(t -> flowDate(t, beforeFormat, afterFormat)).collect(Collectors.toList()));
			break;
		default:
			beforeFormat = getFormatByFlowEnum(CarFLowEnum.DAY, DateFormat.BEFORE);
			afterFormat = getFormatByFlowEnum(CarFLowEnum.DAY, DateFormat.AFTER);
			result.setLast(getFlowHol(venhicleFlowJson, predicate, FlowTypeEnum.LAST));
			result.setNow(getFlowHol(venhicleFlowJson, predicate, FlowTypeEnum.NOW));
			result.setDate(getFlowHolDate(venhicleFlowJson, predicate, beforeFormat, afterFormat));
		}
		return result;
	}

	private List<BigDecimal> getFlowHol(JSONObject venhicleFlowJson, Predicate<String> predicate, FlowTypeEnum ftEnum) {
		if(venhicleFlowJson == null) return Collections.emptyList();
		boolean flag = ftEnum == FlowTypeEnum.NOW;
		return venhicleFlowJson.keySet().stream().filter(predicate).flatMap(key -> {
			JSONArray arr = venhicleFlowJson.getJSONArray(key);
			return IntStream.range(0, arr.size())
					.mapToObj(index -> arr.getJSONObject(index).getBigDecimal(flag ? "total" : "lastTotal"));
		}).collect(Collectors.toList());
	}

	private List<String> getFlowHolDate(JSONObject venhicleFlowJson, Predicate<String> predicate, SimpleDateFormat before, SimpleDateFormat after) {
		if(venhicleFlowJson == null) return Collections.emptyList();
		return venhicleFlowJson.keySet().stream().filter(predicate).flatMap(key -> {
			JSONArray arr = venhicleFlowJson.getJSONArray(key);
			return IntStream.range(0, arr.size())
					.mapToObj(index -> {
						if(index == 0) {
							return "前一天";
						}
						if(index == arr.size() - 1) {
							return "后一天";
						}
						return flowDate(arr.getJSONObject(index).getString("date"), before, after);
					});
		}).collect(Collectors.toList());
	}

	private List<BigDecimal> dayFLows(JSONArray arr, List<String> time, int nowIndex) {
		if(arr == null || time == null) return Collections.emptyList();
		int size = arr.size();
		return IntStream.range(0, time.size()).mapToObj(index -> {
			if(size - 1 < index) {
				return null;
			}
			if(nowIndex < index) {
				return null;
			}
			return arr.getJSONObject(index).getBigDecimal("flow");
		}).collect(Collectors.toList());
	}

	private List<String> initTimeData(JSONArray timeArr) {
		if(timeArr == null) return Collections.emptyList();
		return IntStream.range(0, timeArr.size()).mapToObj(index -> timeArr.getJSONObject(index).getString("day")).collect(Collectors.toList());
	}

	private int getNowIndex(List<String> time) {
		String format = DateTimeFormatter.ofPattern("HH:00").format(LocalDateTime.now());
		return time.indexOf(format);
	}

	private List<BigDecimal> getFlows(JSONObject json, List<String> time, int nowIndex, CarDayFlowLineEnum line) {
		if (json == null){
			return null;
		}
		LocalDateTime now = LocalDateTime.now();
		return IntStream.range(0, time.size()).mapToObj(index -> {
			if(line == CarDayFlowLineEnum.DAY && index > nowIndex) {
				return null;
			}
			if(line == CarDayFlowLineEnum.DAY && index == nowIndex && now.getMinute() < 5) {
				return null;
			}
			return json.getBigDecimal(time.get(index));
		}).collect(Collectors.toList());
	}

	/**
	 * 初始化节日车流信息
	 * @param holDayJson
	 * @return
	 */
	private List<PhoneCarHolDayFlowDto> InstallHolDay(JSONObject holDayJson, BigDecimal startFlow) {
		if(holDayJson == null) {
			return Collections.emptyList();
		}
		return holDayJson.keySet().stream().map(e -> {
			JSONArray array = holDayJson.getJSONArray(e);
			PhoneCarHolDayFlowDto dto = new PhoneCarHolDayFlowDto();
			JSONObject flowJson = null;
			if(array != null) {
				flowJson = new JSONObject();
				for(int i = 0 ; i < array.size() ; i++) {
					JSONObject jsonObject = array.getJSONObject(i);
					String key = jsonObject.getString("date");
					if(StringUtils.isNotBlank(key)) {
						flowJson.put(key, jsonObject);
					}
				}
			}
			String[] split = e.split("_");
			dto.setName(split[0]);
			dto.setSort(Integer.valueOf(split[1]));
			List<PhoneCarDayFlowInfoDto> infos = getCarDayFlow(flowJson, startFlow, CarFLowEnum.DAY, CarDayTypeEnum.HOLDAY);
			dto.setInfos(infos);
			int size = infos.size();
			BigDecimal inBoss = IntStream.range(0, size).filter(index -> index > 0 && index < size -1).mapToObj(index -> infos.get(index)).max((o1, o2) -> o1.getAverageIn().compareTo(o2.getAverageIn())).get().getAverageIn();
			BigDecimal outBoss = IntStream.range(0, size).filter(index -> index > 0 && index < size -1).mapToObj(index -> infos.get(index)).max((o1, o2) -> o1.getAverageOut().compareTo(o2.getAverageOut())).get().getAverageOut();
			BigDecimal totalBoss = IntStream.range(0, size).filter(index -> index > 0 && index < size -1).mapToObj(index -> infos.get(index)).max((o1, o2) -> o1.getAverageTotal().compareTo(o2.getAverageTotal())).get().getAverageTotal();
			for(int i = 0 ; i < size ; i++) {
				PhoneCarDayFlowInfoDto pcfDto = infos.get(i);
				if(i == 0) {
					pcfDto.setDate("后一天");
				}else if(i == size - 1) {
					pcfDto.setDate("前一天");
				}else {
					if(inBoss.compareTo(startFlow) > 0 && inBoss.equals(pcfDto.getAverageIn())) {
						pcfDto.setInBoss(true);
					}
					if(outBoss.compareTo(startFlow) > 0 && outBoss.equals(pcfDto.getAverageOut())) {
						pcfDto.setOutBoss(true);
					}
					if(totalBoss.compareTo(startFlow) > 0 && totalBoss.equals(pcfDto.getAverageTotal())) {
						pcfDto.setTotalBoss(true);
					}
				}
			}
			Predicate<PhoneCarDayFlowInfoDto> predicate = entity -> entity.getDate().indexOf("日") >= 0;
			dto.setOut(getSum(infos, PhoneCarDayFlowInfoDto::getAverageOut, predicate));
			dto.setIn(getSum(infos, PhoneCarDayFlowInfoDto::getAverageIn, predicate));
			dto.setTotal(getSum(infos, PhoneCarDayFlowInfoDto::getAverageTotal, predicate));
			dto.setGrowth(getSum(infos, PhoneCarDayFlowInfoDto::getGrowth, predicate));
			dto.setGrowthRate(getSum(infos, PhoneCarDayFlowInfoDto::getGrowthRate, predicate));
			return dto;
		}).sorted((e1, e2) -> e2.getSort() - e1.getSort()).collect(Collectors.toList());
	}

	private <T> BigDecimal getSum(Collection<T> collection, Function<T, BigDecimal> function, Predicate<T> predicate) {
		if(collection.isEmpty()) return new BigDecimal(0);
		return collection.stream().filter(predicate).map(function).reduce(BigDecimal.ZERO, BigDecimal::add);
	}

	/**
	 * 获取日车流信息
	 * @param dayJson
	 * @param startFlow
	 * @param day
	 * @return
	 */
	private List<PhoneCarDayFlowInfoDto> getCarDayFlow(JSONObject flowJson, BigDecimal startFlow, CarFLowEnum flowEnum, CarDayTypeEnum type) {
		SimpleDateFormat beforeFormat = getFormatByFlowEnum(flowEnum, DateFormat.BEFORE);
		SimpleDateFormat format = getFormatByFlowEnum(flowEnum, DateFormat.AFTER);
		if(flowJson == null) {
			return Collections.emptyList();
		}
		return flowJson.keySet().stream().sorted((e1, e2) -> {
			if(e1 == null && e2 == null) {
				return 0;
			}else if(e1 == null) {
				return 1;
			}else if(e2 == null) {
				return -1;
			}
			return e2.compareTo(e1);
		}).map(e -> {
			JSONObject json = flowJson.getJSONObject(e);
			BigDecimal averageIn;
			BigDecimal averageOut;
			BigDecimal averageTotal;
			BigDecimal growth;
			BigDecimal growthRate;
			switch (type) {
			case MONTH:
				averageIn = json.getBigDecimal("averageIn");
				averageOut = json.getBigDecimal("averageOut");
				averageTotal = json.getBigDecimal("averageTotal");
				growth = json.getBigDecimal("growth");
				growthRate = json.getBigDecimal("growthRate");
				break;
			default:
				averageIn = json.getBigDecimal("in");
				averageOut = json.getBigDecimal("out");
				averageTotal = json.getBigDecimal("total");
				growth = json.getBigDecimal("growth");

				try {
					growthRate = json.getBigDecimal("growthRate");
				}catch(Exception ex) {
					growthRate = null;
				}
			}
			PhoneCarDayFlowInfoDto dto = new PhoneCarDayFlowInfoDto();
			dto.setAverageIn(averageIn == null ? startFlow : averageIn);
			dto.setAverageOut(averageOut == null ? startFlow : averageOut);
			dto.setAverageTotal(averageTotal == null ? startFlow : averageTotal);
			dto.setDate(flowDate(e, beforeFormat, format));
			dto.setGrowth(growth == null ? startFlow : growth);
			dto.setGrowthRate(growthRate == null ? startFlow : growthRate);
			return dto;
		}).collect(Collectors.toList());

	}

	/**
	 * 获取总车流信息
	 * @param flowJson
	 * @param startFlow
	 * @param flowEnum
	 * @return
	 */
	private List<PhoneCarFlowDto> getCarTotalFlow(JSONObject flowJson, BigDecimal startFlow, CarFLowEnum flowEnum) {
		SimpleDateFormat beforeFormat = getFormatByFlowEnum(flowEnum, DateFormat.BEFORE);
		SimpleDateFormat format = getFormatByFlowEnum(flowEnum, DateFormat.AFTER);
		if(flowJson == null) {
			return Collections.emptyList();
		}
		return flowJson.keySet().stream().sorted((e1, e2) -> {
			return e2.compareTo(e1);
		}).map(e -> {
			JSONObject json = flowJson.getJSONObject(e);
			BigDecimal draySmallLabelCount = json.getBigDecimal("smallMarkCount");
			BigDecimal draySmallLabelPoint = json.getBigDecimal("smallMarkRatio");
			BigDecimal ujCarCount = json.getBigDecimal("ujCount");
			BigDecimal ujCarPoint = json.getBigDecimal("ujRatio");
			BigDecimal flow = json.getBigDecimal("totalCount");
			PhoneCarFlowDto dto = new PhoneCarFlowDto();
			dto.setDate(flowDate(e, beforeFormat, format));
			dto.setDraySmallLabelCount(draySmallLabelCount == null ? startFlow : draySmallLabelCount);
			dto.setDraySmallLabelPoint(draySmallLabelPoint == null ? startFlow : draySmallLabelPoint);
			dto.setUjCarCount(ujCarCount == null ? startFlow : ujCarCount);
			dto.setUjCarPoint(ujCarPoint == null ? startFlow : ujCarPoint);
			dto.setFlow(flow == null ? startFlow : flow);
			return dto;
		}).collect(Collectors.toList());

	}

	private SimpleDateFormat getFormatByFlowEnum(CarFLowEnum flowEnum, DateFormat formatEnum) {
		switch (flowEnum) {
		case DAY:
			switch (formatEnum) {
			case BEFORE:
				return new SimpleDateFormat(ElectromechanicalConstant.BEFORE_FORMAT_PHONE_CAR_FLOW_DAY);
			default:
				return new SimpleDateFormat(ElectromechanicalConstant.FORMAT_PHONE_CAR_FLOW_DAY);
			}
		case MONTH_DAY:
			switch (formatEnum) {
			case BEFORE:
				return new SimpleDateFormat(ElectromechanicalConstant.BEFORE_FORMAT_PHONE_CAR_FLOW_DAY);
			default:
				return new SimpleDateFormat(ElectromechanicalConstant.FORMAT_PHONE_CAR_FLOW_MONTH_DAY);
			}
		default:
			switch (formatEnum) {
			case BEFORE:
				return new SimpleDateFormat(ElectromechanicalConstant.BEFORE_FORMAT_PHONE_CAR_FLOW_MONTH);
			default:
				return new SimpleDateFormat(ElectromechanicalConstant.FORMAT_PHONE_CAR_FLOW_MONTH);
			}
		}
	}

	private String flowDate(String date, SimpleDateFormat beforeFormat, SimpleDateFormat format) {
		try {
			return format.format(beforeFormat.parse(date));
		} catch (Exception e) {
			System.out.println(date);
			throw new BusinessException("日期格式不支持");
		}
	}

}
