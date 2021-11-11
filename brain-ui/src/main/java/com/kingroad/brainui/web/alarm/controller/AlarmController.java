package com.kingroad.brainui.web.alarm.controller;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import shz.ToList;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.exception.ResultDataNotFoundException;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.web.alarm.dto.AlarmDataDto;
import com.kingroad.brainui.web.alarm.dto.AlarmTypeQueryDto;
import com.kingroad.brainui.web.alarm.dto.BnormalLatentDto;
import com.kingroad.brainui.web.alarm.dto.ConGdInfoDto;
import com.kingroad.brainui.web.alarm.dto.CongestionInfoDto;
import com.kingroad.brainui.web.alarm.dto.CongestionQueryDto;
import com.kingroad.brainui.web.alarm.dto.HelpAlarmDataDto;
import com.kingroad.brainui.web.alarm.dto.HelpAlarmQueryDto;
import com.kingroad.brainui.web.crosscache.dto.LngLatDto;
import com.kingroad.brainui.web.video.dto.CameraResultDto;
import com.kingroad.brainui.web.video.service.ICameraQueryService;

@Api(tags = "告警信息")
@RestController
@RequestMapping("alarm")
public class AlarmController {

	@Autowired
	private CacheUtil cache;
	@Autowired
	private ICameraQueryService cameraQueryService;
	
	@GetMapping("test")
	public JsonResult<List<CameraResultDto>> test(){
		List<LngLatDto> lonlats = new ArrayList<>(1);
		lonlats.add(new LngLatDto("114.76548275833088", "25.583321506087326"));
		cameraQueryService.batch(lonlats);
		return JsonResult.ok(cameraQueryService.batch(lonlats));
	}

	@GetMapping("alarmData")
	@ApiOperation("列表_告警列表信息")
	public JsonResult<List<AlarmDataDto>> getAlarmDataList(@Validated AlarmTypeQueryDto dto) {
		List<AlarmDataDto> result;
		String aralmType = dto.getAralmType();
		switch (aralmType) {
		case ElectromechanicalConstant.ALARM_TYPE_HELP:// 求援
			result = getHelpTypeAlarm();
			break;
		case ElectromechanicalConstant.ALARM_TYPE_WARN:// 路段拥堵情况
			result = getWarnTypeAlarm();
			break;
		case ElectromechanicalConstant.ALARM_TYPE_GD_YD:// 高德拥堵情况
			result = getGdYdTypeAlarm();
			break;
		default:// 车辆异常
			result = getCarTypeExce();
		}

		if (!aralmType.equals(ElectromechanicalConstant.ALARM_TYPE_WARN)
				&& !aralmType.equals(ElectromechanicalConstant.ALARM_TYPE_GD_YD)) {
			result.sort((o1, o2) -> o2.getAlarmTime().compareTo(o1.getAlarmTime()));
		}
		// 过滤车辆异常数据
		result = filterCarTypeExce(result, aralmType);
		return JsonResult.ok(result.size() > 30 ? result.subList(0, 30) : result);
	}

	/**
	 * 过滤车辆异常数据
	 * 
	 * @param result    异常结果集
	 * @param aralmType 告警类型
	 * @return
	 */
	private List<AlarmDataDto> filterCarTypeExce(List<AlarmDataDto> result, String aralmType) {
		if (aralmType.equals(ElectromechanicalConstant.ALARM_TYPE_HELP)
				|| aralmType.equals(ElectromechanicalConstant.ALARM_TYPE_WARN)
				|| aralmType.equals(ElectromechanicalConstant.ALARM_TYPE_GD_YD)) {
			return result;
		}
		return ToList.collect(result.stream().filter(e -> {
			JSONObject crossJson = cache.getJsonByHashCache(ElectromechanicalConstant.TRAILS_CACHE,
					e.getCode() + "_" + e.getColorCode());
			if (crossJson == null || crossJson.isEmpty()) {
				return false;
			}
			if (crossJson.getString("enTollName").contains("收费站")) {
				return false;
			}
			String initDateTime = crossJson.getString("enTime");
			if (StringUtils.isBlank(initDateTime)) {
				return false;
			}
			JSONArray trailsArr = crossJson.getJSONArray(ElectromechanicalConstant.TRAILS_HASH_TRAILSLINE_KEY);
			int arrSize = trailsArr.size();
			if (trailsArr == null || arrSize < 3) {
				return false;
			}
			int size = 0;
			for (int i = 0; i < trailsArr.size(); i++) {
				if (ElectromechanicalConstant.CROSS_FLAG_GANTRY
						.equals(trailsArr.getJSONObject(i).getString("crossingType"))) {
					size++;
				}
			}
			if (size < 2) {
				return false;
			}
			return true;
		}));
	}

