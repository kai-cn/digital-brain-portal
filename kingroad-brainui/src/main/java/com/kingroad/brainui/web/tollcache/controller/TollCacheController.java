package com.kingroad.brainui.web.tollcache.controller;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.google.common.collect.Lists;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.enums.BlockLevel;
import com.kingroad.brainui.enums.CarNameEnum;
import com.kingroad.brainui.enums.CarTypeEnum;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.utils.ReflectBeanUtil;
import com.kingroad.brainui.web.tollcache.dto.*;
import com.nimbusds.jose.util.JSONObjectUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.ObjectUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 收费站车道
 * @author Qiuchen
 * @date 2021年3月25日
 */
@Slf4j
@Api(tags = "收费站车道")
@RestController
@RequestMapping("toll")
public class TollCacheController {

	@Autowired
	private CacheUtil cache;

	/**
	 * 获取收费站车道关闭数据统计信息
	 * @return 收费站车道关闭数据统计信息
	 */
	@GetMapping("tollCloseData")
	@ApiOperation("详情_收费站车道关闭数据统计信息")
	public JsonResult<TollCloseDataInfoDto> getTollCloseDataInfo(){
		JSONObject tollCloseJson = cache.getJsonByHash(ElectromechanicalConstant.TOLL_CLOSE_STATIC_HASH_CACHE_KEY);
		JSONObject laneCloseJson = cache.getJsonByHash(ElectromechanicalConstant.LANE_CLOSE_STATIC_HASH_CACHE_KEY);
		TollCloseDataInfoDto tcdid = new TollCloseDataInfoDto();
		tcdid.setTollCloseNum(tollCloseJson.size());
		tcdid.setLaneCloseNum(laneCloseJson.size());
		return JsonResult.ok(tcdid);
	}

	/**
	 * 获取收费站详情信息
	 * @return 收费站详情信息
	 */
	@GetMapping("tollInfo")
	@ApiOperation("详情_收费站详情信息")
	public JsonResult<TollInfoDto> getTollInfoByTollCode(@Validated TollInfoQueryDto dto){
		TollInfoDto tollInfoDto = new TollInfoDto();
		String code = dto.getCode();
		try {
			/** 拿取对应的收费站信息 */
			JSONObject tollCacheJson = cache.getJsonByHashCache(ElectromechanicalConstant.TOLL_HASH_CACHE_KEY, code);
			/** 获取主键信息 */
			String tollKey = tollCacheJson.getString(ElectromechanicalConstant.TOLL_CACHE_KEY_NAME);
			/** 根据主键信息获取收费站信息 */
			JSONObject tollInfoJson = cache.getJsonByHashCache(ElectromechanicalConstant.CACHE_TOLLAGE_INFO, tollKey);

			/** 获取车道信息 */
			JSONArray laneArr = cache.getJsonArrByHashCache(ElectromechanicalConstant.CACHE_TOLLAGE_LANE_STATUS, tollKey);

			/** 根据收费站主键查询当日收费站金额 */
			String tollFeeInfo = cache.getStringByHashCache(ElectromechanicalConstant.CACHE_TOLLAGE_FEE, code);

			BigDecimal start = new BigDecimal(0);
			String tollageName = tollInfoJson.getString(toUpString("tollgate_name"));
			if(!StringUtils.isEmpty(tollageName)) {
				tollInfoDto.setTollageName(tollageName.toString());
			}
			String sectionName = tollInfoJson.getString(toUpString("section_name"));
			if(!ObjectUtils.isEmpty(sectionName)) {
				tollInfoDto.setSectionName(sectionName.toString());
			}
			//入口开放车道数量
			BigDecimal inLaneOpenNumber = tollInfoJson.getBigDecimal(toUpString("in_lane_open_number"));
			tollInfoDto.setInLaneOpenNumber(inLaneOpenNumber == null ? start : inLaneOpenNumber);
			//入口关闭车道数量
			BigDecimal inLaneCloseNumber = tollInfoJson.getBigDecimal(toUpString("in_lane_close_number"));
			tollInfoDto.setInLaneCloseNumber(inLaneCloseNumber== null? start : inLaneCloseNumber);
			//出口车道开放数量
			BigDecimal outLaneOpenNumber = tollInfoJson.getBigDecimal(toUpString("out_lane_open_number"));
			tollInfoDto.setOutLaneOpenNumber(outLaneOpenNumber == null ? start : outLaneOpenNumber);
			//出口车道关闭数量
			BigDecimal outLaneCloseNumber = tollInfoJson.getBigDecimal(toUpString("out_lane_close_number"));
			tollInfoDto.setOutLaneCloseNumber(outLaneCloseNumber == null ? null : outLaneCloseNumber);

			tollInfoDto.setTollTotalFeeFormat(StringUtils.isBlank(tollFeeInfo) ? "0.00" : formatFee(tollFeeInfo));

			String inCarFlow = cache.getStringByHashCache(ElectromechanicalConstant.CACHE_TOLLAGE_CAR_FLOW, code + "in_car_flow");
			if(StringUtils.isNotBlank(inCarFlow)) {
				tollInfoDto.setInCarFlow(new BigDecimal(inCarFlow));
			}
			String inCarFlowRank = cache.getStringByHashCache(ElectromechanicalConstant.CACHE_TOLLAGE_CAR_FLOW, code + "in_flow_rank");
			if(StringUtils.isNotBlank(inCarFlowRank)) {
				tollInfoDto.setInCarFlowRank(new BigDecimal(inCarFlowRank));
			}
			String outCarFlow = cache.getStringByHashCache(ElectromechanicalConstant.CACHE_TOLLAGE_CAR_FLOW, code + "out_car_flow");
			if(StringUtils.isNotBlank(outCarFlow)) {
				tollInfoDto.setOutCarFlow(new BigDecimal(outCarFlow));
			}
			String outCarFlowRank = cache.getStringByHashCache(ElectromechanicalConstant.CACHE_TOLLAGE_CAR_FLOW, code + "out_flow_rank");
			if(StringUtils.isNotBlank(outCarFlowRank)) {
				tollInfoDto.setOutCarFlowRank(new BigDecimal(outCarFlowRank));
			}
			tollInfoDto.setControlNum(tollInfoDto.getInLaneCloseNumber()
					.add(tollInfoDto.getInLaneOpenNumber())
					.add(tollInfoDto.getOutLaneCloseNumber())
					.add(tollInfoDto.getOutLaneOpenNumber()));
			initLaneTypeCount(tollInfoDto, laneArr);
		}catch(Exception e) {
			log.info("收费站编码:" + code + "数据有误");
		}
		return JsonResult.ok(tollInfoDto);
	}

