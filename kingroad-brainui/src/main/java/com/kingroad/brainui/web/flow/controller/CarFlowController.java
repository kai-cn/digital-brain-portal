package com.kingroad.brainui.web.flow.controller;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import shz.p.Message;
import shz.p.PRException;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.web.flow.dto.FlowInfoDto;
import com.kingroad.brainui.web.flow.dto.FlowRankDto;
import com.kingroad.brainui.web.flow.dto.FlowRankInfoDto;
import com.kingroad.brainui.web.flow.dto.FlowTypeQueryDto;
import com.kingroad.brainui.web.flow.dto.FlowTypeRankQueryDto;

@Api(tags = "流量信息")
@RequestMapping("flow")
public class CarFlowController {

	@Autowired
	private CacheUtil cache;

	@Deprecated
	@GetMapping("flowInfo")
	@ApiOperation("列表_流量排行（已废弃）")
	public JsonResult<List<FlowInfoDto>> getFlowInfo(@Validated FlowTypeQueryDto dto) {
		JSONArray arr;
		switch (dto.getFlowType()) {
		// 断面
		case ElectromechanicalConstant.FLOW_TYPE_WARN:
			arr = cache.getJsonArrByHashCache(ElectromechanicalConstant.CACHE_FLOW_RANK,
					ElectromechanicalConstant.FLOW_TYPE_WARN_CACHE_KEY_NAME);
			break;
		// 服务区
		case ElectromechanicalConstant.FLOW_TYPE_SERVICE_AREA:
			JSONObject serviceAreaObject = cache.getJsonByHashCache(ElectromechanicalConstant.CACHE_FLOW_RANK,
					ElectromechanicalConstant.FLOW_TYPE_SERVICE_AREA_CACHE_KEY_NAME);
			arr = serviceAreaObject == null ? null : serviceAreaObject.getJSONArray("total");
			break;
		// 收费站
		case ElectromechanicalConstant.FLOW_TYPE_TOLL:
			JSONObject tollObject = cache.getJsonByHashCache(ElectromechanicalConstant.CACHE_FLOW_RANK,
					ElectromechanicalConstant.FLOW_TYPE_TOLL_CACHE_KEY_NAME);
			arr = tollObject == null ? null : tollObject.getJSONArray("total");
			break;
		default:
			throw PRException.of(Message.UnsupportedOperationException);
		}
		if (arr == null || arr.isEmpty()) {
			return JsonResult.ok(Collections.emptyList());
		}

		int n = Math.min(arr.size(), dto.getN());
		boolean flag = "phone".equals(dto.getSource());
		List<FlowInfoDto> result = new ArrayList<>(n);
		for (int i = 0; i < n; i++) {
			JSONObject json = arr.getJSONObject(i);
			String name;
			if(flag) {
				name = json.getString("name") + "-" + json.getString("sectionName") + "段" + "-" + json.getString("orgName");
			}else {
				name = json.getString("name");
			}
			FlowInfoDto info = new FlowInfoDto();
			info.setFlowType(dto.getFlowType());
			info.setCode(json.getString("code"));
			info.setName(name);
			info.setFlowCount(json.getBigDecimal("flow"));
			result.add(info);
		}
		return JsonResult.ok(result);
	}

	@Deprecated
	@GetMapping("flowRank")
	@ApiOperation("列表_流量排行弹框（已废弃）")
	public JsonResult<FlowRankDto> getFlowRank(@Validated FlowTypeRankQueryDto dto) {
		String flowType = dto.getFlowType();
		FlowRankDto result = new FlowRankDto();
		result.setFlowType(flowType);
		switch (flowType) {
		case ElectromechanicalConstant.FLOW_TYPE_WARN:// 断面
			initWarnFlow(result);
			break;
		case ElectromechanicalConstant.FLOW_TYPE_SERVICE_AREA:// 服务区
			initServiceAreaType(result);
			break;
		case ElectromechanicalConstant.FLOW_TYPE_TOLL:// 收费站
			initTollFlowType(result);
			break;
		default:
			throw PRException.of(Message.UnsupportedOperationException);
		}
		filterByName(result, dto);
		
		return JsonResult.ok(result);
	}
	
