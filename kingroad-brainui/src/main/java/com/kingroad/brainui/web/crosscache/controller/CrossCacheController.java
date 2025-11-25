package com.kingroad.brainui.web.crosscache.controller;

import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.google.common.base.Joiner;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.enums.*;
import com.kingroad.brainui.exception.BusinessException;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import com.kingroad.brainui.utils.DateTimeUtil;
import com.kingroad.brainui.utils.ReflectBeanUtil;
import com.kingroad.brainui.web.crosscache.dto.*;
import com.kingroad.brainui.web.crosscache.service.CrossEquipmentIpService;
import com.kingroad.brainui.web.video.dto.CameraResultDto;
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
import shz.ToList;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * 卡口缓存控制器
 *
 * @author Qiuchen
 * @date 2021年3月24日
 */
@Api(tags = "卡口信息")
@Slf4j
@Validated
@RestController
@RequestMapping("cross")
@SuppressWarnings("unchecked")
public class CrossCacheController {

	@Autowired
	private CacheUtil cache;

	/**
	 * 卡口类型列表
	 *
	 * @return 卡口类型数据列表
	 */
	@GetMapping("crossFlag")
	@ApiOperation("列表_卡口类型")
	public JsonResult<List<CrossFlagResultDto>> getCrossFlag() {
		CrossFlagEnum[] values = CrossFlagEnum.values();
		List<CrossFlagResultDto> result = new ArrayList<>();
		for (CrossFlagEnum cross : values) {
			result.add(ReflectBeanUtil.copy(cross, CrossFlagResultDto.class));
		}
		if (!result.isEmpty()) {
			result.sort((o1, o2) -> o1.getType().compareTo(o2.getType()));
		}
		return JsonResult.ok(result);
	}

	/**
	 * 根据类型查询出展示的 门架、收费站、服务区 基本信息数据 如果名称为null则不加入展示列表中
	 *
	 * @param dto 类型{1:门架, 2:收费站, 3:服务区}
	 * @return 卡口基础数据
	 */
	@Deprecated
	@GetMapping("crossNameListByCrossFlag")
	@ApiOperation("列表_卡口数据信息（已废弃）")
	public JsonResult<List<CrossBaseResultDto>> getCrossNameListByCrossFlag(@Validated CrossTypeQueryDto dto) {
		JSONObject json;
		String type = dto.getType();
		switch (type) {
			/** 门架类型 */
			case ElectromechanicalConstant.CROSS_FLAG_GANTRY:
				json = cache.getJsonByHash(ElectromechanicalConstant.GANTRY_HASH_CACHE_KEY);
				break;
			/** 服务区类型 */
			case ElectromechanicalConstant.CROSS_FLAG_SERVER_AREA:
				json = cache.getJsonByHash(ElectromechanicalConstant.SERVER_AREA_HASH_CACHE_KEY);
				break;
			/** 收费站类型 */
			default:
				json = cache.getJsonByHash(ElectromechanicalConstant.TOLL_HASH_CACHE_KEY);
		}

		if (json == null || json.isEmpty()) {
			return JsonResult.ok(Collections.EMPTY_LIST);
		}

		List<CrossBaseResultDto> result = new ArrayList<>(json.size());
		// 根据名称筛选数据
		filterResultByName(result, json, type);
		return JsonResult.ok(result);
	}

	/**
	 * 根据名称筛选数据
	 *
	 * @param result 结果集容器(筛选对象集)
	 * @param json   门架 / 收费站 / 服务区数据
	 * @param type   门架 / 收费站 / 服务区 类型
	 */
	private void filterResultByName(List<CrossBaseResultDto> result, JSONObject json, String type) {
		String name;
		for (Entry<String, Object> entry : json.entrySet()) {
			CrossBaseResultDto cbr = new CrossBaseResultDto();
			String key = entry.getKey();
			JSONObject jo = json.getJSONObject(key);
			switch (type) {
				case ElectromechanicalConstant.CROSS_FLAG_GANTRY:
					if (!"0".equals(jo.getString("isVirtual"))) {
						continue;
					}
					name = jo.getString(ElectromechanicalConstant.GANTRY_CACHE_NAME_KEY);
					break;
				case ElectromechanicalConstant.CROSS_FLAG_TOLL:
					name = jo.getString(ElectromechanicalConstant.TOLL_CACHE_NAME_KEY);
					break;
				default:
					if (!serverIsUp(json.getString("direction"))) {
						continue;
					}
					name = jo.getString(ElectromechanicalConstant.SERVER_AREA_CACHE_NAME_KEY);
			}
			if (name == null) {
				continue;
			}
			cbr.setCode(key);
			cbr.setName(name);
			result.add(cbr);
		}
	}

	/**
	 * 获取卡口信息详情列表
	 *
	 * @param dto 卡口详情查询信息
	 * @return 卡口详情数据列表
	 */
	@GetMapping("crossDataList")
	@ApiOperation("列表_卡口详细信息数据")
	public JsonResult<List<CrossDataResultDto>> getCrossDataList(@Validated CrossDataQueryDto dto) {
		List<CrossDataResultDto> result;
		switch (dto.getType()) {
			/** 门架类型 */
			case ElectromechanicalConstant.CROSS_FLAG_GANTRY:
				result = getCrossDataByGantryHashCache(dto.getCode());
				// 添加门架状态信息
				addCrossStatus(result);
				break;
			/** 服务区类型 */
			case ElectromechanicalConstant.CROSS_FLAG_SERVER_AREA:
				result = getCrossDataByServerAreaHashCache(dto.getCode());
				break;
			/** 隧道类型 */
			case ElectromechanicalConstant.CROSS_FLAG_TUNNEL:
				result = getCrossDataByTunnelHashCache(dto.getCode());
				break;
			/** 收费站类型 */
			default:
				result = getCrossDataByTollHashCache(dto.getCode(), dto.getStatus());
		}
		return JsonResult.ok(result);
	}

	/**
	 * 添加门架状态
	 *
	 * @param result
	 * @return
	 */
	private void addCrossStatus(List<CrossDataResultDto> result) {
		List<String> crossCodes = result.stream().map(e -> {
			return e.getCode();
		}).collect(Collectors.toList());
		// 获取卡口在线信息
		List<CrossInfoDto.StateInfo> stateInfoList = crossEquipmentIpService.state(crossCodes);
		// 将list转为map，方便取值
		Map<String, Boolean> collectMap = stateInfoList.stream()
				.collect(Collectors.toMap(CrossInfoDto.StateInfo::getCrossCode, CrossInfoDto.StateInfo::getStatus));
		try {
			result = result.stream().map(e -> {
				Boolean aBoolean = collectMap.get(e.getCode());
				if(aBoolean == null){
					e.setNormal( "0");
				}else{
					e.setNormal(aBoolean ? "1" : "0");
				}
				return e;
			}).collect(Collectors.toList());
		}catch (Exception e){
			System.out.println(result);
		}
	}

	/**
	 * 解析车牌号数据转换成卡口详情数据结果集
	 *
	 * @param queryDto 车牌号
	 * @return 卡口详情数据结果集
	 */
	@Deprecated
	@GetMapping("getCarData")
	@ApiOperation("列表_车牌号对应的行驶车辆位置信息集（已废弃）")
	public JsonResult<List<CrossCarDataResultDto>> getCrossDataByCARHashCache(
			@Validated CrossCarBaseQueryDto queryDto) {
		String code = queryDto.getCode();
		if (StringUtils.isBlank(code)) {
			return JsonResult.ok(Collections.EMPTY_LIST);
		}
		CarPlateColorEnum[] values = CarPlateColorEnum.values();
		List<CrossCarDataResultDto> result = new ArrayList<>(values.length);
		for (CarPlateColorEnum cpce : values) {
			JSONObject json = cache.getJsonByHashCache(ElectromechanicalConstant.TRAILS_CACHE,
					code + "_" + cpce.getCode());
			if (json == null || json.isEmpty()) {
				continue;
			}
			JSONArray trailsArr = json.getJSONArray(ElectromechanicalConstant.TRAILS_HASH_TRAILSLINE_KEY);
			if (trailsArr == null || trailsArr.size() < 2) {
				continue;
			}
			CrossCarDataResultDto dto = getTrailsCrossData(cpce.getName(), code, cpce.getCode());
			result.add(dto);
		}
		return JsonResult.ok(result);
	}

	@Deprecated
	@GetMapping("getLineInfo")
	@ApiOperation("详情_车量行驶轨迹（已废弃）")
	public JsonResult<CrossCarDataResultDto> getLineInfo(@Validated CrossCarQueryDto dto) {
		String code = dto.getCode();
		String colorCode = dto.getColorCode();
		JSONObject json = cache.getJsonByHashCache(ElectromechanicalConstant.TRAILS_CACHE, code + "_" + colorCode);
		if (json == null || json.isEmpty()) {
			throw new BusinessException(code + "已驶离江西高速管辖路段");
		}
		JSONArray trailsArr = json.getJSONArray(ElectromechanicalConstant.TRAILS_HASH_TRAILSLINE_KEY);
		CrossCarDataResultDto result = getTrailsCrossData(CarPlateColorEnum.getNameByColorCode(colorCode), code,
				colorCode);
		result.setInTollName(json.getString("enTollName"));
		String initDateTime = json.getString("enTime");
		result.setInTollTime(DateTimeUtil.getTimeStrByLocalDateTime(
				DateTimeUtil.getLocalDateTimeByStr(initDateTime, ElectromechanicalConstant.FULL_DATE_TIME_FORMAT),
				ElectromechanicalConstant.FORMAT_DATE_TIME_FORMAT));
		CarNameEnum cne = CarNameEnum.getByKey(json.getString("vtype"));
		if (cne != null) {
			result.setVtype(cne.getName());
		}
		result.setLocationName(json.getString("lastCrossingName"));
		result.setMaxDriveTime(json.getBigDecimal("maxDriveTime"));
		result.setTotalMileage(json.getBigDecimal("totalMileage"));
		List<CrossDataStatusResultDto> locationList = initLocationList(trailsArr, initDateTime);
		result.setLocationList(locationList);
		if (result.getTotalMileage() == null) {
			result.setTotalMileage(sumTotalMileage(locationList));
		}
		// 缓存中实例线路
		initLineListInfoByCache(result);
		result.setCode(code.subSequence(0, code.length() -3) + "***");
		return JsonResult.ok(result);
	}

