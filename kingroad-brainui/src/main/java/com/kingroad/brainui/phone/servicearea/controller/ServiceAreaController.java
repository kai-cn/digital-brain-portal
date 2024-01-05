package com.kingroad.brainui.phone.servicearea.controller;

import cn.hutool.core.bean.BeanUtil;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.pc.cacheentity.servicearea.ServiceAreaInfo;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaMainBoardVo;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaPopupVehicleDto;
import com.kingroad.brainui.pc.servicearea.service.ServiceAreaService;
import com.kingroad.brainui.phone.servicearea.dto.AbVehicleDto;
import com.kingroad.brainui.phone.servicearea.dto.ServiceCarDto;
import com.kingroad.brainui.phone.servicearea.dto.ServiceCarInfoDto;
import com.kingroad.brainui.phone.servicearea.service.AreaPhoneService;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import com.kingroad.brainui.utils.AuthFilterUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;
import java.util.stream.Collectors;

@Api(tags = "移动端服务区")
@RestController
@RequestMapping("phone/serviceArea")
public class ServiceAreaController {

	@Autowired
	private CacheUtil cache;

	@Autowired
	private PermissionService permissionService;

	@Autowired
	private AreaPhoneService areaPhoneService;

	@Autowired
	private ServiceAreaService serviceAreaService;

	@Autowired
	AuthFilterUtil authFilterUtil;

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

	@GetMapping("totalVehicleCondition")
	@ApiOperation("两客一危停放情况")
	public JsonResult<AbVehicleDto> totalVehicleCondition(){
		PermissionDto permissionInfo = permissionService.getPermissionInfo();
		List<String> sectionCodeList = Arrays.asList(permissionInfo.getSectionCode().split(","));
		Map<String, ServiceAreaInfo> cacheBasicMap = RedisCacheConvertUtils.getCacheToMap(ServiceAreaInfo.class);
		// 服务区唯一编码集合
		Set<String> idCards = cacheBasicMap.values().stream().filter(e -> sectionCodeList.contains(e.getSectionCode())).map(ServiceAreaInfo::getIdCard).collect(Collectors.toSet());

		AbVehicleDto result = new AbVehicleDto();
		int passengeraCount = 0;
		int passengerbCount = 0;
		int passengercCount = 0;

		// 存在两客一危服务区编码集
		Set<String> tempSet = new HashSet<>();
		for (String idCard : idCards) {
			ServiceAreaInfo serviceAreaInfo = cacheBasicMap.get(idCard);

			if(!BeanUtil.isEmpty(serviceAreaInfo)){
				if(!tempSet.contains(serviceAreaInfo.getServiceCode())){
					tempSet.add(serviceAreaInfo.getServiceCode());
					ServiceAreaPopupVehicleDto popupVehicle = areaPhoneService.getPopupVehicle(cacheBasicMap, serviceAreaInfo.getServiceCode());
					if(!BeanUtil.isEmpty(popupVehicle)){
						passengeraCount += popupVehicle.getCharteredTransportCount();//包车
						passengerbCount += popupVehicle.getScheduledTransportCount();//班车
						passengercCount += popupVehicle.getHazardousGoodsFreightCount();//危险品
					}
				}
			}
		}

		ServiceAreaMainBoardVo serviceAreaMainBoardVo = serviceAreaService.mainBoard();
		authFilterUtil.serviceAreaMainBoardVoFilter(serviceAreaMainBoardVo);

		result.setTotal(passengeraCount + passengerbCount + passengercCount);
		result.setPassengeraCount(passengeraCount);
		result.setPassengerbCount(passengerbCount);
		result.setPassengercCount(passengercCount);

		result.setAreaCount(serviceAreaMainBoardVo.getTotalCount());//服务区数
		result.setUseAreaCount(serviceAreaMainBoardVo.getVehicleCount());//服务区停车数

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