	/**
	 * 根据名称过滤结果集
	 * @param result 流量结果集
	 * @param dto 流量排行弹框查询信息
	 */
	private void filterByName(FlowRankDto result, FlowTypeRankQueryDto dto) {
		Integer n = dto.getN();
		String name = dto.getName();
		String orderBy = dto.getOrderBy();
		List<FlowRankInfoDto> inFlow = result.getInFlow();
		List<FlowRankInfoDto> outFlow = result.getOutFlow();
		if (StringUtils.isBlank(name)) {
			result.setInFlow(subFlowRankInfoArr(inFlow, n, orderBy));
			result.setOutFlow(subFlowRankInfoArr(outFlow, n, orderBy));
		}else {
			result.setInFlow(subFlowRankInfoArrByName(getFlowRankInfoArrByJsonArrAndName(inFlow, name), n, orderBy));
			result.setOutFlow(subFlowRankInfoArrByName(getFlowRankInfoArrByJsonArrAndName(outFlow, name), n, orderBy));
		}
		BigDecimal defaultVal = new BigDecimal(0);
		if(inFlow.isEmpty()) {
			result.setMaxInFlowCount(defaultVal);
		}else {
			FlowRankInfoDto maxInFlowDto = StringUtils.isNotBlank(name) || ElectromechanicalConstant.ORDERBY_DESC.equals(orderBy) ? inFlow.get(0) : inFlow.get(inFlow.size() - 1);
			result.setMaxInFlowCount(maxInFlowDto.getFlowCount());
		}
		if(outFlow.isEmpty()) {
			result.setMaxOutFlowCount(defaultVal);
		}else {
			FlowRankInfoDto maxOutFlowDto = StringUtils.isNotBlank(name) || ElectromechanicalConstant.ORDERBY_DESC.equals(orderBy) ? outFlow.get(0) : outFlow.get(outFlow.size() - 1);
			result.setMaxOutFlowCount(maxOutFlowDto.getFlowCount());
		}
	}

	/**
	 * 初始化收费站流量信息
	 * @param result 信息容器
	 */
	private void initTollFlowType(FlowRankDto result) {
		JSONObject json = cache.getJsonByHashCache(ElectromechanicalConstant.CACHE_FLOW_RANK,
				ElectromechanicalConstant.FLOW_TYPE_TOLL_CACHE_KEY_NAME);
		JSONArray inArr = json.getJSONArray("in");
		JSONArray outArr = json.getJSONArray("out");
		result.setInFlow(getFlowRankInfoArrByJsonArr(inArr));
		result.setOutFlow(getFlowRankInfoArrByJsonArr(outArr));
	}

	/**
	 * 初始化服务区流量信息
	 * @param result 信息容器
	 */
	private void initServiceAreaType(FlowRankDto result) {
		JSONObject json = cache.getJsonByHashCache(ElectromechanicalConstant.CACHE_FLOW_RANK,
				ElectromechanicalConstant.FLOW_TYPE_SERVICE_AREA_CACHE_KEY_NAME);
		JSONArray upArr = json.getJSONArray("up");
		JSONArray downArr = json.getJSONArray("down");
		result.setInFlow(getFlowRankInfoArrByJsonArr(upArr));
		result.setOutFlow(getFlowRankInfoArrByJsonArr(downArr));
	}

	/**
	 * 初始化断面流量信息
	 * @param result 信息容器
	 */
	@SuppressWarnings("unchecked")
	private void initWarnFlow(FlowRankDto result) {
		JSONArray arr = cache.getJsonArrByHashCache(ElectromechanicalConstant.CACHE_FLOW_RANK,
				ElectromechanicalConstant.FLOW_TYPE_WARN_CACHE_KEY_NAME);
		result.setInFlow(getFlowRankInfoArrByJsonArr(arr));
		result.setOutFlow(Collections.EMPTY_LIST);
	}