	/**
	 * 计算车辆轨迹总行程
	 *
	 * @param locationList 行驶过的卡口位置及状态集
	 * @return
	 */
	private BigDecimal sumTotalMileage(List<CrossDataStatusResultDto> locationList) {
		BigDecimal totalMileage = new BigDecimal(0);
		if (locationList == null || locationList.isEmpty()) {
			return totalMileage;
		}
		for (CrossDataStatusResultDto dto : locationList) {
			totalMileage = totalMileage.add(dto.getDistance());
		}
		return totalMileage;
	}

	/**
	 * 初始化行驶过的卡口位置及状态集
	 *
	 * @param trailsArr    车辆轨迹json数组
	 * @param initDateTime 最初进入时间
	 * @return
	 */
	private List<CrossDataStatusResultDto> initLocationList(JSONArray trailsArr, String initDateTime) {
		int size = trailsArr.size();
		List<CrossDataStatusResultDto> locationList = new ArrayList<>(size);
		for (int i = 1; i < size; i++) {
			/** 获取门架编码信息 */
			JSONObject jsonObject = trailsArr.getJSONObject(i);
			String gantryCode = jsonObject.getString(ElectromechanicalConstant.TRAILS_HASH_GANTRY_CODE_KEY);
			CrossDataStatusResultDto cdsrd = fullCrossCarDataResult(gantryCode);
			if (cdsrd == null) {
				continue;
			}
			cdsrd.setType(jsonObject.getString(ElectromechanicalConstant.TRAILS_HASH_CROSSING_TYPE_KEY));
			cdsrd.setLocationType(i == 0 ? ElectromechanicalConstant.LOCATION_TYPE_BEGIN
					: ElectromechanicalConstant.LOCATION_TYPE_LOAD);
			cdsrd.setIsSpeeding(jsonObject.getString("isSpeeding"));
			cdsrd.setType(jsonObject.getString("crossingType"));
			cdsrd.setRtWeather(jsonObject.getString("rtWeatherLite"));
			String time = jsonObject.getString("captureTime");
			try {
				JSONObject timeJsonData = DateTimeUtil.getTimeJsonData(initDateTime, time,
						ElectromechanicalConstant.FULL_DATE_TIME_FORMAT,
						ElectromechanicalConstant.FORMAT_DATE_TIME_FORMAT);
				cdsrd.setCaptureTime(timeJsonData.getString("format"));
				cdsrd.setDayEnum(timeJsonData.getString("dayEnum"));
			} catch (Exception e) {
				e.printStackTrace();
			}
			BigDecimal suggestSpeed = jsonObject.getBigDecimal("suggestSpeed");
			BigDecimal intervalMileage = jsonObject.getBigDecimal("intervalMileage");
			BigDecimal avgSpeed = jsonObject.getBigDecimal("avgSpeed");

			if (intervalMileage != null) {
				cdsrd.setDistance(intervalMileage);
			} else {
				cdsrd.setDistance(new BigDecimal(60));
			}
			if (avgSpeed != null) {
				cdsrd.setAveSpeed(avgSpeed.setScale(1, RoundingMode.HALF_UP));
			} else {
				cdsrd.setAveSpeed(new BigDecimal(115));
			}
			if (suggestSpeed != null) {
				cdsrd.setSuggestSpeed(suggestSpeed.setScale(1, RoundingMode.HALF_UP));
			} else {
				cdsrd.setSuggestSpeed(new BigDecimal(115));
			}
			locationList.add(cdsrd);
		}
		return locationList;
	}

	/**
	 * 实例路线信息(用于地图划线) 缓存中获取路线
	 *
	 * @param dto 行驶车辆位置信息集，将路线信息放入对应信息中
	 */
	private void initLineListInfoByCache(CrossCarDataResultDto dto) {
		List<CrossDataStatusResultDto> locationList = dto.getLocationList();
		if (locationList == null || locationList.size() < 2) {
			dto.setLineList(Collections.emptyList());
			return;
		}
		List<LineInfoDto> lines = formatLineInfoDto(locationList);
		dto.setLineList(lines);
	}

	private List<LineInfoDto> formatLineInfoDto(List<CrossDataStatusResultDto> locationList) {
		List<LineInfoDto> result = new LinkedList<>();
		String startCode = null, endCode = null;
		for (int i = 1; i < locationList.size(); i++) {
			CrossDataStatusResultDto startCross = locationList.get(i - 1);
			if (startCode == null && !ElectromechanicalConstant.CROSS_FLAG_SERVER_AREA.equals(startCross.getType())) {
				startCode = startCross.getCode();
			}
			CrossDataStatusResultDto dto = locationList.get(i);
			if (ElectromechanicalConstant.CROSS_FLAG_SERVER_AREA.equals(dto.getType())) {
				continue;
			}
			endCode = dto.getCode();
			if (startCode != null) {
				String isSpeeding = dto.getIsSpeeding();
				BigDecimal aveSpeed = dto.getAveSpeed();
				BigDecimal distance = dto.getDistance();
				formatLineInfoDto(startCode, endCode, isSpeeding, result, aveSpeed, distance);
			}
			startCode = endCode;
		}
		if (result.size() > 0 && result.get(result.size() - 1) == null) {
			result.remove(result.size() - 1);
		}
		return result;
	}

	private void formatLineInfoDto(String startCode, String endCode, String speeding, List<LineInfoDto> result,
								   BigDecimal aveSpeed, BigDecimal distance) {

		String hashKey = startCode + "_" + endCode;
		JSONObject json = cache.getJsonByHashCache(ElectromechanicalConstant.GANTRY_RELATION_PATH_CACHE, hashKey);
		if (json == null) {
			JSONObject relationJson = cache.getJsonByHashCache(ElectromechanicalConstant.GANTRY_RELATION_CACHE,
					hashKey);
			String path;
			if (relationJson == null || (path = relationJson.getString("path")) == null) {
				return;
			}
			String[] split = path.split("\\|");
			for (int i = 1; i < split.length; i++) {
				formatLineInfoDto(split[i - 1], split[i], speeding, result, aveSpeed, distance);
			}
		} else {
			JSONArray arr = json.getJSONArray("paths");
			BigDecimal bigDecimal = json.getBigDecimal("mileage");
			int size = arr.size();
			LineInfoDto lineInfoDto = new LineInfoDto();
			result.add(lineInfoDto);
			lineInfoDto.setIsSpeeding(speeding);
			lineInfoDto.setAveSpeed(aveSpeed);
			lineInfoDto.setDistance(bigDecimal == null ? distance : bigDecimal);
			List<LngLatDto> list = new ArrayList<>(size / 2);
			lineInfoDto.setPoints(list);
			for (int i = 0; i < size / 2; i++) {
				LngLatDto dto = new LngLatDto();
				dto.setLatitude(arr.getString(i * 2));
				dto.setLongitude(arr.getString((i * 2) + 1));
				list.add(dto);
			}
		}
	}

	/**
	 * 车辆卡口位置状态及超速信息
	 *
	 * @param gantryCode 门架编码
	 * @return 车辆卡口位置状态及超速信息
	 */
	private CrossDataStatusResultDto fullCrossCarDataResult(String gantryCode) {
		JSONObject json = cache.getJsonByHashCache(ElectromechanicalConstant.GANTRY_HASH_CACHE_KEY, gantryCode);
		if (json == null || json.isEmpty()) {
			return null;
		}
		CrossDataStatusResultDto dto = new CrossDataStatusResultDto();
		dto.setCode(gantryCode);
		dto.setLatitude(json.getString(ElectromechanicalConstant.GANTRY_LAT_KEY));
		dto.setLongitude(json.getString(ElectromechanicalConstant.GANTRY_LON_KEY));
		dto.setName(json.getString(ElectromechanicalConstant.GANTRY_CACHE_NAME_KEY));
		dto.setPileNo(json.getString("pileNo"));
		dto.setRoadCode(json.getString("roadCode"));
		return dto;
	}

	/**
	 * 获取行驶车辆位置信息
	 *
	 * @param colorName    车颜色
	 * @param code         车牌号
	 * @param carColorCode 车牌颜色代号
	 * @return 行驶车辆位置信息
	 */
	private CrossCarDataResultDto getTrailsCrossData(String colorName, String code, String carColorCode) {
		CrossCarDataResultDto dto = new CrossCarDataResultDto();
		dto.setCarColor(colorName);
		dto.setCode(code);
		dto.setCarColorCode(carColorCode);
		return dto;
	}

	/**
	 * 解析服务区数据转换成卡口详情数据结果集
	 *
	 * @param code 服务区业务唯一编码
	 * @return 卡口详情数据结果集
	 */
	private List<CrossDataResultDto> getCrossDataByServerAreaHashCache(String code) {
		/** 获取服务区信息 */
		JSONObject serviceAreaJson = cache.getJsonByHash(ElectromechanicalConstant.SERVER_AREA_HASH_CACHE_KEY);
		if (serviceAreaJson == null || serviceAreaJson.isEmpty()) {
			return Collections.EMPTY_LIST;
		}
		List<CrossDataResultDto> result;
		boolean codeNotBlank = StringUtils.isNotBlank(code);
		result = codeNotBlank ? new ArrayList<>(1) : new ArrayList<>(serviceAreaJson.size());
		for (Entry<String, Object> entry : serviceAreaJson.entrySet()) {
			String key = entry.getKey();
			if (codeNotBlank && !key.equals(code)) {
				continue;
			}
			JSONObject json = serviceAreaJson.getJSONObject(key);
			if (!serverIsUp(json.getString("direction"))) {
				continue;
			}
			CrossDataResultDto cdrd = formatCrossData(
					json.getString(ElectromechanicalConstant.SERVER_AREA_CACHE_NAME_KEY),
					json.getString(ElectromechanicalConstant.LON_KEY),
					json.getString(ElectromechanicalConstant.LAT_KEY), key, ElectromechanicalConstant.CLOSE_CROSS_OPEN,
					ElectromechanicalConstant.CROSS_FLAG_SERVER_AREA);
			if (cdrd == null) {
				continue;
			}
			result.add(cdrd);
			if (codeNotBlank) {
				break;
			}
		}
		if (!result.isEmpty()) {
			initServerState(result, serviceAreaJson);
		}
		return result;
	}