	private void initLaneTypeCount(TollInfoDto tollInfoDto, JSONArray laneArr) {
		if(laneArr == null || laneArr.isEmpty()) {
			return;
		}
		for(int i = 0 ; i < laneArr.size() ; i++) {
			JSONObject json = laneArr.getJSONObject(i);
			String laneType = json.getString("LANE_TYPE");
			if("ETC车道".equals(laneType)) {
				tollInfoDto.setEtc(tollInfoDto.getEtc() + 1);
			}else if("MTC车道".equals(laneType)) {
				tollInfoDto.setMtc(tollInfoDto.getMtc() + 1);
			}else {
				tollInfoDto.setHybrid(tollInfoDto.getHybrid() + 1);
			}
		}
	}

	private String toUpString(String str) {
		return str.toUpperCase();
	}

	/**
	 * 格式化金额
	 * @param value
	 * @return
	 */
	private String formatFee(Object value) {
		DecimalFormat decimalFormat = new DecimalFormat("###.00");
		return decimalFormat.format(new BigDecimal(value.toString()).divide(new BigDecimal(100)));
	}

	/**
	 * 获取车型统计数据
	 * @param dto 查询车型数据
	 * @return 车型统计数据
	 */
	@GetMapping("carData")
	@ApiOperation("列表_车名-车型数据")
	public JsonResult<CarDataDto> getCarDataByTollCode(@Validated CarDataQueryDto dto){
		CarDataDto carData = new CarDataDto();
		List<CarNameEnum> carNames = CarNameEnum.getByCarType(dto.getCarType());
		carNames.sort((o1, o2) -> o1.getKey().compareTo(o2.getKey()));
		int size = carNames.size();
		List<String> carName = new ArrayList<>(carNames.size());
		List<String> keyList = new ArrayList<>(carNames.size());
		for (CarNameEnum car : carNames) {
			carName.add(car.getName());
			keyList.add(car.getKey());
		}
		carData.setCarName(carName);
		BigDecimal defaultVal = new BigDecimal(0);
		String code = dto.getCode();
		/** 拿取对应的收费站信息 */
		JSONObject tollCacheJson = cache.getJsonByHashCache(ElectromechanicalConstant.TOLL_HASH_CACHE_KEY, code);
		if(tollCacheJson == null || tollCacheJson.isEmpty()) {
			return JsonResult.ok(createCarDataDefaultVal(carData, size, defaultVal));
		}
		JSONObject json = cache.getJsonByHash(ElectromechanicalConstant.CACHE_TOLLAGE_CAR_TYPE_FLOW + code);
		if(json == null || json.isEmpty()) {
			createCarDataDefaultVal(carData, size, defaultVal);
		}else {
			createCarDataVal(carData, size, defaultVal, json, keyList);
		}
		return JsonResult.ok(carData);
	}