	private List<FlowRankInfoDto> subFlowRankInfoArrByName(List<FlowRankInfoDto> list, int sub, String orderBy){
		List<FlowRankInfoDto> result = new ArrayList<>(sub);
		if (ElectromechanicalConstant.ORDERBY_DESC.equals(orderBy)) {
			list.sort((o1, o2) -> {
				int compareTo = o2.getFlowCount().compareTo(o1.getFlowCount());
				return compareTo == 0 ? -1 : compareTo;
			});
		} else {
			list.sort((o1, o2) -> {
				int compareTo = o1.getFlowCount().compareTo(o2.getFlowCount());
				return compareTo == 0 ? -1 : compareTo;
			});
		}
		int size = list.size();
		for (int i = 0; i < size && i < sub; i++) {
			result.add(list.get(i));
		}
		return result;
	}
	
	private List<FlowRankInfoDto> getFlowRankInfoArrByJsonArrAndName(List<FlowRankInfoDto> list, String name) {
		List<FlowRankInfoDto> result = new ArrayList<>(1);
		list.sort((o1, o2) -> o2.getFlowCount().compareTo(o1.getFlowCount()));
		if (list != null) {
			for (int i = 0; i < list.size(); i++) {
				FlowRankInfoDto dto = list.get(i);
				String infoName = dto.getName();
				if (StringUtils.isNotBlank(infoName) && infoName.contains(name)) {
					FlowRankInfoDto flowRankInfoDto = new FlowRankInfoDto();
					flowRankInfoDto.setFlowCount(dto.getFlowCount());
					flowRankInfoDto.setName(infoName);
					flowRankInfoDto.setSort(i + 1);
					result.add(flowRankInfoDto);
				}
			}
		}
		return result;
	}

	private List<FlowRankInfoDto> subFlowRankInfoArr(List<FlowRankInfoDto> list, int sub, String orderBy) {
		List<FlowRankInfoDto> result = new ArrayList<>(sub);
		if (ElectromechanicalConstant.ORDERBY_DESC.equals(orderBy)) {
			list.sort((o1, o2) -> {
				int compareTo = o2.getFlowCount().compareTo(o1.getFlowCount());
				return compareTo == 0 ? -1 : compareTo;
			});
		} else {
			list.sort((o1, o2) -> {
				int compareTo = o1.getFlowCount().compareTo(o2.getFlowCount());
				return compareTo == 0 ? -1 : compareTo;
			});
		}
		int size = list.size();
		for (int i = 0; i < size && i < sub; i++) {
			FlowRankInfoDto flowRankInfoDto = list.get(i);
			if(ElectromechanicalConstant.ORDERBY_DESC.equals(orderBy)) {
				flowRankInfoDto.setSort(i + 1);
			}else {
				flowRankInfoDto.setSort(size - i);
			}
			result.add(flowRankInfoDto);
		}
		return result;
	}

	private List<FlowRankInfoDto> getFlowRankInfoArrByJsonArr(JSONArray arr) {
		int size = 0;
		if (arr != null && arr.size() > 0) {
			size = arr.size();
		}
		List<FlowRankInfoDto> result = new ArrayList<>(size);
		if (arr != null) {
			for (int i = 0; i < size; i++) {
				JSONObject jsonObject = arr.getJSONObject(i);
				FlowRankInfoDto flowRankInfoDto = new FlowRankInfoDto();
				flowRankInfoDto.setFlowCount(jsonObject.getBigDecimal("flow"));
				flowRankInfoDto.setName(jsonObject.getString("name"));
				flowRankInfoDto.setCode(jsonObject.getString("code"));
				result.add(flowRankInfoDto);
			}
		}
		return result;
	}

}