	/**
	 * 初始化两客一危状态
	 *
	 * @param dtos
	 * @param serviceAreaJson
	 */
	private void initServerState(List<CrossDataResultDto> dtos, JSONObject serviceAreaJson) {
		// 获取两客一危缓存
		JSONObject json = cache.getJsonByHash(ElectromechanicalConstant.CACHE_SERVICE_SPECIAL_FLOW);
		for (CrossDataResultDto dto : dtos) {
			int num = 0;
			String name = dto.getName();
			List<String> codes = ToList.collect(serviceAreaJson.keySet().stream()
					.filter(key -> name.equals(serviceAreaJson.getJSONObject(key).getString("serviceName")))
					.map(key -> key));
			for (String code : codes) {
				Integer integer = json.getInteger(code);
				if (integer != null) {
					num += integer;
				}
			}

			LyServerStateEnum lyServerStateEnum = LyServerStateEnum.getLyServerStateEnum(num);
			if (lyServerStateEnum != null)
				dto.setState(lyServerStateEnum.getState());
		}

	}

	private boolean serverIsUp(String direction) {
		return "1".equals(direction);
	}

	/**
	 * 解析隧道数据转换成卡口详情数据结果集
	 *
	 * @param code
	 * @return
	 */
	private List<CrossDataResultDto> getCrossDataByTunnelHashCache(String code) {
		/** 获取服务区信息 */
		JSONObject tunnelJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_TUNNEL);
		JSONObject tunnelFirepoolJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_FIREPOOL_INFO);
		if (tunnelJson == null || tunnelJson.isEmpty()) {
			return Collections.emptyList();
		}
		boolean codeNotBlank = StringUtils.isNotBlank(code);
		List<CrossDataResultDto> result = ToList.collect(tunnelJson.keySet().stream().filter(key -> {
			JSONObject jsonObject = tunnelJson.getJSONObject(key);
			String belongOrgName = jsonObject.getString("belongOrgName");
			String lon = jsonObject.getString("lon");
			String lat = jsonObject.getString("lat");
			String tunnelName = jsonObject.getString("tunnelName");
			boolean fildNotBlank = StringUtils.isNotBlank(belongOrgName) && StringUtils.isNotBlank(lon)
					&& StringUtils.isNotBlank(lat) && StringUtils.isNotBlank(tunnelName);
			if (codeNotBlank) {
				return codeNotBlank && fildNotBlank;
			}
			return fildNotBlank;
		}).map(key -> {
			JSONObject jsonObject = tunnelJson.getJSONObject(key);
			String belongOrgName = jsonObject.getString("belongOrgName");
			String longitude = jsonObject.getString("lon");
			String latitude = jsonObject.getString("lat");
			String name = jsonObject.getString("tunnelName");
			CrossDataResultDto formatCrossData = formatCrossData(name, longitude, latitude, key, null,
					ElectromechanicalConstant.CROSS_FLAG_TUNNEL);
			formatCrossData.setOrgName(belongOrgName);
			// TODO: 暂定所有隧道都正常, 等待判断预警逻辑
			formatCrossData.setTunnelNormal(getTunnelNormal(key, tunnelFirepoolJson));
			return formatCrossData;
		}));
		return result;
	}

	/**
	 * 根据隧道编码获取隧道预警状态
	 *
	 * @param code               隧道编码
	 * @param tunnelFirepoolJson 隧道水池缓存
	 * @return
	 */
	private String getTunnelNormal(String code, JSONObject tunnelFirepoolJson) {
		JSONObject tunnelJson = tunnelFirepoolJson.getJSONObject(code);
		return extracted(tunnelJson);
	}

	/**
	 * 翻译隧道预警
	 * @param tunnelJson
	 * @return
	 */
	private String extracted(JSONObject tunnelJson) {
		if (tunnelJson == null)
			return "1";
		Boolean isAlarm = tunnelJson.getBoolean("isAlarm");
		if (isAlarm == null || isAlarm)
			return "0";
		return "1";
	}

	/**
	 * 封装卡口对象信息
	 *
	 * @param name        卡口名称
	 * @param longitude   精度
	 * @param latitude    纬度
	 * @param code        卡口code
	 * @param CloseStatus 收费站关闭状态
	 * @param type        卡口类型
	 * @return 卡口对象信息
	 */
	private CrossDataResultDto formatCrossData(String name, String longitude, String latitude, String code,
											   String CloseStatus, String type) {
		if (StringUtils.isBlank(name) || StringUtils.isBlank(longitude) || StringUtils.isBlank(latitude)) {
			return null;
		}
		CrossDataResultDto cdrd = new CrossDataResultDto();
		cdrd.setType(type);
		cdrd.setCode(code);
		cdrd.setName(name.toString());
		cdrd.setLatitude(latitude);
		cdrd.setLongitude(longitude);
		cdrd.setCloseCross(CloseStatus);
		return cdrd;
	}

	/**
	 * 解析收费站数据转换成卡口详情数据结果集
	 *
	 * @param code   收费站编码
	 * @param status 收费站状态
	 * @return 卡口详情数据结果集
	 */
	private List<CrossDataResultDto> getCrossDataByTollHashCache(String code, String status) {
		/** 收费站数据信息 */
		JSONObject tollJson = cache.getJsonByHash(ElectromechanicalConstant.TOLL_HASH_CACHE_KEY);

		JSONObject tollInfoJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_TOLLAGE_INFO);

		if (tollJson == null || tollJson.isEmpty() || tollInfoJson == null || tollInfoJson.isEmpty()) {
			return Collections.EMPTY_LIST;
		}

		/** 关闭收费站数据信息 */
		JSONObject closeTollJson = cache.getJsonByHash(ElectromechanicalConstant.TOLL_CLOSE_STATIC_HASH_CACHE_KEY);
		List<CrossDataResultDto> result;
		switch (status) {
			// 车道封闭
			case ElectromechanicalConstant.TOLL_STATUS_LANE_CLOSE:
				result = getTollStatusLaneCloseResult(tollJson, tollInfoJson, closeTollJson, code);
				break;
			// 收费站预警
			case ElectromechanicalConstant.TOLL_STATUS_RAMP:
				result = getTollStatusRampResult(tollJson, tollInfoJson, closeTollJson, code);
				break;
			// 收费站动环预警
			case ElectromechanicalConstant.TOLL_DH_ALARM:
				result = getTollDhAlarmResult(tollJson, tollInfoJson, closeTollJson, code);
				break;
			// 收费站封闭
			default:
				result = getTollStatusCloseResult(tollJson, tollInfoJson, closeTollJson, code);
		}
		return result;
	}

	/**
	 * 获取收费站封闭信息
	 *
	 * @param tollJson      收费站数据
	 * @param tollInfoJson  收费站信息数据
	 * @param closeTollJson 车道关闭收费站信息
	 * @param code          收费站编码
	 * @return
	 */
	private List<CrossDataResultDto> getTollStatusCloseResult(JSONObject tollJson, JSONObject tollInfoJson,
															  JSONObject closeTollJson, String code) {
		boolean codeNotBlank = StringUtils.isNotBlank(code);
		List<CrossDataResultDto> result = codeNotBlank ? new ArrayList<>(1) : new ArrayList<>(tollJson.size());
		JSONObject cacheRealTimeEvent = RedisCacheConvertUtils.getCacheJsonObject(ElectromechanicalConstant.CACHE_REAL_TIME_EVENT_ZT);
		Map<String, JSONObject> closeToll = new HashMap<>();
		if(null != cacheRealTimeEvent)
		{
			JSONArray sealing = cacheRealTimeEvent.getJSONArray("closeToll");
			if(!sealing.isEmpty())
			{
				for (int i = 0; i < sealing.size(); i++) {
					JSONObject json = sealing.getJSONObject(i);
					String name = json.getString("locationSelection1Name");
					if(!name.contains("收费站") && name.contains("站")) {
						name = name.replaceAll("站", "") + "收费站";
					}
					closeToll.put(name, json);
				}
			}
		}
		for (Entry<String, Object> entry : tollJson.entrySet()) {
			String key = entry.getKey();
			if (codeNotBlank && !key.equals(code)) {
				continue;
			}
			JSONObject json = tollJson.getJSONObject(key);
			String stateCode = json.getString(ElectromechanicalConstant.TOLL_CACHE_KEY_NAME);
			if (StringUtils.isBlank(stateCode)) {
				continue;
			}
			JSONObject jsonObject = tollInfoJson.getJSONObject(stateCode);
			if (jsonObject == null || jsonObject.isEmpty()) {
				continue;
			}

			JSONArray laneArr = cache.getJsonArrByHashCache(ElectromechanicalConstant.CACHE_TOLLAGE_LANE_STATUS, stateCode);
			boolean hasLane = laneArr != null && !laneArr.isEmpty();

			CrossDataResultDto cdrd = formatCrossData(json.getString(ElectromechanicalConstant.TOLL_CACHE_NAME_KEY),
					json.getString(ElectromechanicalConstant.LON_KEY),
					json.getString(ElectromechanicalConstant.LAT_KEY), key,
//					closeTollJson.get(stateCode) != null ? TollCloseEnum.TOLL_CLOSE.getCode()
//							: isColse(jsonObject.getInteger("IN_LANE_OPEN_NUMBER")) && hasLane
//							? TollCloseEnum.TOLL_IN_CLOSE.getCode()
//							: isColse(jsonObject.getInteger("OUT_LANE_OPEN_NUMBER")) && hasLane
//							? TollCloseEnum.TOLL_OUT_CLOSE.getCode()
//							: TollCloseEnum.TOLL_OPEN.getCode(),
					closeToll.get(json.getString(ElectromechanicalConstant.TOLL_CACHE_NAME_KEY)) != null ?
							TollCloseEnum.TOLL_CLOSE.getCode() : TollCloseEnum.TOLL_OPEN.getCode(),
					ElectromechanicalConstant.CROSS_FLAG_TOLL);

			if (cdrd == null) {
				continue;
			}
			initCrossDataOrgAndRamp(cdrd, stateCode, tollInfoJson);
			result.add(cdrd);
			if (codeNotBlank) {
				break;
			}
		}
		return result;
	}

	private boolean isColse(Integer openNum) {
		return openNum == null || 0 == openNum;
	}

	/**
	 * 获取收费站动环预警信息
	 *
	 * @param tollJson      收费站数据
	 * @param tollInfoJson  收费站信息数据
	 * @param closeTollJson 车道关闭收费站信息
	 * @param code          收费站编码
	 * @return
	 */
	private List<CrossDataResultDto> getTollDhAlarmResult(JSONObject tollJson, JSONObject tollInfoJson,
														  JSONObject closeTollJson, String code) {
		boolean codeNotBlank = StringUtils.isNotBlank(code);
//		JSONObject dhJson = cache.getJsonByHash(ElectromechanicalConstant.TOLL_DYNAMIC_HASH_CACHE_KEY);
		JSONObject dynamicJson = cache.getJsonByHash(ElectromechanicalConstant.TOLL_DYNAMIC_HASH_CACHE_KEY);
		return ToList.collect(tollJson.keySet().stream().filter(key -> {
			if (codeNotBlank)
				return code.equals(key);
			JSONObject json = tollJson.getJSONObject(key);
			String stateCode = json.getString(ElectromechanicalConstant.TOLL_CACHE_KEY_NAME);
			if (StringUtils.isBlank(stateCode))
				return false;
			JSONObject jsonObject = tollInfoJson.getJSONObject(stateCode);
			if (jsonObject == null || jsonObject.isEmpty())
				return false;
			return true;
		}).map(key -> {
			JSONObject json = tollJson.getJSONObject(key);
			String stateCode = json.getString(ElectromechanicalConstant.TOLL_CACHE_KEY_NAME);
			CrossDataResultDto cdrd = formatCrossData(json.getString(ElectromechanicalConstant.TOLL_CACHE_NAME_KEY),
					json.getString(ElectromechanicalConstant.LON_KEY),
					json.getString(ElectromechanicalConstant.LAT_KEY), key,
					closeTollJson.get(stateCode) != null ? ElectromechanicalConstant.CLOSE_CROSS_CLOSE
							: ElectromechanicalConstant.CLOSE_CROSS_OPEN,
					ElectromechanicalConstant.CROSS_FLAG_TOLL);
			if (cdrd != null) {
				cdrd.setGcode(stateCode);
				initCrossDataOrgAndRamp(cdrd, stateCode, tollInfoJson);
			}
			return cdrd;
		}).filter(dto -> Objects.nonNull(dto)).map(dto -> {
//			JSONArray jsonArr = dhJson.getJSONArray(dto.getGcode());
//			String dhAlarmLevel = "1";
//			try {
//				List<String> levelStrs = ToList.collect(IntStream.range(0, jsonArr.size()).mapToObj(index -> {
//					JSONObject json = jsonArr.getJSONObject(index);
//					JSONObject jsonObject = json.getJSONObject("alarm");
//					if (jsonObject != null) {
//						return jsonObject.getString("alarmLevel");
//					}
//					return null;
//				}).filter(str -> Objects.nonNull(str)));
//				dhAlarmLevel = TollDhEnum.getMaxLevel(levelStrs).getLevel();
//			} catch (Exception e) {
//			}
			//dto.setDhAlarmLevel(dhAlarmLevel);
			//根据新需求，[1:正常, 2:温度告警, 3:湿度告警, 4:水浸告警, 5:烟雾告警, 6:门禁告警, 7:动力告警]
			//dto.setDhAlarmLevel("1".equals(dhAlarmLevel)?dhAlarmLevel:"2");
			dto.setDhAlarmLevel(initAlarmStr(dynamicJson, dto.getGcode()));
			return dto;
		}));
	}

	/**
	 * 获取收费站预警信息
	 *
	 * @param tollJson      收费站数据
	 * @param tollInfoJson  收费站信息数据
	 * @param closeTollJson 车道关闭收费站信息
	 * @param code          收费站编码
	 * @return
	 */
	private List<CrossDataResultDto> getTollStatusRampResult(JSONObject tollJson, JSONObject tollInfoJson,
															 JSONObject closeTollJson, String code) {
		boolean codeNotBlank = StringUtils.isNotBlank(code);
		List<CrossDataResultDto> result = codeNotBlank ? new ArrayList<>(1) : new ArrayList<>(tollJson.size());
//		JSONObject rampJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_TOLL_YD_BD);
		JSONObject rampJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_TOLL_CONGESTION);
		for (Entry<String, Object> entry : tollJson.entrySet()) {
			String key = entry.getKey();
			if (codeNotBlank && !key.equals(code)) {
				continue;
			}
			JSONObject json = tollJson.getJSONObject(key);
			String stateCode = json.getString(ElectromechanicalConstant.TOLL_CACHE_KEY_NAME);
			String tollName = json.getString("tollName");
			if (StringUtils.isBlank(stateCode)) {
				continue;
			}
			JSONObject jsonObject = tollInfoJson.getJSONObject(stateCode);
			if (jsonObject == null || jsonObject.isEmpty()) {
				continue;
			}
			CrossDataResultDto cdrd = formatCrossData(json.getString(ElectromechanicalConstant.TOLL_CACHE_NAME_KEY),
					json.getString(ElectromechanicalConstant.LON_KEY),
					json.getString(ElectromechanicalConstant.LAT_KEY), key,
					closeTollJson.get(stateCode) != null ? ElectromechanicalConstant.CLOSE_CROSS_CLOSE
							: ElectromechanicalConstant.CLOSE_CROSS_OPEN,
					ElectromechanicalConstant.CROSS_FLAG_TOLL);
			if (cdrd == null) {
				continue;
			}
			initCrossDataOrgAndRamp(cdrd, stateCode, tollInfoJson);
			String rampCross = "0";
			if (rampJson != null) {
				for (String rampJsonKey:rampJson.keySet()) {
					JSONObject rampOne = rampJson.getJSONObject(rampJsonKey);
//					String stationName = rampOne.getString("stationName");
					String stationName = rampOne.getString("tollName");
					if (tollName.equals(stationName)){
						Double congestLength = rampOne.getDouble("congestLength") * 1000;
						if (congestLength != null) {
							BlockLevel bl = BlockLevel.getByLength(congestLength.intValue());
							rampCross = bl.getValue();
						}
					}
				}
			}
			cdrd.setRampCross(rampCross);
			result.add(cdrd);
			if (codeNotBlank) {
				break;
			}
		}
		return result;
	}

	/**
	 * 获取车道封闭收费站信息
	 *
	 * @param tollJson      收费站数据
	 * @param tollInfoJson  收费站信息数据
	 * @param closeTollJson 车道关闭收费站信息
	 * @param code          收费站编码
	 * @return
	 */
	private List<CrossDataResultDto> getTollStatusLaneCloseResult(JSONObject tollJson, JSONObject tollInfoJson,
																  JSONObject closeTollJson, String code) {
		boolean codeNotBlank = StringUtils.isNotBlank(code);
		List<CrossDataResultDto> result = codeNotBlank ? new ArrayList<>(1) : new ArrayList<>(tollJson.size());
		/*JSONObject laneJson = cache.getJsonByHash(ElectromechanicalConstant.LANE_CLOSE_STATIC_HASH_CACHE_KEY);*/
		for (Entry<String, Object> entry : tollJson.entrySet()) {
			String key = entry.getKey();
			if (codeNotBlank && !key.equals(code)) {
				continue;
			}
			JSONObject json = tollJson.getJSONObject(key);
			JSONObject jsonObject = tollInfoJson
					.getJSONObject(json.getString(ElectromechanicalConstant.TOLL_CACHE_KEY_NAME));
			if (jsonObject == null || jsonObject.isEmpty()) {
				continue;
			}
			String stateCode = json.getString(ElectromechanicalConstant.TOLL_CACHE_KEY_NAME);
			if (StringUtils.isBlank(stateCode)) {
				continue;
			}
			CrossDataResultDto cdrd = formatCrossData(json.getString(ElectromechanicalConstant.TOLL_CACHE_NAME_KEY),
					json.getString(ElectromechanicalConstant.LON_KEY),
					json.getString(ElectromechanicalConstant.LAT_KEY), key,
					closeTollJson == null || closeTollJson.get(key) == null ? ElectromechanicalConstant.CLOSE_CROSS_OPEN
							: ElectromechanicalConstant.CLOSE_CROSS_CLOSE,
					ElectromechanicalConstant.CROSS_FLAG_TOLL);
			if (cdrd == null) {
				continue;
			}

			initCrossDataOrgAndRamp(cdrd, stateCode, tollInfoJson);
			cdrd.setCloseLaneCross(stateCodeIsNotInLaneCloseCache(stateCode, tollInfoJson));
			result.add(cdrd);
			if (codeNotBlank) {
				break;
			}
		}
		return result;
	}

	private void initCrossDataOrgAndRamp(CrossDataResultDto cdrd, String stateCode, JSONObject tollInfoJson) {
		//JSONObject ramp = cache.getJsonByHash(ElectromechanicalConstant.CACHE_TOLL_YD_BD);
		//JSONObject tollJson = cache.getJsonByHash(ElectromechanicalConstant.TOLL_HASH_CACHE_KEY);
		//BigDecimal ydLong = null;
		/*for (String key:tollJson.keySet()) {
			JSONObject jsonObject = tollJson.getJSONObject(key);
			String string = jsonObject.getString(ElectromechanicalConstant.TOLL_CACHE_KEY_NAME);
			if (string.equals(stateCode)){
				for (String rampKey:ramp.keySet()) {
					JSONObject jsonObject1 = ramp.getJSONObject(rampKey);
					String stationName = jsonObject1.getString("stationName");
					String tollName = jsonObject.getString("tollName");
					if (stationName.equals(tollName)){
						ydLong = jsonObject1.getBigDecimal("congestLength").multiply(new BigDecimal("1000"));
					}
				}
			}
		}*/
		/** 根据主键信息获取收费站信息 */
		JSONObject stateTollJson = tollInfoJson.getJSONObject(stateCode);
		cdrd.setOrgName(stateTollJson.getString("section_name".toUpperCase()));
		cdrd.setRampStatus(BlockLevel.V_0.getValue());
		/*if(ydLong == null) {
			cdrd.setRampStatus(BlockLevel.V_0.getValue());
		}else {
			cdrd.setRampStatus(BlockLevel.getByLength(ydLong.intValue()).getValue());
		}*/
	}

	private String stateCodeIsNotInLaneCloseCache(String stateCode, JSONObject tollInfoJson) {
		JSONObject json = tollInfoJson.getJSONObject(stateCode);
		//入口开放车道数量
		BigDecimal inLaneOpenNumber = json.getBigDecimal("IN_LANE_OPEN_NUMBER");
		//入口关闭车道数量
		BigDecimal inLaneCloseNumber = json.getBigDecimal("IN_LANE_CLOSE_NUMBER");
		//出口开放车道数量
		BigDecimal outLaneOpenNumber = json.getBigDecimal("OUT_LANE_OPEN_NUMBER");
		//出口关闭车道数量
		BigDecimal outLaneCloseNumber = json.getBigDecimal("OUT_LANE_CLOSE_NUMBER");

		BigDecimal closeNumber = inLaneCloseNumber.add(outLaneCloseNumber);
		BigDecimal openNumber = inLaneOpenNumber.add(outLaneOpenNumber);
		BigDecimal countNumber = closeNumber.add(openNumber);
		if (countNumber.compareTo(new BigDecimal("0")) == 0){
			System.out.println(json.getString("TOLLGATE_NAME"));
			return "0";
		}
		BigDecimal divide = closeNumber.divide(countNumber, 2, BigDecimal.ROUND_HALF_UP);
		if (divide.compareTo(new BigDecimal("0")) == 0){
			return "0";
		}else if (divide.compareTo(new BigDecimal("0.30")) == -1 || divide.compareTo(new BigDecimal("0.30")) == 0){
			return "1";
		}else if (divide.compareTo(new BigDecimal("0.60")) == -1 || divide.compareTo(new BigDecimal("0.60")) == 0){
			return "2";
		}else {
			return "3";
		}
	}

	/**
	 * 解析门架数据转换成卡口详情数据结果集
	 *
	 * @param code 门架编号
	 * @return 卡口详情数据结果集
	 */
	private List<CrossDataResultDto> getCrossDataByGantryHashCache(String code) {
		/** 获取门架信息 */
		JSONObject json = cache.getJsonByHash(ElectromechanicalConstant.GANTRY_HASH_CACHE_KEY);
		if (json == null || json.isEmpty()) {
			return Collections.EMPTY_LIST;
		}
		List<CrossDataResultDto> result;
		if (StringUtils.isBlank(code)) {
			result = new ArrayList<>(json.size());
			for (Entry<String, Object> entry : json.entrySet()) {
				String key = entry.getKey();
				JSONObject jo = json.getJSONObject(key);

				if (!"0".equals(jo.getString("isVirtual"))) {
					continue;
				}
				CrossDataResultDto cdrd = formatCrossData(jo.getString(ElectromechanicalConstant.GANTRY_CACHE_NAME_KEY),
						jo.getString(ElectromechanicalConstant.GANTRY_LON_KEY),
						jo.getString(ElectromechanicalConstant.GANTRY_LAT_KEY), key,
						ElectromechanicalConstant.CLOSE_CROSS_OPEN, ElectromechanicalConstant.CROSS_FLAG_GANTRY);
				if (cdrd == null) {
					continue;
				}
				cdrd.setCode(entry.getKey());
				result.add(cdrd);
			}
		} else {
			result = new ArrayList<>(1);
			JSONObject jo = json.getJSONObject(code);
			if (jo == null || jo.isEmpty()) {
				return result;
			}
			CrossDataResultDto cdrd = formatCrossData(jo.getString(ElectromechanicalConstant.GANTRY_CACHE_NAME_KEY),
					jo.getString(ElectromechanicalConstant.LON_KEY), jo.getString(ElectromechanicalConstant.LAT_KEY),
					code, ElectromechanicalConstant.CLOSE_CROSS_OPEN, ElectromechanicalConstant.CROSS_FLAG_GANTRY);
			if (cdrd == null) {
				return result;
			}
			cdrd.setCode(code);
			result.add(cdrd);
		}
		return result;
	}

	@GetMapping("crossInfo")
	@ApiOperation("详情_门架 / 服务区信息")
	public JsonResult<CrossInfoDto> getCrossInfo(@Validated CrossInfoQueryDto dto) {
		JSONObject json;
		String type = dto.getType();
		CrossInfoDto result = new CrossInfoDto();
		switch (type) {
			case ElectromechanicalConstant.CROSS_FLAG_SERVER_AREA:
				json = cache.getJsonByHashCache(ElectromechanicalConstant.SERVER_AREA_HASH_CACHE_KEY, dto.getCode());
				break;
			default:
				json = cache.getJsonByHashCache(ElectromechanicalConstant.GANTRY_HASH_CACHE_KEY, dto.getCode());
		}
		if (json == null || json.isEmpty()) {
			throw new BusinessException(
					(type.equals(ElectromechanicalConstant.CROSS_FLAG_SERVER_AREA) ? "服务区" : "门架") + "编码更换,请刷新当前页面");
		}
		result.setPileNo(json.getString("pileNo"));
		switch (type) {
			case ElectromechanicalConstant.CROSS_FLAG_SERVER_AREA:
				result.setOrgName(json.getString("orgName"));
				result.setSectionName(json.getString("sectionName"));
				result.setName(json.getString("serviceName"));
				break;

			default:
				result.setDirection(json.getString("direction"));
				result.setGantryType(json.getString("gantryType"));
				result.setName(json.getString("gantryName"));
				String sectionCode = json.getString("sectionCode");
				if (StringUtils.isNotBlank(sectionCode)) {
					JSONObject sectionJson = cache.getJsonByHashCache(ElectromechanicalConstant.SECTION_CACHE, sectionCode);
					result.setOrgName(sectionJson.getString("orgName"));
					result.setSectionName(sectionJson.getString("sectionName"));
				}
		}

		// 添加 门架监测设备ip信息 -- shz
		//result.setIpInfoList(crossEquipmentIpService.stateAndTakeInfo(dto.getCode()));
		// 添加 门架监测设备ip信息 -- shz

		return JsonResult.ok(result);
	}

	@Autowired
	CrossEquipmentIpService crossEquipmentIpService;

	@GetMapping("crossDetailInfo")
	@ApiOperation("服务区详细信息 / 隧道详细信息")
	public JsonResult<CrossDetailInfoDto> getCrossDetailInfo(@Validated CrossInfoQueryDto dto) {
		String type = dto.getType();
		String code = dto.getCode();
		CrossDetailInfoDto result;
		switch (type) {
			// 服务区详细信息
			case ElectromechanicalConstant.CROSS_FLAG_SERVER_AREA:
				result = getServerDetail(code);
				break;
			// 隧道详细信息
			case ElectromechanicalConstant.CROSS_FLAG_TUNNEL:
				result = getTunnelDetail(code);
				break;
			default:
				throw new BusinessException("暂不支持的类型");
		}
		return JsonResult.ok(result);
	}

	/**
	 * 获取服务区卡口信息
	 *
	 * @param code 服务区code
	 * @return
	 */
	private CrossDetailInfoDto getServerDetail(String code) {
		// 获取服务区信息
		JSONObject serverJson = cache.getJsonByHash(ElectromechanicalConstant.SERVER_AREA_HASH_CACHE_KEY);
		if (serverJson == null)
			throw new BusinessException("系统维护,请联系客服人员");
		JSONObject serverAreaJson = serverJson.getJSONObject(code);
		if (serverAreaJson == null)
			throw new BusinessException("该服务区不存在");
		CrossDetailInfoDto result = new CrossDetailInfoDto();
		result.setCode(code);
		result.setGcode(serverAreaJson.getString("idCard"));
		result.setType(ElectromechanicalConstant.CROSS_FLAG_SERVER_AREA);
		result.setOrgName(serverAreaJson.getString("orgName"));
		result.setName(serverAreaJson.getString("serviceName"));
		result.setServiceCode(serverAreaJson.getString("serviceCode"));
		result.setContact(serverAreaJson.getString(ElectromechanicalConstant.CONTACT));
		result.setGasContact(serverAreaJson.getString(ElectromechanicalConstant.GASCONTACT));
		result.setCompany(serverAreaJson.getString(ElectromechanicalConstant.COMPANY));
		result.setParentCompany(serverAreaJson.getString(ElectromechanicalConstant.PARENTCOMPANY));
		initServerInfo(result);
		initServerMonitor(result, serverJson);
		return result;
	}

	/**
	 * 实例化隧道基础信息
	 *
	 * @param tunnelInfo
	 * @param tunnelJson
	 * @param code
	 */
	private void initTunnelInfo(TunnelCrossDetailInfoDto tunnelInfo, JSONObject tunnelJson, String code) {
		BigDecimal bigDecimal = tunnelJson.getBigDecimal("len");
		tunnelInfo.setLen(bigDecimal == null ? "未知" : ("全长" + bigDecimal.intValue() + "米"));
		tunnelInfo.setLenType(getTunnelLenType(tunnelJson.getIntValue("lenType")));
		tunnelInfo.setPileNo("K" + tunnelJson.getString("pileNo").replace(".", "+"));
		tunnelInfo.setLevel(getTunnelLevel(tunnelJson.getString("level")));
		List<TunnelMonitorAreaInfoDto> monitorAreas = new LinkedList<>();
		tunnelInfo.setMonitorAreas(monitorAreas);
		// 实例摄像头信息
		String leftMonitorResource = tunnelJson.getString("leftMonitorResource");
		String rightMonitorResource = tunnelJson.getString("rightMonitorResource");
		initMonitorResource(monitorAreas, leftMonitorResource, monitorAreas.size());
		initMonitorResource(monitorAreas, rightMonitorResource, monitorAreas.size());
		// 实例消防水池
		FirePoolDto firePoolDto = new FirePoolDto();
		tunnelInfo.setFirePoolDto(firePoolDto);
		initFirePool(firePoolDto, code);
		// 实例co检测仪
		CoDetectorDto coDetectorDto = new CoDetectorDto();
		tunnelInfo.setCoDetectorDto(coDetectorDto);
		// 实例vi检测仪
		ViDetectorDto viDetectorDto = new ViDetectorDto();
		tunnelInfo.setViDetectorDto(viDetectorDto);
		// 实例火灾报警器信息
		FireDetectorDto fireDetectorDto = new FireDetectorDto();
		tunnelInfo.setFireDetectorDto(fireDetectorDto);
	}

	/**
	 * 实例消防水池
	 * @param firePoolDto 消防水池
	 * @param code 隧道code
	 */
	private void initFirePool(FirePoolDto firePoolDto, String code) {
		JSONObject firePoolJson = cache.getJsonByHashCache(ElectromechanicalConstant.CACHE_FIREPOOL_INFO, code);
		firePoolDto.setIsNormal(extracted(firePoolJson));
		if(firePoolJson != null) {
			firePoolDto.setMinLen(firePoolJson.getString("pumpLength"));
			firePoolDto.setNormalNum(firePoolJson.getString("pumpCount"));
		}
	}

	/**
	 * 解析隧道等级
	 *
	 * @param level
	 * @return
	 */
	private String getTunnelLevel(String level) {
		if (StringUtils.isBlank(level))
			return "无等级";
		switch (level) {
			case "1":
				return "评定等级一类";
			case "2":
				return "评定等级二类";
			case "3":
				return "评定等级三类";
			case "4":
				return "评定等级四类";
			case "5":
				return "评定等级五类";
			default:
				break;
		}
		return "无等级";
	}

	/**
	 * 初始化隧道摄像头资源
	 *
	 * @param monitorAreas
	 * @param monitorResource
	 * @param index
	 */
	private void initMonitorResource(List<TunnelMonitorAreaInfoDto> monitorAreas, String monitorResource, int index) {
		if (monitorResource != null && monitorResource.contains(";")) {
			String[] split = monitorResource.split(";");
			TunnelMonitorAreaInfoDto tunnelMonitorAreaInfoDto = new TunnelMonitorAreaInfoDto();
			tunnelMonitorAreaInfoDto.setName(split[1]);
			tunnelMonitorAreaInfoDto.setSort(index);
			String[] split2 = split[0].split(",");
			tunnelMonitorAreaInfoDto.setCameras(IntStream.range(0, split2.length).mapToObj(i -> {
				String str = split2[i];
				int indexOf = str.indexOf(":");
				CameraResultDto cameraResultDto = new CameraResultDto();
				if (indexOf > 0) {
					cameraResultDto.setDeviceId(str.substring(0, indexOf));
				}

				if (indexOf < str.length() - 1) {
					cameraResultDto.setName(str.substring(indexOf + 1));
				} else {
					cameraResultDto.setName("摄像头" + (i + 1));
				}
				return cameraResultDto;
			}).collect(Collectors.toList()));
			monitorAreas.add(tunnelMonitorAreaInfoDto);
		}
	}

	/**
	 * 解析隧道长度类型
	 *
	 * @param lenType
	 * @return
	 */
	private String getTunnelLenType(int lenType) {
		switch (lenType) {
			case 4:
				return "短隧道";
			case 3:
				return "中隧道";
			case 2:
				return "长隧道";
			case 1:
				return "特长隧道";
			default:
				return "未知";
		}
	}

	/**
	 * 获取隧道卡口信息
	 *
	 * @param code 隧道code
	 * @return
	 */
	private CrossDetailInfoDto getTunnelDetail(String code) {
		JSONObject tunnelJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_TUNNEL);
		if (tunnelJson == null)
			throw new BusinessException("系统维护,请联系客服人员");
		JSONObject tunnelAreaJson = tunnelJson.getJSONObject(code);
		if (tunnelAreaJson == null)
			throw new BusinessException("该隧道不存在");
		CrossDetailInfoDto result = new CrossDetailInfoDto();
		result.setCode(code);
		result.setGcode(tunnelAreaJson.getString("sfbm"));
		result.setType(ElectromechanicalConstant.CROSS_FLAG_TUNNEL);
		result.setOrgName(tunnelAreaJson.getString("belongOrgName"));
		result.setName(tunnelAreaJson.getString("tunnelName"));
		TunnelCrossDetailInfoDto tunnelInfo = new TunnelCrossDetailInfoDto();
		result.setTunnelDetailInfo(tunnelInfo);
		initTunnelInfo(tunnelInfo, tunnelAreaJson, code);
		return result;
	}

	/**
	 * 实例服务区摄像头数据
	 * @param dto
	 * @param serverJson
	 */
	private void initServerMonitor(CrossDetailInfoDto dto, JSONObject serverJson) {
		JSONObject monitorJson = cache.getJsonByHash(ElectromechanicalConstant.MONITOR_RESOURCE_CACHE);
		if (serverJson == null || dto == null)
			return;
		ServiceAreaCrossDetailInfoDto serviceDetailInfo = dto.getServiceDetailInfo();
		if (serviceDetailInfo == null)
			return;
		List<ServiceAreaInfoDto> serviceAreaInfos = serviceDetailInfo.getServiceAreaInfos();
		if (serviceAreaInfos == null)
			return;
		ServerMonitorSourceEnum[] values = ServerMonitorSourceEnum.values();
		List<MonitorAreaInfoDto> list = new ArrayList<>(values.length);
		serviceDetailInfo.setMonitorAreas(list);
		for (ServerMonitorSourceEnum source : values) {
			MonitorAreaInfoDto monitorAreaInfoDto = new MonitorAreaInfoDto();
			list.add(monitorAreaInfoDto);
			monitorAreaInfoDto.setName(source.getName());
			monitorAreaInfoDto.setSort(source.getSort());
			for (ServiceAreaInfoDto serviceAreaInfoDto : serviceAreaInfos) {
                JSONObject jsonObject;
				if("".equals(serviceAreaInfoDto.getCode()) || serviceAreaInfoDto.getCode() == null){
                    jsonObject = new JSONObject();
				}else {
                    jsonObject = cache.getJsonByHashCache(ElectromechanicalConstant.CACHE_SERVICE_HIK_RESOURCE, serviceAreaInfoDto.getCode());
                }
				String camarStrs = jsonObject.getString(source.name());
				switch (serviceAreaInfoDto.getType()) {
					case "1":
						monitorAreaInfoDto.setUpCameras(initServiceCamars(camarStrs, monitorJson, source.getSort()));
						break;
					default:
						monitorAreaInfoDto.setDownCameras(initServiceCamars(camarStrs, monitorJson, source.getSort()));
				}
			}
		}
//		list.sort(Comparator.comparingInt(MonitorAreaInfoDto::getSort));
	}

	private List<CameraResultDto> initServiceCamars(String camarStrs, JSONObject monitorJson, int sort) {
		if (StringUtils.isBlank(camarStrs))
			return Collections.emptyList();
		String[] split = camarStrs.split(",");
		int length = split.length;
		List<CameraResultDto> result = new ArrayList<>(length);
		for (int i = 0; i < length; i++) {
			CameraResultDto dto = new CameraResultDto();
			dto.setDeviceId(split[i]);
			JSONObject jsonObject = monitorJson.getJSONObject(split[i]);
			//   // 内场摄像头有名字给名字
//			if (sort == ServerMonitorSourceEnum.inFieldResource.getSort()){
				if (jsonObject == null){
					dto.setName("监控" + ((i + 1)<10?"0"+(i + 1):(i + 1)));
				}else {
					String name = jsonObject.getString("name");
					int index1 = name.indexOf("内场");
					int index2 = name.indexOf("外场");
					dto.setStatus(jsonObject.getString("status"));
					dto.setName(name);
				}
			result.add(dto);
		}
//		result.sort(Comparator.comparing(CameraResultDto::getName));
		return result;
	}

	/**
	 * 实例服务区详细信息
	 *
	 * @param dto
	 */
	private void initServerInfo(CrossDetailInfoDto dto) {
		String name = dto.getName();
		// 服务区流量信息
		JSONObject json = cache.getJsonByHashCache(ElectromechanicalConstant.CACHE_FLOW_RANK,
				ElectromechanicalConstant.FLOW_TYPE_SERVICE_AREA_CACHE_KEY_NAME);
		if (json == null)
			throw new BusinessException("服务区流量数据错误");
		// 服务区当日车流量缓存
		JSONObject dayFlowJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_SERVICE_DAY_FLOW);

		// 服务区当前车流量缓存
		JSONObject nowFlowJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_SERVICE_NOW_FLOW);

		// 两客一危缓存
		JSONObject lyJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_SERVICE_SPECIAL_FLOW);

		// 服务区重点车辆信息
		ServiceAreaCrossDetailInfoDto result = new ServiceAreaCrossDetailInfoDto();
		List<ServiceAreaInfoDto> infos = new ArrayList<>(2);
		result.setServiceAreaInfos(infos);
		for (ServerDirectionEnum server : ServerDirectionEnum.values()) {
			String gcode = initServiceAreaCode(name, server, json);
			ServiceAreaInfoDto initServiceAreaInfo = initServiceAreaDayFlowInfo(gcode, dayFlowJson);
			initServiceAreaInfo.setType(server.getType());
			initServiceAreaInfo.setName(server.getName());
			initServiceAreaNowFlowInfo(gcode, nowFlowJson, initServiceAreaInfo);
			initLyCarNum(initServiceAreaInfo, lyJson);
			infos.add(initServiceAreaInfo);
		}
		dto.setServiceDetailInfo(result);

		// 服务区（新）扩展信息
		ServiceExpandDto expDto = new ServiceExpandDto();
		getServices(infos, expDto);
		dto.setServiceExpand(expDto);
		JSONObject serviceFlow = getServiceFlow(infos);
		dto.setServiceFlow(serviceFlow);
	}

	/**
	 * 服务区扩展信息处理
	 * @param serviceAreaInfos 服务区上下行信息
	 * @param expDto dto
	 */
	private void getServices(List<ServiceAreaInfoDto> serviceAreaInfos, ServiceExpandDto expDto) {
		ServiceAreaInfoDto serviceAreaInfoDto = serviceAreaInfos.get(0);
		String code = serviceAreaInfoDto.getCode();
		//找到对用的服务区信息
		JSONObject tempJson =  cache.getJsonByHashCache(ElectromechanicalConstant.CACHE_SERVICE_SUBSIDIARY, code);
		getExpDto(serviceAreaInfoDto, expDto, tempJson);

		if (serviceAreaInfos.size() > 1) {
			serviceAreaInfoDto = serviceAreaInfos.get(1);
			code = serviceAreaInfoDto.getCode();
			JSONObject temp = cache.getJsonByHashCache(ElectromechanicalConstant.CACHE_SERVICE_SUBSIDIARY, code);
			getExpDto(serviceAreaInfoDto, expDto, temp);
		}
		if(null != expDto.getUpRestroomNum() && null != expDto.getDownRestroomNum())
		{
			expDto.setTotalRestroomNum(Integer.parseInt(expDto.getUpRestroomNum()) + Integer.parseInt(expDto.getDownRestroomNum()) + "");
		}else if(null != expDto.getDownRestroomNum())
		{
			expDto.setTotalRestroomNum(expDto.getDownRestroomNum());
		}else if(null != expDto.getUpRestroomNum())
		{
			expDto.setTotalRestroomNum(expDto.getUpRestroomNum());
		}

		if(null != expDto.getUpChargPiles() && null != expDto.getDownChargPiles())
		{
			expDto.setTotalChargPiles(Integer.parseInt(expDto.getUpChargPiles()) + Integer.parseInt(expDto.getDownChargPiles()) + "");
		}else if(null != expDto.getDownChargPiles())
		{
			expDto.setTotalChargPiles(expDto.getDownChargPiles());
		}else if(null != expDto.getUpChargPiles())
		{
			expDto.setTotalChargPiles(expDto.getUpChargPiles());
		}

		if(null != expDto.getUpParkSpace() && null != expDto.getDownParkSpace())
		{
			expDto.setTotalParkSpace(Integer.parseInt(expDto.getUpParkSpace()) + Integer.parseInt(expDto.getDownParkSpace()) + "");
		}else if(null != expDto.getUpParkSpace())
		{
			expDto.setTotalParkSpace(expDto.getUpParkSpace());
		}else if(null != expDto.getDownParkSpace())
		{
			expDto.setTotalParkSpace(expDto.getDownParkSpace());
		}
	}

	private void getExpDto(ServiceAreaInfoDto serviceAreaInfoDto, ServiceExpandDto expDto, JSONObject tempJson)
	{
		if(null != tempJson) {
			String destination = tempJson.getString("destination");
			int parkingTotal = tempJson.getInteger("parkingTotal") == null ? 0 : tempJson.getInteger("parkingTotal");
			int chargeNum = tempJson.getInteger("chargeNum") == null ? 0 : tempJson.getInteger("chargeNum");
			int maleUrinalNum = tempJson.getInteger("maleUrinalNum") == null ? 0 : tempJson.getInteger("maleUrinalNum");
			int maleToiletNum = tempJson.getInteger("maleToiletNum") == null ? 0 : tempJson.getInteger("maleToiletNum");
			int femaleToiletNum = tempJson.getInteger("femaleToiletNum") == null ? 0 : tempJson.getInteger("femaleToiletNum");

			if ("1".equals(serviceAreaInfoDto.getType())) {
				expDto.setUpDestination(destination);
				expDto.setUpParkSpace(parkingTotal + "");
				expDto.setUpChargPiles(chargeNum + "");
				expDto.setUpManRestroomNum(maleUrinalNum + maleToiletNum + "");
				expDto.setUpWomRestroomNum(femaleToiletNum + "");
				expDto.setUpRestroomNum(maleUrinalNum + maleToiletNum + femaleToiletNum + "");
			} else {

				expDto.setDownDestination(destination);
				expDto.setDownParkSpace(parkingTotal + "");
				expDto.setDownChargPiles(chargeNum + "");
				expDto.setDownManRestroomNum(maleUrinalNum + maleToiletNum + "");
				expDto.setDownWomRestroomNum(femaleToiletNum + "");
				expDto.setDownRestroomNum(maleUrinalNum + maleToiletNum + femaleToiletNum + "");
			}

			expDto.setSupermarketService(judgeExpVal(expDto.getSupermarketService(), tempJson.getString("supermarketService")));
			expDto.setFoodService(judgeExpVal(expDto.getFoodService(), tempJson.getString("foodService")));
			expDto.setStayService(judgeExpVal(expDto.getStayService(), tempJson.getString("stayService")));
			expDto.setDriverHomeService(judgeExpVal(expDto.getDriverHomeService(), tempJson.getString("driverHomeService")));
			expDto.setGasService(judgeExpVal(expDto.getGasService(), tempJson.getString("gasService")));

			expDto.setSwapService(judgeExpVal(expDto.getSwapService(), tempJson.getString("swapService")));
			expDto.setGasGunService(judgeExpVal(expDto.getGasGunService(), tempJson.getString("gasGunService")));
			expDto.setAutomobileService(judgeExpVal(expDto.getAutomobileService(), tempJson.getString("automobileService")));
			expDto.setEtcCustomerService(judgeExpVal(expDto.getEtcCustomerService(), tempJson.getString("etcCustomerService")));

			expDto.setDirector(tempJson.getString("director"));
			expDto.setTelephone(tempJson.getString("telephone"));
			expDto.setHotline(tempJson.getString("hotline"));
			expDto.setType(tempJson.getString("type"));
			expDto.setMonitorCharacter(tempJson.getString("monitorCharacter"));
		}
	}

	private JSONObject getServiceFlow(List<ServiceAreaInfoDto> serviceAreaInfos)
	{
		ServiceAreaInfoDto serviceAreaInfoDto = serviceAreaInfos.get(0);
		String code = serviceAreaInfoDto.getCode();
		JSONObject rtn = new JSONObject();
		//找到对用的服务区信息
		JSONObject tempJson =  cache.getJsonByHashCache(ElectromechanicalConstant.SERVICE_AREA_NEW_FLOW, code);
		JSONObject t = cache.getJsonByHashCache(ElectromechanicalConstant.SERVICE_AREA_DAY_NEW_FLOW, code);
		if(null != tempJson)
		{
			if(null != t)
			{
				tempJson.put("danTotal", t.getLong("dangerTotalFlow"));
				tempJson.put("peoTotal", t.getLong("passengerFlow"));
				tempJson.put("total", t.getLong("totalFlow"));
				tempJson.put("freight", t.getLong("truckFlow"));
				tempJson.put("passenger", t.getLong("carFlow"));
			}
			if ("1".equals(serviceAreaInfoDto.getType())) {
				rtn.put("1", tempJson);
			}else {
				rtn.put("2", tempJson);
			}
		}


		if(serviceAreaInfos.size() > 1)
		{
			serviceAreaInfoDto = serviceAreaInfos.get(1);
			code = serviceAreaInfoDto.getCode();
			tempJson =  cache.getJsonByHashCache(ElectromechanicalConstant.SERVICE_AREA_NEW_FLOW, code);
			t = cache.getJsonByHashCache(ElectromechanicalConstant.SERVICE_AREA_DAY_NEW_FLOW, code);
			if(null != tempJson)
			{
				if(null != t)
				{
					tempJson.put("danTotal", t.getLong("dangerTotalFlow"));
					tempJson.put("peoTotal", t.getLong("passengerFlow"));
					tempJson.put("total", t.getLong("totalFlow"));
					tempJson.put("freight", t.getLong("truckFlow"));
					tempJson.put("passenger", t.getLong("carFlow"));
				}
				if ("1".equals(serviceAreaInfoDto.getType())) {
					rtn.put("1", tempJson);
				}else {
					rtn.put("2", tempJson);
				}
			}
		}

		if(rtn.size() > 1)
		{
			JSONObject temp1 = rtn.getJSONObject("1");
			JSONObject temp2 = rtn.getJSONObject("2");
			Long yearDanTotal = temp1.getLongValue("yearDanTotal") + temp2.getLongValue("yearDanTotal");
			yearDanTotal = yearDanTotal == 0 ? null : yearDanTotal;
			Long yesterdayDanTotal = temp1.getLongValue("yesterdayDanTotal") + temp2.getLongValue("yesterdayDanTotal");
			yesterdayDanTotal = yesterdayDanTotal == 0 ? null : yesterdayDanTotal;
			Long yearPeoTotal = temp1.getLongValue("yearPeoTotal") + temp2.getLongValue("yearPeoTotal");
			yearPeoTotal = yearPeoTotal == 0 ? null : yearPeoTotal;
			Long yesterdayPeoTotal = temp1.getLongValue("yesterdayPeoTotal") + temp2.getLongValue("yesterdayPeoTotal");
			yesterdayPeoTotal = yesterdayPeoTotal == 0 ? null : yesterdayPeoTotal;
			Long yearTotal = temp1.getLongValue("yearTotal") + temp2.getLongValue("yearTotal");
			yearTotal = yearTotal == 0 ? null : yearTotal;
			Long yearFreight = temp1.getLongValue("yearFreight") + temp2.getLongValue("yearFreight");
			yearFreight = yearFreight == 0 ? null : yearFreight;
			Long yearPassenger = temp1.getLongValue("yearPassenger") + temp2.getLongValue("yearPassenger");
			yearPassenger = yearPassenger == 0 ? null : yearPassenger;
			Long yesterdayTotal = temp1.getLongValue("yesterdayTotal") + temp2.getLongValue("yesterdayTotal");
			yesterdayTotal = yesterdayTotal == 0 ? null : yesterdayTotal;
			Long yesterdayPassenger = temp1.getLongValue("yesterdayPassenger") + temp2.getLongValue("yesterdayPassenger");
			yesterdayPassenger = yesterdayPassenger == 0 ? null : yesterdayPassenger;
			Long yesterdayFreight = temp1.getLongValue("yesterdayFreight") + temp2.getLongValue("yesterdayFreight");
			yesterdayFreight = yesterdayFreight == 0 ? null : yesterdayFreight;

			Long danTotal = temp1.getLongValue("danTotal") + temp2.getLongValue("danTotal");
			danTotal = danTotal == 0 ? null : danTotal;
			Long peoTotal = temp1.getLongValue("peoTotal") + temp2.getLongValue("peoTotal");
			peoTotal = peoTotal == 0 ? null : peoTotal;
			Long total = temp1.getLongValue("total") + temp2.getLongValue("total");
			total = total == 0 ? null : total;
			Long freight = temp1.getLongValue("freight") + temp2.getLongValue("freight");
			freight = freight == 0 ? null : freight;
			Long passenger = temp1.getLongValue("passenger") + temp2.getLongValue("passenger");
			passenger = passenger == 0 ? null : passenger;

			JSONObject all = new JSONObject();
			all.put("yearDanTotal", yearDanTotal);
			all.put("yesterdayDanTotal", yesterdayDanTotal);
			all.put("yearPeoTotal", yearPeoTotal);
			all.put("yesterdayPeoTotal", yesterdayPeoTotal);
			all.put("yearTotal", yearTotal);
			all.put("yearFreight", yearFreight);
			all.put("yearPassenger", yearPassenger);
			all.put("yesterdayTotal", yesterdayTotal);
			all.put("yesterdayPassenger", yesterdayPassenger);
			all.put("yesterdayFreight", yesterdayFreight);
			all.put("danTotal", danTotal);
			all.put("peoTotal", peoTotal);
			all.put("total", total);
			all.put("freight", freight);
			all.put("passenger", passenger);
			all.put("source", temp1.getString("source"));
			rtn.put("all", all);
		}
		else if(rtn.size() == 1)
		{
			rtn.put("all", rtn.values().iterator().next());
		}
		return rtn;
	}

	/**
	 * 判断是否在线
	 * @param oriStr 原值
	 * @param nowStr 现值
	 * @return str
	 */
	private String judgeExpVal(String oriStr, String nowStr)
	{
		if(StrUtil.isNotEmpty(oriStr) && "1".equals(oriStr))
		{
			return oriStr;
		}else {
			return nowStr;
		}
	}

	/**
	 * 根据上下行模糊查询对应的服务区唯一编码
	 *
	 * @param name   服务区名称
	 * @param server 上下行类型
	 * @param json   服务区车流量信息
	 * @return
	 */
	private String initServiceAreaCode(String name, ServerDirectionEnum server, JSONObject json) {
		JSONArray jsonArray = json.getJSONArray(server.name());
		for (int i = 0; i < jsonArray.size(); i++) {
			JSONObject jsonObject = jsonArray.getJSONObject(i);
			if (jsonObject.getString("name").contains(name)) {
				return jsonObject.getString("code");
			}
		}
		return null;
	}

	/**
	 * 初始化服务区两客一危
	 *
	 * @param dto
	 * @param json
	 */
	private void initLyCarNum(ServiceAreaInfoDto dto, JSONObject json) {
		if (json == null || dto.getCode() == null)
			return;
		String hashKey = dto.getCode();
		BigDecimal bigDecimal = json.getBigDecimal(hashKey);
		dto.setLyCarNum(bigDecimal);
	}

	/**
	 * 计算两客一危的车流量数据
	 * @param lyCarNum
	 * @param jsonByHashCache
	 * @param serverInOut
	 * @param hashKey
	 * @return
	 */
	protected BigDecimal matchLyCarNum(BigDecimal lyCarNum, JSONObject jsonByHashCache, ServerInOutEnum serverInOut,
									   String hashKey) {
		BigDecimal bd;
		if (!serverInOut.equals(ServerInOutEnum.in) || jsonByHashCache == null
				|| (bd = jsonByHashCache.getBigDecimal(hashKey)) == null) {
			return lyCarNum;
		}
		if (lyCarNum == null) {
			lyCarNum = new BigDecimal(0);
		}
		switch (serverInOut.getMethod()) {
			case "add":
				return lyCarNum.add(bd);
			case "div":
				return lyCarNum.subtract(bd);
		}
		return lyCarNum;
	}

	/**
	 * 实例当天服务区流量排名及当前车辆排名信息
	 *
	 * @param gcode       唯一标识符
	 * @param dayFlowJson 当日车流量缓存
	 * @return
	 */
	protected ServiceAreaInfoDto initServiceAreaDayFlowInfo(String gcode, JSONObject dayFlowJson) {
		ServiceAreaInfoDto dto = new ServiceAreaInfoDto();
		if (dayFlowJson == null)
			return dto;
		BigDecimal dayFlow = dayFlowJson.getBigDecimal(gcode);
		BigDecimal daySort = dayFlowJson.getBigDecimal(gcode + "_rank");
		dto.setDayFlow(dayFlow);
		dto.setDaySort(daySort == null ? 0 : daySort.intValue());
		return dto;
	}

	/**
	 * 实例当前服务区流量排名及当前车辆排名信息
	 *
	 * @param gcode       国编
	 * @param nowFlowJson 当日车流量缓存
	 * @param dto         服务区信息
	 * @return
	 */
	protected void initServiceAreaNowFlowInfo(String gcode, JSONObject nowFlowJson, ServiceAreaInfoDto dto) {
		if (dto == null || nowFlowJson == null)
			return;
		BigDecimal nowFlow = nowFlowJson.getBigDecimal(gcode);
		BigDecimal nowSort = nowFlowJson.getBigDecimal(gcode + "_rank");
		dto.setNowFlow(nowFlow);
		dto.setCode(gcode);
		dto.setNowSort(nowSort == null ? 0 : nowSort.intValue());
	}

	/**
	 * 实例服务区流量及排名信息
	 *
	 * @param serverFlowJson
	 * @param type
	 * @param nameStr        名称
	 * @return
	 */
	protected ServiceAreaInfoDto initServiceAreaFlowInfo(JSONObject serverFlowJson, ServerDirectionEnum type,
														 String nameStr) {
		if (type == null)
			throw new BusinessException("暂不支持的服务区类型");
		JSONArray jsonArray = serverFlowJson.getJSONArray(type.name());
		ServiceAreaInfoDto result = null;
		if (jsonArray != null) {
			AtomicInteger index = new AtomicInteger(0);
			try {
				result = IntStream.range(0, jsonArray.size()).mapToObj(i -> jsonArray.getJSONObject(i))
						.sorted((json0, json1) -> json1.getBigDecimal("flow").compareTo(json0.getBigDecimal("flow")))
						.filter(json -> {
							index.getAndIncrement();
							return json.getString("name").contains(nameStr);
						}).map(json -> {
							ServiceAreaInfoDto dto = new ServiceAreaInfoDto();
							dto.setInFlow(json.getBigDecimal("flow"));
							dto.setInSort(index.get());
							dto.setCode(json.getString("code"));
							return dto;
						}).findFirst().get();
			} catch (Exception e) {
				log.debug("服务区流量信息错误:" + e.getMessage());
			}
		}
		if (result == null) {
			result = new ServiceAreaInfoDto();
		}
		result.setType(type.getType());
		result.setName(type.getName());
		return result;
	}

	private String initAlarmStr(JSONObject dynamicJson, String gcode) {
		//[1:正常, 2:温度告警, 3:湿度告警, 4:水浸告警, 5:烟雾告警, 6:门禁告警, 7:动力告警]
		if(dynamicJson == null) return "1";
		JSONArray arr = dynamicJson.getJSONArray(gcode);
		if(arr == null || arr.isEmpty()) return "1";
		List<String> list = new ArrayList<>();
		for(int i = 0 ; i < arr.size() ; i++) {
			JSONObject json = arr.getJSONObject(i);
			String deviceName = json.getString("deviceName");
			if (ObjectUtils.isEmpty(deviceName)) {
				continue;
			}
			//温度设备
			if (deviceName.contains(TollDeviceEnum.TOLL_DEVICE_TEMPERATURE.getDeviceType())) {
				if(!ObjectUtils.isEmpty(json.getJSONObject("alarm"))) {
					list.add("2");
				}
				continue;
			}
			//湿度设备
			if (deviceName.contains(TollDeviceEnum.TOLL_DEVICE_HUMIDITY.getDeviceType())) {
				if(!ObjectUtils.isEmpty(json.getJSONObject("alarm"))) {
					list.add("3");
				}
				continue;
			}
			//水浸设备
			if (deviceName.contains(TollDeviceEnum.TOLL_DEVICE_WATER.getDeviceType())) {
				if(!ObjectUtils.isEmpty(json.getJSONObject("alarm"))) {
					list.add("4");
				}
				continue;
			}
			//烟雾设备
			if (deviceName.contains(TollDeviceEnum.TOLL_DEVICE_SMOKE.getDeviceType())) {
				if(!ObjectUtils.isEmpty(json.getJSONObject("alarm"))) {
					list.add("5");
				}
				continue;
			}
			//门禁设备
			if (deviceName.contains(TollDeviceEnum.TOLL_DEVICE_ACCESS_CONTROL.getDeviceType())) {
				if(!ObjectUtils.isEmpty(json.getJSONObject("alarm"))) {
					list.add("6");
				}
				continue;
			}
			//动环监控设备
			if (deviceName.contains(TollDeviceEnum.TOLL_DEVICE_DEVICE_MONITOR.getDeviceType())) {
				if(!ObjectUtils.isEmpty(json.getJSONObject("alarm"))) {
					if(!list.contains("7")) {
						list.add("7");
					}
				}
				continue;
			}
			//雅达电表
			if (deviceName.contains(TollDeviceEnum.TOLL_DEVICE_ELECTRICITY.getDeviceType())) {
				if(!ObjectUtils.isEmpty(json.getJSONObject("alarm"))) {
					if(!list.contains("7")) {
						list.add("7");
					}
				}
				continue;
			}
			//蓄电池
			if (deviceName.contains(TollDeviceEnum.TOLL_DEVICE_BATTERY.getDeviceType())) {
				if(!ObjectUtils.isEmpty(json.getJSONObject("alarm"))) {
					if(!list.contains("7")) {
						list.add("7");
					}
				}
				continue;
			}
			//空调
			if (deviceName.contains(TollDeviceEnum.TOLL_DEVICE_SAIR_CONDITIONER.getDeviceType())) {
				if(!ObjectUtils.isEmpty(json.getJSONObject("alarm"))) {
					if(!list.contains("7")) {
						list.add("7");
					}
				}
				continue;
			}
			//开关电源
			if (deviceName.contains(TollDeviceEnum.TOLL_DEVICE_SWITCH_POWER.getDeviceType())) {
				if(!ObjectUtils.isEmpty(json.getJSONObject("alarm"))) {
					if(!list.contains("7")) {
						list.add("7");
					}
				}
				continue;
			}
		}
		list.sort((o1, o2) -> o1.compareTo(o2));
		return list.isEmpty() ? "1" : Joiner.on(",").join(list);
	}
}