	/**
	 * 根据json结果集创建收费站车型统计数据
	 * @param carData 车型统计数据
	 * @param size 展示数据长度
	 * @param defaultVal 默认数据值
	 * @param keyList 车型对应的键
	 * @param json
	 */
	private void createCarDataVal(CarDataDto carData, int size, BigDecimal defaultVal, JSONObject json, List<String> keyList) {
		List<BigDecimal> outSeries = new ArrayList<>(size);
		List<BigDecimal> inSeries = new ArrayList<>(size);
		for(String key : keyList) {
			BigDecimal out = json.getBigDecimal("out_" + key);
			BigDecimal in = json.getBigDecimal("in_" + key);
			outSeries.add(out == null ? defaultVal : out);
			inSeries.add(in == null ? defaultVal : in);
		}
		carData.setInSeries(inSeries);
		carData.setOutSeries(outSeries);
	}

	/**
	 * 创建默认收费站车型统计数据
	 * @param carData 车型统计数据
	 * @param size 展示数据长度
	 * @param defaultVal 默认数据值
	 * @return 默认收费站车型统计数据
	 */
	private CarDataDto createCarDataDefaultVal(CarDataDto carData, int size, BigDecimal defaultVal) {
		List<BigDecimal> defaultList = new ArrayList<>(size);
		for(int i = 0 ; i < size ; i++) {
			defaultList.add(defaultVal);
		}
		carData.setInSeries(defaultList);
		carData.setOutSeries(defaultList);
		return carData;
	}

	/**
	 * 获取车型列表
	 * @return
	 */
	@GetMapping("carType")
	@ApiOperation("列表_车型列表")
	public JsonResult<List<CarTypeResultDto>> getCarType(){
		CarTypeEnum[] values = CarTypeEnum.values();
		Arrays.sort(values, (o1, o2) -> o1.getSort().compareTo(o2.getSort()));
		List<CarTypeResultDto> result = new ArrayList<>(values.length);
		for (CarTypeEnum carTypeEnum : values) {
			result.add(ReflectBeanUtil.copy(carTypeEnum, CarTypeResultDto.class));
		}
		return JsonResult.ok(result);
	}

	@GetMapping("tollRamp")
	@ApiOperation("详情_收费站拥堵详情")
	public JsonResult<TollRampInfoDto> getTollRampInfo(@Validated TollInfoQueryDto dto){
		TollRampInfoDto result = new TollRampInfoDto();
		String code = dto.getCode();
		JSONObject tollCacheJson = cache.getJsonByHashCache(ElectromechanicalConstant.TOLL_HASH_CACHE_KEY, code);
		String tollKey = tollCacheJson.getString(ElectromechanicalConstant.TOLL_CACHE_KEY_NAME);
		String tollName = tollCacheJson.getString("tollName");
		JSONObject ramp = cache.getJsonByHash(ElectromechanicalConstant.CACHE_TOLL_YD_BD);
		/** 根据主键信息获取收费站信息 */
		JSONObject tollInfoJson = cache.getJsonByHashCache(ElectromechanicalConstant.CACHE_TOLLAGE_INFO, tollKey);
		result.setCode(code);
		if(ramp.size() == 0) {
			result.setStatus(BlockLevel.V_0.getValue());
		}else {
			for (String key:ramp.keySet()) {
				JSONObject jsonObject = ramp.getJSONObject(key);
				String stationName = jsonObject.getString("stationName");
				if (tollName.equals(stationName)){
					result.setCongestDurationMin(jsonObject.getBigDecimal("duration"));
					result.setCongestLength(jsonObject.getBigDecimal("congestLength").multiply(new BigDecimal("1000")));
					result.setInOutType(jsonObject.getInteger("inOut")==1?"2":"1");
					result.setStatus(BlockLevel.getByLength(result.getCongestLength().intValue()).getValue());
				}else {
					result.setStatus("0");
				}
			}

		}
		result.setOrgName(tollInfoJson.getString(toUpString("section_name")));
		return JsonResult.ok(result);
	}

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
