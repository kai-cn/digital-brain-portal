package com.kingroad.brainui.web.carflow.controller;


import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.web.carflow.dto.AbNormalCarDto;
import com.kingroad.brainui.web.carflow.dto.CarFlowQueryDto;
import com.kingroad.brainui.web.carflow.dto.CarFlowResultDto;
import com.kingroad.brainui.web.carflow.dto.CarFlowTrendDto;
import com.kingroad.brainui.web.carflow.dto.FlowDataInfoDto;
import com.kingroad.brainui.web.carflow.dto.SpecialCarFlowInfoDto;


/**
 * 车流量缓存
 * @author Qiuchen
 * @date 2021年3月25日
 */
@Api(tags = "车流信息")
@Validated
@RestController
@RequestMapping("carFlow")
public class CarFlowCacheController {
	
	@Autowired
	private CacheUtil cache;
	
	/**
	 * 获取总车流及金额信息
	 * @return 车流金额信息
	 */
	@GetMapping
	@ApiOperation("详情_总车流及金额信息")
	public JsonResult<CarFlowResultDto> getCarFlowResult(){
		JSONObject json = cache.getJsonByHash(ElectromechanicalConstant.CAR_FLOW_ALL_HASH_CACHE_KEY);
		BigDecimal startFlow = new BigDecimal(0);
		CarFlowResultDto result;
		if(json == null || json.isEmpty()) {
			result = createDefaultVal(startFlow);
		}else {
			result = copyToCarFlowResultDto(json);
		}
		JSONObject abJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_AB_VEHICLE);
		AbNormalCarDto carDto;
		if(json == null || json.isEmpty()) {
			carDto = createCarDefaultVal(startFlow);
		}else {
			carDto = copyToAbCarDto(abJson, startFlow);
		}
		result.setCarDto(carDto);
		return JsonResult.ok(result);
	}

	private AbNormalCarDto copyToAbCarDto(JSONObject abJson, BigDecimal startFlow) {
		BigDecimal total = abJson.getBigDecimal("total");
		BigDecimal smallMar = abJson.getBigDecimal("small_mark");
		BigDecimal uj = abJson.getBigDecimal("u_and_j");
		return new AbNormalCarDto(total == null ? startFlow : total,
				smallMar == null ? startFlow : smallMar, uj == null ? startFlow : uj);
	}

	private AbNormalCarDto createCarDefaultVal(BigDecimal startFlow) {
		return new AbNormalCarDto(startFlow, startFlow, startFlow);
	}

	private CarFlowResultDto createDefaultVal(BigDecimal startFlow) {
		CarFlowResultDto result = new CarFlowResultDto();
		result.setCurPassFlow(startFlow);
		result.setCurServFlow(startFlow);
		result.setDayPassFlow(startFlow);
		result.setDayServFlow(startFlow);
		result.setTotalFee(ElectromechanicalConstant.START_TOTAL_FEE);
		return result;
	}

	/**
	 * 转换总车流及金额信息数据
	 * @param json 缓存数据
	 * @return 总车流及金额信息数据
	 */
	private CarFlowResultDto copyToCarFlowResultDto(JSONObject json) {
		JSONObject flowJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_CAR_FLOW);
		CarFlowResultDto result = new CarFlowResultDto();
		result.setDayPassFlow(flowJson.getBigDecimal("in_car_flow"));
		result.setDayServFlow(flowJson.getBigDecimal("out_car_flow"));
		result.setCurPassFlow(json.getBigDecimal("cur_pass_flow"));
		result.setCurServFlow(json.getBigDecimal("cur_serv_flow"));
		result.setTotalFee(formatFee(json.getString("total_fee")));
		result.setServiceFlowCapacity(json.getBigDecimal("serviceFlowCapacity"));
		return result;
	}
	
	
	/**
	 * 格式化金额
	 * @param value
	 * @return
	 */
	private String formatFee(Object value) {
		if("0".equals(value.toString())) {
			return ElectromechanicalConstant.START_TOTAL_FEE;
		}
		DecimalFormat decimalFormat = new DecimalFormat("###.00");
		return decimalFormat.format(new BigDecimal(value.toString()).divide(new BigDecimal(100), 2, RoundingMode.HALF_UP));
	}
	
	@GetMapping("specialCarFlow")
	@ApiOperation("详情_重点车流量信息")
	public JsonResult<SpecialCarFlowInfoDto> getSpecialCarFlowData(){
		JSONObject json = cache.getJsonByHash(ElectromechanicalConstant.CACHE_SPECIAL_CAR_FLOW);
		SpecialCarFlowInfoDto info = new SpecialCarFlowInfoDto();
		if(json == null || json.isEmpty()) {
			BigDecimal defaultVal = new BigDecimal(0);
			info.setCurPassFlow(defaultVal);
			info.setCurServFlow(defaultVal);
			info.setDayPassFlow(defaultVal);
			info.setDayServFlow(defaultVal);
		}else {
			info.setCurPassFlow(json.getBigDecimal("cur_pass_flow"));
			info.setCurServFlow(json.getBigDecimal("cur_serv_flow"));
			info.setDayPassFlow(json.getBigDecimal("day_pass_flow"));
			info.setDayServFlow(json.getBigDecimal("day_serv_flow"));
		}
		return JsonResult.ok(info);
	}
	
	@GetMapping("carFlowTrend")
	@ApiOperation("详情_车流量变化信息")
	public JsonResult<CarFlowTrendDto> getCarFlowTrendData(CarFlowQueryDto dto){
		JSONObject json = cache.getJsonByHash(ElectromechanicalConstant.CACHE_FLOW_TREND);
		CarFlowTrendDto info = new CarFlowTrendDto();
		String flowType = dto.getFlowType();
		info.setFlowType(flowType);
		if(json == null || json.isEmpty()) {
			initNullCarFlowTrend(info);
			return JsonResult.ok(info);
		}
		JSONArray arr;
		switch(flowType) {
		case ElectromechanicalConstant.CAR_FLOW_TYPE_OUT:
			arr = json.getJSONArray("out");
			break;
		default:
			arr = json.getJSONArray("in");
		}
		if(arr == null || arr.isEmpty()) {
			initNullCarFlowTrend(info);
			return JsonResult.ok(info);
		}
		int size = arr.size();
		List<String> flow = new ArrayList<>(size);
		List<String> time = new ArrayList<>(size);
		for(int i = 0 ; i < size ; i++) {
			JSONObject jo = arr.getJSONObject(i);
			flow.add(jo.getString("flow"));
			time.add(jo.getString("name"));
		}
		FlowDataInfoDto flowDataInfoDto = new FlowDataInfoDto();
		flowDataInfoDto.setValue(flow);
		List<FlowDataInfoDto> flow2 = new ArrayList<>(1);	
		flow2.add(flowDataInfoDto);
		info.setFlow(flow2);
		info.setTime(time);
		return JsonResult.ok(info);
	}

	private void initNullCarFlowTrend(CarFlowTrendDto dto) {
		int hour = LocalDateTime.now().getHour();
		List<String> flow = new ArrayList<>(hour + 1);
		List<String> time = new ArrayList<>(hour + 1);
		for(int i = 0 ; i <= hour ; i++) {
			flow.add("0");
			if(i < 10) {
				time.add("0" + i + ":00");
			}else {
				time.add(i + ":00");
			}
		}
		FlowDataInfoDto flowDataInfoDto = new FlowDataInfoDto();
		flowDataInfoDto.setValue(flow);
		List<FlowDataInfoDto> flow2 = new ArrayList<>(1);
		flow2.add(flowDataInfoDto);
		dto.setFlow(flow2);
		dto.setTime(time);
	}
	
}