	/**
	 * 获取车辆异常结果集
	 * 
	 * @return
	 */
	private List<AlarmDataDto> getCarTypeExce() {
		Date now = new Date();
		SimpleDateFormat fromat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		/** 获取车辆疲劳驾驶列表 */
		JSONObject json = cache.getJsonByHash(ElectromechanicalConstant.CACHE_TIRED);
		/** 获取车辆超速列表 */
		JSONObject speedJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_SPEED);
		List<AlarmDataDto> result = new ArrayList<>(60);
		/** 初始化疲劳驾驶结果集 */
		getTiredData(result, json, now, fromat);
		/** 初始化危险驾驶结果集 */
		getSpeedData(result, speedJson, now, fromat);

		return result;
	}

	/**
	 * 筛选危险驾驶数据
	 * 
	 * @param result 结果集容器
	 * @param json   危险驾驶数据
	 * @param now    当前时间
	 * @param fromat 时间格式化类型
	 */
	private void getSpeedData(List<AlarmDataDto> result, JSONObject json, Date now, SimpleDateFormat fromat) {
		if (json == null || json.isEmpty()) {
			return;
		}
		StringBuilder sb = new StringBuilder();
		int i = 0;
		for (Entry<String, Object> entry : json.entrySet()) {
			JSONObject jo = json.getJSONObject(entry.getKey());
			Date date = jo.getDate("report_time");
			if (date.compareTo(now) > 0) {
				continue;
			}
			AlarmDataDto alarmDataDto = new AlarmDataDto();
			alarmDataDto.setAlarmType(ElectromechanicalConstant.ALARM_TYPE_CAR_EXCEPTION);
			String plateCode = jo.getString("plate_code");
			alarmDataDto.setCode(plateCode);
			String key = entry.getKey();
			alarmDataDto.setColorCode(entry.getKey().split("_")[1]);
			if (alarmDataDto.getCode() == null || alarmDataDto.getColorCode() == null) {
				continue;
			}
			JSONObject carJson = cache.getJsonByHashCache(ElectromechanicalConstant.TRAILS_CACHE, key);
			if (carJson == null || carJson.isEmpty()) {
				continue;
			}
			JSONArray trailsArr = carJson.getJSONArray(ElectromechanicalConstant.TRAILS_HASH_TRAILSLINE_KEY);
			if (trailsArr == null || trailsArr.size() < 2) {
				continue;
			}
			alarmDataDto.setAlarmTime(fromat.format(date));
			alarmDataDto.setAlarmName("危险驾驶");

			alarmDataDto.setAlarmContent(sb.append(plateCode.substring(0, plateCode.length() -3)).append("***").append(" ").append(jo.getString("road_code"))
					.append(jo.getString("road_name")).append(" ").append(jo.getString("section_name")).toString());
			sb.delete(0, sb.length());
			result.add(alarmDataDto);
			if (i++ > 30) {
				break;
			}
		}
	}

	/**
	 * 获取疲劳驾驶结果集，取前30个数据
	 * 
	 * @param result 结果容器
	 * @param json   疲劳驾驶数据
	 * @param now    当前时间
	 * @param fromat 时间格式化类型
	 */
	private void getTiredData(List<AlarmDataDto> result, JSONObject json, Date now, SimpleDateFormat fromat) {
		if (json == null || json.isEmpty()) {
			return;
		}
		StringBuilder sb = new StringBuilder();
		int i = 0;
		for (Entry<String, Object> entry : json.entrySet()) {
			JSONObject jo = json.getJSONObject(entry.getKey());
			Date date = jo.getDate("report_time");
			if (date.compareTo(now) > 0) {
				continue;
			}
			AlarmDataDto alarmDataDto = new AlarmDataDto();
			String plateCode = jo.getString("plate_code");
			alarmDataDto.setCode(plateCode);
			String key = entry.getKey();
			alarmDataDto.setColorCode(key.split("_")[1]);
			if (alarmDataDto.getCode() == null || alarmDataDto.getColorCode() == null) {
				continue;

			}
			JSONObject carJson = cache.getJsonByHashCache(ElectromechanicalConstant.TRAILS_CACHE, key);
			if (carJson == null || carJson.isEmpty()) {
				continue;
			}
			JSONArray trailsArr = carJson.getJSONArray(ElectromechanicalConstant.TRAILS_HASH_TRAILSLINE_KEY);
			if (trailsArr == null || trailsArr.size() < 2) {
				continue;
			}
			alarmDataDto.setAlarmType(ElectromechanicalConstant.ALARM_TYPE_CAR_EXCEPTION);
			alarmDataDto.setAlarmTime(fromat.format(date));
			alarmDataDto.setAlarmName("疲劳驾驶");
			alarmDataDto.setAlarmContent(sb.append(plateCode.substring(0, plateCode.length() -3)).append("***").append(" ").append(jo.getString("road_code"))
					.append(jo.getString("road_name")).append(" ").append(jo.getString("section_name")).toString());
			sb.delete(0, sb.length());
			result.add(alarmDataDto);
			if (i++ > 30) {
				break;
			}
		}
	}

	/**
	 * 获取高德拥堵结果集
	 * 
	 * @return
	 */
	@SuppressWarnings("unchecked")
	private List<AlarmDataDto> getGdYdTypeAlarm() {
		JSONObject json = cache.getJsonByHash(ElectromechanicalConstant.CACHE_GD_YD);
		if (json == null || json.isEmpty()) {
			return Collections.EMPTY_LIST;
		}
		List<Integer> states = Arrays.asList(2, 3, 4);

		List<AlarmDataDto> result = ToList.collect(json.keySet().stream().sorted((key1, key2) -> {
			JSONObject jo1 = json.getJSONObject(key1);
			JSONObject jo2 = json.getJSONObject(key2);
			// 字段为空时返回 -1
			try {
				int i = jo2.getInteger("state") - jo1.getInteger("state");
				return i != 0 ? i : jo2.getString("roadName").compareTo(jo1.getString("roadName"));
			} catch (Exception e) {
				return -1;
			}
		}).map(key -> {
			JSONObject jo = json.getJSONObject(key);
			// 筛选拥堵的数据
			Integer state = jo.getInteger("state");
			// 拥堵长度
			Integer distance = jo.getInteger("distance");
			// 拥堵趋势
			Integer trend = jo.getInteger("trend");
			if (!states.contains(state)) {
				return null;
			}
			// 格式化数据
			AlarmDataDto alarmDataDto = new AlarmDataDto();
			alarmDataDto.setAlarmType(ElectromechanicalConstant.ALARM_TYPE_GD_YD);
			alarmDataDto.setAlarmName(state == 2 ? "缓行" : state == 3 ? "拥堵" : "严重拥堵");
			alarmDataDto.setCode(key);
			String content = jo.getString("roadName") + "  拥堵长度:" + distance.toString() + "米  拥堵趋势:"
					+ (trend == 1 ? "拥堵" : trend == 2 ? "趋向严重" : "趋向疏通");
			alarmDataDto.setAlarmContent(content);
			return alarmDataDto;
		}).filter(Objects::nonNull));
		return result;
	}

	/**
	 * 获取路况拥堵结果集
	 * 
	 * @return
	 */
	@SuppressWarnings("unchecked")
	private List<AlarmDataDto> getWarnTypeAlarm() {
		// 获取缓存
		JSONObject json = cache.getJsonByHash(ElectromechanicalConstant.CACHE_AREA_PUB);
		if (json == null || json.isEmpty()) {
			return Collections.EMPTY_LIST;
		}

		// 处理数据
		List<Integer> states = Arrays.asList(2, 3, 4);
		List<AlarmDataDto> result = ToList.collect(json.entrySet().stream().map(entry -> {
			JSONObject jo = json.getJSONObject(entry.getKey());
			// 筛选拥堵的数据
			Integer state = jo.getInteger("state");
			if (!states.contains(state)) {
				return null;
			}
			// 格式化数据
			AlarmDataDto alarmDataDto = new AlarmDataDto();
			alarmDataDto.setAlarmType(ElectromechanicalConstant.ALARM_TYPE_WARN);
			alarmDataDto.setAlarmName(state == 2 ? "缓慢" : state == 3 ? "道路拥堵" : "道路极度拥堵");
			alarmDataDto.setCode(entry.getKey());
			Integer travelTime = jo.getInteger("travelTime");
			String content = jo.getString("roadName") + "  拥堵长度:" + jo.getString("length") + "米  预计通行时间约:"
					+ (travelTime / 60) + "分钟";
			alarmDataDto.setAlarmContent(content);
			return alarmDataDto;
		}).filter(Objects::nonNull));
		return result;
	}

	/**
	 * 获取救援告警结果集
	 * 
	 * @return
	 */
	@SuppressWarnings("unchecked")
	private List<AlarmDataDto> getHelpTypeAlarm() {
		JSONObject json = cache.getJsonByHash(ElectromechanicalConstant.CACHE_HELP_INFO);/** 求助求援缓存key名 */ 
		if (json == null || json.isEmpty()) {
			return Collections.EMPTY_LIST;
		}
		JSONObject helpDetailJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_OTHERS_HITCH_LST);/** 求助救援信息 */
		Set<Entry<String, Object>> entrySet = json.entrySet();
		List<AlarmDataDto> result = new ArrayList<>(entrySet.size());
		for (Entry<String, Object> entry : entrySet) {
			String entryKey = entry.getKey();
			JSONObject jo = json.getJSONObject(entryKey);
			AlarmDataDto alarmDataDto = new AlarmDataDto();
			try {
				String detailId = helpDetailJson.keySet().stream()
						.filter(key -> Objects.equals(entryKey, helpDetailJson.getJSONObject(key).getString("rescueno"))).findFirst().get();
				alarmDataDto.setDetailId(detailId);
			}catch(Exception e) {
				continue;
			}
			alarmDataDto.setAlarmType(ElectromechanicalConstant.ALARM_TYPE_HELP);
			alarmDataDto.setAlarmTime(jo.getString("send_time"));
			alarmDataDto.setAlarmName(jo.getString("type"));
			alarmDataDto.setCode(entryKey);
			alarmDataDto.setHelpStatus(cache.getJsonByHashCache(ElectromechanicalConstant.CACHE_HELP_DETAILS, entry.getKey()).getString("statusname"));
			alarmDataDto.setAlarmContent(jo.getString("road_code") + jo.getString("road_name") + " "
					+ jo.getString("direction") + "  " + jo.getString("pile_no"));
			result.add(alarmDataDto);
		}
		return result;
	}

	@GetMapping("alarmDataCamera")
	@SuppressWarnings("unchecked")
	@ApiOperation("列表_路况预警摄像头列表信息")
	public JsonResult<List<CameraResultDto>> getAlarmDataListCamera() {
		JSONObject json = cache.getJsonByHash(ElectromechanicalConstant.CACHE_GD_YD);
		if (json == null || json.isEmpty()) {
			return JsonResult.ok(Collections.EMPTY_LIST);
		}
		List<Integer> states = Arrays.asList(2, 3, 4);
		Set<Entry<String, Object>> entrySet = json.entrySet();
		List<LngLatDto> points = new ArrayList<>(entrySet.size() * 2);
		for (Entry<String, Object> entry : entrySet) {
			JSONObject jo = json.getJSONObject(entry.getKey());
			Integer state = jo.getInteger("state");
			if (states.contains(state)) {
				LngLatDto startPoint = getGdLngLat(jo.getString("startPoint"));
				if (startPoint != null) {
					points.add(startPoint);
				}
				LngLatDto endPoint = getGdLngLat(jo.getString("endPoint"));
				if (endPoint == null) {
					points.add(endPoint);
				}
			}
		}
		if (points.isEmpty()) {
			return JsonResult.ok(Collections.EMPTY_LIST);
		}
		return JsonResult.ok(cameraQueryService.batch(points));
	}

	@GetMapping("helpAlarm")
	@ApiOperation("详情_求助救援位置详情")
	public JsonResult<HelpAlarmDataDto> getHelpAlarmData(@Validated HelpAlarmQueryDto dto) {
		JSONObject json = cache.getJsonByHashCache(ElectromechanicalConstant.CACHE_HELP_INFO, dto.getCode());
		if (json == null || json.isEmpty()) {
			throw new ResultDataNotFoundException();
		}
		HelpAlarmDataDto result = new HelpAlarmDataDto();
		result.setCode(dto.getCode());
		result.setLatitude(json.getString("latitude"));
		result.setLongitude(json.getString("longitude"));
		result.setOptionType(ElectromechanicalConstant.OPTION_TYPE_HELP);
		return JsonResult.ok(result);
	}

	@GetMapping("bnormalLatent")
	@ApiOperation("详情_异常隐患信息")
	public JsonResult<BnormalLatentDto> getBnormalLatentData() {
		JSONObject json = cache.getJsonByHash(ElectromechanicalConstant.CACHE_ABNORMAL_LATENT);
		BnormalLatentDto dto = new BnormalLatentDto();
		if (json == null || json.isEmpty()) {
			dto.setNoOut(toStars(BigDecimal.ZERO));
			dto.setPathAbnormal(toStars(BigDecimal.ZERO));
			dto.setSpeeding(toStars(BigDecimal.ZERO));
			dto.setTried(toStars(BigDecimal.ZERO));
		} else {
			dto.setNoOut(toStars(json.getBigDecimal("no_out")));
			dto.setPathAbnormal(toStars(json.getBigDecimal("path_abnormal")));
			dto.setSpeeding(toStars(json.getBigDecimal("speeding")));
			dto.setTried(toStars(json.getBigDecimal("tried")));
		}

		return JsonResult.ok(dto);
	}

	private String toStars(BigDecimal val) {
		return Stream.generate(() -> "*").limit(val.toString().length()).collect(Collectors.joining());
	}

	@GetMapping("getCongestionInfo")
	@ApiOperation("详情_拥堵信息详情")
	public JsonResult<List<CongestionInfoDto>> getCongestionInfo(@Validated CongestionQueryDto dto) {
//		return JsonResult.flash("查询的记录不存在");
		String code = dto.getCode();
		String alarmType = dto.getAlarmType();
		alarmType = StringUtils.isBlank(alarmType) ? "3" : alarmType;
		// 转换为前端需要的数据格式
		List<CongestionInfoDto> result;
		switch (alarmType) {
		case ElectromechanicalConstant.ALARM_TYPE_GD_YD:// 高德拥堵类型
			result = getGdAlarmTypeInfo(code);

			break;
		default:// 路段拥堵类型
			result = getAlarmWarnTypeInfo(code);

		}
		if (result.isEmpty()) {
			return JsonResult.flash("查询的记录不存在");
		}

		return JsonResult.ok(result);
	}

	/**
	 * 路段拥堵详情
	 * 
	 * @param result 结果容器
	 * @param code   拥堵编码
	 */
	@SuppressWarnings("unchecked")
	private List<CongestionInfoDto> getAlarmWarnTypeInfo(String code) {
		CongestionInfoDto info = new CongestionInfoDto();
		// 查询缓存
		JSONObject obj = cache.getJsonByHashCache(ElectromechanicalConstant.CACHE_AREA_PUB, code);
		if (obj == null) {
			return Collections.EMPTY_LIST;
		}
		List<CongestionInfoDto> result = new ArrayList<>(1);
		// 格式化数据
		info = new CongestionInfoDto();
		Integer state = obj.getInteger("state");
		Integer travelTime = obj.getInteger("travelTime");
		info.setRoadName(obj.getString("roadName"));
		info.setState(state);
		info.setStateName(state == 2 ? "缓慢" : state == 3 ? "道路拥堵" : "道路极度拥堵");
		info.setCode(code);
		info.setLength(obj.getString("length") + "米");
		info.setTravelTime((travelTime / 60) + "分钟");

		// 提取坐标
		JSONArray latlngs = obj.getJSONArray("latlons");
		List<LngLatDto> points = new ArrayList<LngLatDto>(latlngs.size());
		for (int i = 0; i < latlngs.size(); i++) {
			JSONObject latlng = latlngs.getJSONObject(i);
			points.add(new LngLatDto(latlng.getString("longitude"), latlng.getString("latitude")));
		}
		info.setPoints(points);

		// 获取摄像头集合
		info.setCameraList(cameraQueryService.batch(points));

		result.add(info);
		return result;
	}

	/**
	 * 高德拥堵详情
	 * 
	 * @param result 结果容器
	 * @param code   拥堵编码
	 */
	@SuppressWarnings({ "unchecked", "rawtypes" })
	private List<CongestionInfoDto> getGdAlarmTypeInfo(String code) {

		JSONObject obj = cache.getJsonByHashCache(ElectromechanicalConstant.CACHE_GD_YD, code);
		List emptyList = Collections.EMPTY_LIST;
		if (obj == null) {
			return emptyList;
		}
		// 提取坐标
		List<LngLatDto> points = new LinkedList();
		// 计算拥堵长度
		JSONArray stateArr = obj.getJSONArray("stateLst");
		if (stateArr == null || stateArr.isEmpty()) {
			return emptyList;
		}
		// 拥堵距离
		String distance = obj.getString("distance");
		// 拥堵趋势
		Integer trend = obj.getInteger("trend");
		// 持续拥堵时长
		String durationMin = obj.getString("durationMin");
		// 起始位置
		String startAddress = obj.getString("startAddress");
		// 终点位置
		String endAddress = obj.getString("endAddress");
		// 总体拥堵状态
		Integer state = obj.getInteger("state");
		List<CongestionInfoDto> result = new ArrayList<>(stateArr.size());
		for (int i = 0; i < stateArr.size(); i++) {
			CongestionInfoDto info = new CongestionInfoDto();
			JSONObject stateLstJson = stateArr.getJSONObject(i);
			BigDecimal length = stateLstJson.getBigDecimal("length");
			JSONArray lngLatArr = stateLstJson.getJSONArray("lonlats");
//			Integer lngLatStateStr = stateLstJson.getInteger("state");
			BigDecimal speed = stateLstJson.getBigDecimal("speed");
			info.setSpeed(speed);
			info.setDistance(distance + "米");
			info.setTrend(trend == 1 ? "拥堵" : trend == 2 ? "趋向严重" : "趋向疏通");
			info.setDurationMin(durationMin);
			info.setStartAddress(startAddress);
			info.setEndAddress(endAddress);
			List<LngLatDto> pointsByGdLngLatJsonArr = getPointsByGdLngLatJsonArr(lngLatArr);
			info.setPoints(pointsByGdLngLatJsonArr);
			info.setRoadName(obj.getString("roadName"));
//			info.setState(lngLatStateStr);
			info.setState(state);
			info.setStateName(state == 2 ? "缓行" : state == 3 ? "拥堵" : "严重拥堵");
			info.setCode(code);
			info.setLength(length.toString() + "米");
			info.setTravelTime(length.multiply(new BigDecimal(60))
					.divide(speed.multiply(new BigDecimal(1000)), 0, RoundingMode.HALF_UP).toString() + "分钟");
			points.add(pointsByGdLngLatJsonArr.get(0));
			points.add(pointsByGdLngLatJsonArr.get(pointsByGdLngLatJsonArr.size() - 1));
			result.add(info);
		}
		// 获取摄像头数据
		if(!points.isEmpty()) {
			List<CameraResultDto> batch = points.isEmpty() ? emptyList : cameraQueryService.batch(points);
			result.get(0).setCameraList(batch);
		}
		return result;
	}

	private List<LngLatDto> getPointsByGdLngLatJsonArr(JSONArray lngLatArr) {
		int size = lngLatArr.size();
		List<LngLatDto> result = new ArrayList<>(size);
		for (int i = 0; i < size; i++) {
			JSONObject jsonObject = lngLatArr.getJSONObject(i);
			result.add(new LngLatDto(jsonObject.getString("longitude"), jsonObject.getString("latitude")));
		}
		return result;
	}

	private LngLatDto getGdLngLat(String lngLatStr) {
		if (lngLatStr == null) {
			return null;
		}
		String[] split = lngLatStr.replace("POINT(", "").replace(")", "").split(" ");
		return new LngLatDto(split[0], split[1]);
	}

	@GetMapping("getCongestionList")
	@ApiOperation("列表_拥堵信息列表")
	public JsonResult<List<CongestionInfoDto>> getCongestionList() {

		List<Integer> states = Arrays.asList(2, 3, 4);

		List<CongestionInfoDto> resultList = initCongestionList(states);
		return JsonResult.ok(resultList);
	}

	@GetMapping("getGdConList")
	@ApiOperation("列表_高德交通事件列表")
	public JsonResult<List<ConGdInfoDto>> getGdConList() {
		// 查询所有缓存
		JSONObject obj = cache.getJsonByHash(ElectromechanicalConstant.CACHE_GD_CON);
		SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		List<ConGdInfoDto> result = ToList.collect(obj.keySet().stream().filter(key -> {
			String eventType = obj.getJSONObject(key).getString("eventType");
			/*
			 * return "201".equals(eventType) || "301".equals(eventType) ||
			 * "302".equals(eventType) || "303".equals(eventType) || "304".equals(eventType)
			 * || "935".equals(eventType);
			 */
			return "301".equals(eventType) || "302".equals(eventType)
					 || "303".equals(eventType) || "304".equals(eventType) || "935".equals(eventType);
		}).map(key -> {
			JSONObject jsonObject = obj.getJSONObject(key);
			ConGdInfoDto conGdInfoDto = new ConGdInfoDto();
			conGdInfoDto.setBrief(jsonObject.getString("brief"));
			conGdInfoDto.setEndTime(format.format(jsonObject.getDate("endTime")));
			conGdInfoDto.setEventDesc(jsonObject.getString("eventDesc"));
			conGdInfoDto.setLatitude(jsonObject.getString("lat"));
			conGdInfoDto.setPoints(Collections.emptyList());
			conGdInfoDto.setLongitude(jsonObject.getString("lng"));
			conGdInfoDto.setNickName(jsonObject.getString("nickName"));
			conGdInfoDto.setRoadName(jsonObject.getString("roadName"));
			conGdInfoDto.setStartTime(format.format(jsonObject.getDate("startTime")));
			String eventType = jsonObject.getString("eventType");
			conGdInfoDto.setType(eventType.startsWith("2") ? "201" : "301");
			return conGdInfoDto;
		}));
		return JsonResult.ok(result);
	}

	private List<CongestionInfoDto> initCongestionList(List<Integer> states) {
		// 查询所有缓存
		JSONObject obj = cache.getJsonByHash(ElectromechanicalConstant.CACHE_GD_YD);

		if (obj == null || obj.isEmpty()) {
			return Collections.emptyList();
		}
		Set<String> keySet = obj.keySet();
		int size = 0;
		for (String key : keySet) {
			JSONObject jo = obj.getJSONObject(key);
			JSONArray jsonArray = jo.getJSONArray("stateLst");
			size += jsonArray.size();
		}
		List<CongestionInfoDto> resultList = new ArrayList<>(size);
		for (String key : keySet) {
			JSONObject jo = obj.getJSONObject(key);
			Integer state = jo.getInteger("state");
			if (!states.contains(state)) {
				continue;
			}
			// 计算拥堵长度
			JSONArray stateArr = jo.getJSONArray("stateLst");
			// 拥堵距离
			String distance = jo.getString("distance");
			// 拥堵趋势
			Integer trend = jo.getInteger("trend");
			// 持续拥堵时长
			String durationMin = jo.getString("durationMin");
			// 起始位置
			String startAddress = jo.getString("startAddress");
			// 终点位置
			String endAddress = jo.getString("endAddress");
			// 总体道路拥堵状态
			if (stateArr != null && !stateArr.isEmpty()) {
				for (int i = 0; i < stateArr.size(); i++) {
					CongestionInfoDto info = new CongestionInfoDto();
					JSONObject stateLstJson = stateArr.getJSONObject(i);
					BigDecimal length = stateLstJson.getBigDecimal("length");
					JSONArray lngLatArr = stateLstJson.getJSONArray("lonlats");
					BigDecimal speed = stateLstJson.getBigDecimal("speed");
					Integer arrState = stateLstJson.getInteger("state");
					info.setSpeed(speed);
					info.setDistance(distance + "米");
					info.setTrend(trend == 1 ? "拥堵" : trend == 2 ? "趋向严重" : "趋向疏通");
					info.setDurationMin(durationMin);
					info.setStartAddress(startAddress);
					info.setEndAddress(endAddress);
					info.setPoints(getPointsByGdLngLatJsonArr(lngLatArr));
					info.setRoadName(jo.getString("roadName"));
					info.setState(arrState);
					info.setStateName(state == 2 ? "缓慢" : state == 3 ? "道路拥堵" : "道路极度拥堵");
					info.setCode(key);
					info.setLength(length.toString() + "米");
					info.setTravelTime(length.multiply(new BigDecimal(60))
							.divide(speed.multiply(new BigDecimal(1000)), 0, RoundingMode.HALF_UP).toString() + "分钟");
					// 获取摄像头集合
					info.setCameraList(Collections.emptyList());
					resultList.add(info);
				}
			}
		}
		return resultList;
	}

	@GetMapping("getCongestionListCamera")
	@ApiOperation("列表_拥堵摄像头信息列表")
	public JsonResult<List<CameraResultDto>> getCongestionListCamera() {
		JSONObject obj = cache.getJsonByHash(ElectromechanicalConstant.CACHE_GD_YD);
		if (obj == null || obj.isEmpty()) {
			return JsonResult.ok(Collections.emptyList());
		}
		List<Integer> states = Arrays.asList(2, 3, 4);
		Set<Entry<String, Object>> entrySet = obj.entrySet();
		List<LngLatDto> points = new LinkedList<>();
		for (Entry<String, Object> entry : entrySet) {
			JSONObject jo = obj.getJSONObject(entry.getKey());
			Integer state = jo.getInteger("state");
			if(!states.contains(state)) {
				continue;
			}
			JSONArray jsonArray = jo.getJSONArray("stateLst");
			if(jsonArray == null || jsonArray.isEmpty()) {
				continue;
			}
			for(int i = 0 ; i < jsonArray.size() ; i++){
				JSONObject jsonObject = jsonArray.getJSONObject(i);
				JSONArray stateArr = jsonObject.getJSONArray("lonlats");
				if(stateArr == null || stateArr.isEmpty()) {
					continue;
				}
				JSONObject first = stateArr.getJSONObject(0);
				JSONObject last = stateArr.getJSONObject(stateArr.size() - 1);
				points.add(new LngLatDto(first.getString("longitude"), first.getString("latitude")));
				points.add(new LngLatDto(last.getString("longitude"), last.getString("latitude")));
			}
		}
		if (points.isEmpty()) {
			return JsonResult.ok(Collections.emptyList());
		}
		List<CameraResultDto> batch = cameraQueryService.batch(points);
		return JsonResult.ok(batch);
	}

}
