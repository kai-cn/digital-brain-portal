package com.kingroad.brainui.phone.servicearea.controller;

import java.util.*;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.fastjson.JSONObject;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.phone.servicearea.dto.AbVehicleDto;
import com.kingroad.brainui.phone.servicearea.dto.ServiceCarDto;
import com.kingroad.brainui.phone.servicearea.dto.ServiceCarInfoDto;
import com.kingroad.brainui.resultutils.JsonResult;

@Api(tags = "移动端服务区")
@RestController
@RequestMapping("phone/serviceArea")
public class ServiceAreaController {

	@Autowired
	private CacheUtil cache;
	
	@GetMapping("totalCarFlow")
	@ApiOperation("详情_两客一危信息")
	public JsonResult<AbVehicleDto> getTotalCarFlow(){
		AbVehicleDto result = new AbVehicleDto();
		//服务区json
		JSONObject serverAreaJson = cache.getJsonByHash(ElectromechanicalConstant.SERVER_AREA_HASH_CACHE_KEY);
		//两客一危json
		JSONObject abJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_SERVICE_AB_VEHICLE);
		result.setAreaCount(serverAreaJson == null ? 0 : serverAreaJson.size());
		result.setUseAreaCount(abJson == null ? 0 : abJson.size());
		//TODO 
		Map<String, String> serverMap = new HashMap<String, String>();
		serverAreaJson.keySet().stream().forEach( key -> serverMap.put(serverAreaJson.getJSONObject(key).getString("serviceCode"), serverAreaJson.getJSONObject(key).getString("serviceName")));
		
		List<ServiceCarDto> dtos = abJson == null ? Collections.emptyList() : abJson.keySet().stream().map(key -> {
			ServiceCarDto dto = new ServiceCarDto();
			//dto.setName(serverAreaJson.getJSONObject(key).getString("serviceName"));
			//TODO 
			dto.setName(serverMap.get(key));
			
			JSONObject areaAbJson = abJson.getJSONObject(key);
			List<ServiceCarInfoDto> collect = areaAbJson.keySet().stream().map(carCode -> {
				JSONObject json = areaAbJson.getJSONObject(carCode);
				ServiceCarInfoDto info = new ServiceCarInfoDto();
				info.setCarCode(carCode.substring(0,carCode.length() -3) + "***");
				info.setCarType(json.getString("is_species"));
				info.setCarTypeName(fillCarTypeName(info.getCarType()));
				info.setInTime(json.getString("income_time"));
				info.setStopTime(json.getBigDecimal("duration"));
				return info;
			}).collect(Collectors.toList());
			dto.setCarCount(collect.size());
			//进入时间从最新到最后
			collect.sort(Comparator.comparing(ServiceCarInfoDto::getStopTime));
			dto.setCarInfos(collect);
			return dto;
		}).collect(Collectors.toList());
		result.setDtos(dtos);
		List<ServiceCarInfoDto> collect = dtos.stream().flatMap(e -> e.getCarInfos().stream()).collect(Collectors.toList());
		result.setTotal(collect.size());
		result.setPassengeraCount(passengerCount(collect, "012"));
		result.setPassengerbCount(passengerCount(collect, "011"));
		result.setPassengercCount(passengerCount(collect, "030", "031", "032"));
		//两客一危服务区按停放车辆数从大到小排名
		result.getDtos().sort(Comparator.comparing(ServiceCarDto::getCarCount,Comparator.reverseOrder()));

		return JsonResult.ok(result);
	}
	
	private int passengerCount(List<ServiceCarInfoDto> collect, String... code) {
		if(collect.isEmpty()) return 0;
		List<String> asList = Arrays.asList(code);
		return (int)collect.stream().filter(e -> asList.indexOf(e.getCarType()) >= 0).count();
	}

	private String fillCarTypeName(String carType) {
		if(StringUtils.isBlank(carType)) return null;
		switch(carType) {
		case "011":
			return "班车客运";
		case "012":
			return "包车客运";
		case "030":
			return "道路危险货物运输";
		case "031":
			return "经营性道路危险货物运输";
		case "032":
			return "非经营性危险货物运输";
		}
		return null;
	}
}
