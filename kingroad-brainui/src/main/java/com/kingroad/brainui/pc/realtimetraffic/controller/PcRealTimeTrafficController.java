package com.kingroad.brainui.pc.realtimetraffic.controller;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.api.dto.LatLngDto;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.exception.ResultDataNotFoundException;
import com.kingroad.brainui.pc.cacheentity.business.CacheRescueCar;
import com.kingroad.brainui.pc.cacheentity.business.CacheRescueDetail;
import com.kingroad.brainui.pc.cacheentity.business.inside.DetailDto;
import com.kingroad.brainui.pc.cacheentity.business.inside.SafPointDto;
import com.kingroad.brainui.pc.cacheentity.section.LocationPlatformCache;
import com.kingroad.brainui.pc.cacheentity.toll.CacheTollInfo;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.pc.realtimetraffic.dto.*;
import com.kingroad.brainui.pc.tollage.controller.ScreenTollController;
import com.kingroad.brainui.pc.tollage.dto.TollScreenInfoDto;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import com.kingroad.brainui.utils.GPSUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import shz.ToList;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * @author jkp
 */
@Slf4j
@Api(tags = "实时路况")
@RestController
@RequestMapping("pc/realTimeTraffic")
public class PcRealTimeTrafficController {

    @Resource
	private CacheUtil cache;

    @Resource
	private ScreenTollController screenTollController;

    @Resource
	private PermissionService permissionService;

	@GetMapping("realTimeTiafficStatic")
	@ApiOperation("详情_实时路况数量信息详情")
	public JsonResult<RealTimeTrafficStaticDto> getRealTimeTiafficStatic(@Validated TrafficControlTypeQueryDto dto) {

		/* 交通管制列表 */
		JSONObject gdConJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_GD_CON);
		List<ConGdInfoDto> trafficControlList;
		trafficControlList = getTrafficControlNumNew(Arrays.asList("1", "2", "3", "4", "5", "6"), gdConJson);

		/* 拥堵路段 */
		List<CongestionInfoDto> roadCongestionList = null;
		List<AlarmDataDto> roadCongestingAlarmList = null;
		if ("1".equals(dto.getDataFrom())) {
			JSONObject gdYdJson = this.cache.getJsonByHash(ElectromechanicalConstant.CACHE_GD_YD);
			/* 高德-拥堵路段路线列表 */
			roadCongestionList = getRoadCongestionNum(gdYdJson);

			/* 高德-拥堵路段信息列表 */
			roadCongestingAlarmList = getRoadCongestionAlarmList(gdYdJson);
		} else {
			JSONObject bdYdJson = this.cache.getJsonByHash(ElectromechanicalConstant.CACHE_SECTION_CONGESTION);
			/* 百度-拥堵路段路线列表(经纬度画线点) */
			roadCongestionList = getBdRoadCongestionNumNew(bdYdJson);

			/* 百度-拥堵路段信息列表 */
			roadCongestingAlarmList = getBdRoadCongestionAlarmListNew(bdYdJson);
		}

		/* 拥堵收费站列表 */
		List<TrafficRoadTollDto> tollStationsCongestionList = getBdTollStationsCongestionNum();

		/* 定位车辆列表 */
		List<LocationPlatformCache> positionCarList = new ArrayList<>();

		RealTimeTrafficStaticDto result = new RealTimeTrafficStaticDto();
		if (dto.getType().contains("7")) {
			positionCarList = positionCarList();
			result.setPositionCarList(positionCarList);
			result.setPositionCarNum(positionCarList.size());
		} else {
			result.setPositionCarList(positionCarList);
			result.setPositionCarNum(0);
		}

		/* 返回结果集 */
		result.setRoadCongestionList(roadCongestionList);
		result.setRoadCongestionNum(roadCongestingAlarmList.size());
		result.setRoadCongestingAlarmList(roadCongestingAlarmList);
		result.setTollStationsCongestionList(tollStationsCongestionList);
		result.setTollStationsCongestionNum(tollStationsCongestionList.size());
		initTrafficData(result, trafficControlList, dto.getType());

		/* 事故 故障 */
		List<ConGdInfoDto> sgList = getSgGzlist();
		result.setTrafficControlList(sgList);
		result.setTrafficControlNum(sgList.size());

		return JsonResult.ok(result);
	}

	@Deprecated
	@GetMapping("getTrafficInfo")
	@ApiOperation("获取事故故障详情，包含救援车（已废弃）")
	public JsonResult<RescueInfoDto> getTrafficInfo(@Validated TrafficInfo dto) {
		RescueInfoDto result = new RescueInfoDto();
		/* 事故故障点信息 */
		CacheRescueDetail cache = RedisCacheConvertUtils.getCache(CacheRescueDetail.class);
		List<SafPointDto> accidentPoint = cache.getAccidentPoint();
		List<SafPointDto> troublePoint = cache.getTroublePoint();
		accidentPoint.addAll(troublePoint);
		List<SafPointDto> collect = accidentPoint.stream()
				.filter(acc -> acc.getDetail().getRescueno().equals(dto.getCode())).collect(Collectors.toList());
		if (collect.isEmpty()) {
			throw new ResultDataNotFoundException();
		}
		DetailDto detail = collect.get(0).getDetail();
		detail.setLongitude(collect.get(0).getLongitude());
		detail.setLatitude(collect.get(0).getLatitude());
		/* 救援车信息 */
		Map<String, CacheRescueCar> cacheToMap = RedisCacheConvertUtils.getCacheToMap(CacheRescueCar.class);
		List<CacheRescueCar> collect1 = cacheToMap.values().stream()
				.filter(car -> detail.getRescueno().equals(car.getRescueno())).collect(Collectors.toList());
		/* result */
		result.setMobile(detail.getMobile());
		result.setDispatchid(detail.getDispatchid());
		result.setDispatchmembernames(detail.getDispatchmembernames());
		result.setDispatchvehiclename(detail.getDispatchvehiclename());
		result.setLatitude(detail.getLatitude());
		result.setLongitude(detail.getLongitude());
		result.setRescueno(detail.getRescueno());
		result.setScheduletime(detail.getCreated());
		result.setStatusname(detail.getStatusname());
		result.setName(detail.getRescueType());
		result.setNickName("江西交投集团");
		/* result.setTrack(); */
		result.setLocation(detail.getRoadcode() + detail.getRoadname() + detail.getDirection() + "K"
				+ detail.getMiles().replace(".", "+"));
		if (!collect1.isEmpty()) {
			CacheRescueCar cacheRescueCar = collect1.get(0);
			result.setStartLat(cacheRescueCar.getLatitude());
			result.setStartLon(cacheRescueCar.getLongitude());
			result.setAngle(cacheRescueCar.getAngle());
			result.setDispatchvehiclename(detail.getDispatchvehiclename());
		}
		return JsonResult.ok(result);
	}

	/**
	 * 事故故障列表
	 *
	 * @return list
	 */
	private List<ConGdInfoDto> getSgGzlist() {
		List<ConGdInfoDto> list = new ArrayList<>();
		CacheRescueDetail cache = RedisCacheConvertUtils.getCache(CacheRescueDetail.class);
		List<SafPointDto> accidentPoint = cache.getAccidentPoint();
		List<SafPointDto> troublePoint = cache.getTroublePoint();
		accidentPoint.addAll(troublePoint);
		List<SafPointDto> collect;
        collect = accidentPoint.stream()
                .filter(dto -> dto.getLatitude() != null && !"结束".equals(dto.getDetail().getDispatch_statusname()))
                .collect(Collectors.toList());
		if (!collect.isEmpty()) {
			for (SafPointDto dto : collect) {
				DetailDto detail = dto.getDetail();
				ConGdInfoDto result = new ConGdInfoDto();
				result.setCategory("5");
				result.setType("1");
				result.setLongitude(dto.getLongitude());
				result.setLatitude(dto.getLatitude());
				result.setStatus(detail.getStatusname());
				result.setRoadName(detail.getRoadname());
				result.setStartTime(detail.getCreated());
				result.setName(detail.getRescueType());
				result.setNickName("江西交投集团");
				result.setCode(detail.getRescueno());
				try {
					String desc = detail.getRoadcode() + detail.getRoadname() + " " + detail.getDirection() + " "
							+ "K" + detail.getMiles().replace(".","+");
					result.setEventDesc(desc);
				} catch (Exception e) {
					log.error("事故描述生成错误：", e);
				}
				list.add(result);
			}
		}
		return list;
	}

	/**
	 * 定位车辆列表
	 *
	 * @return list
	 */
	private List<LocationPlatformCache> positionCarList() {
		Map<String, LocationPlatformCache> cacheToMap = RedisCacheConvertUtils
				.getCacheToMap(LocationPlatformCache.class);
		List<LocationPlatformCache> result = new ArrayList<>();
		for (String key : cacheToMap.keySet()) {
			LocationPlatformCache equipmentDto = cacheToMap.get(key);
			if (equipmentDto.getLat() != 0 && equipmentDto.getLng() != 0) {
				double[] now = GPSUtil.gcj02_To_Gps84(equipmentDto.getLat(), equipmentDto.getLng());
				equipmentDto.setLatitude(String.valueOf(now[0]));
				equipmentDto.setLongitude(String.valueOf(now[1]));
				if (equipmentDto.getOldLat() != 0 && equipmentDto.getOldLng() != 0) {
					double[] old = GPSUtil.gcj02_To_Gps84(equipmentDto.getOldLat(), equipmentDto.getOldLng());
					double angle = getAngle(old[1], old[0], now[1], now[0]);
					equipmentDto.setAngle(angle);
				} else {
					equipmentDto.setAngle(0.00);
				}
			}
			equipmentDto.setType("7");
			result.add(equipmentDto);
		}
		return result;
	}

	/**
	 * 根据两点经纬度求方位角
	 *
	 * @return double
	 */
	public static double getAngle(double oldLng, double oldLat, double nowLng, double nowLat) {
		double dRotateAngle = Math.atan2(Math.abs(oldLng - nowLng), Math.abs(oldLat - nowLat));
		if (nowLng >= oldLng) {
			if (nowLat < oldLat) {
				dRotateAngle = Math.PI - dRotateAngle;
			}
		} else {
			if (nowLat >= oldLat) {
				dRotateAngle = 2 * Math.PI - dRotateAngle;
			} else {
				dRotateAngle = Math.PI + dRotateAngle;
			}
		}
		dRotateAngle = dRotateAngle * 180 / Math.PI;
		BigDecimal b = new BigDecimal(dRotateAngle);
        return b.setScale(2, RoundingMode.HALF_UP).doubleValue();
	}

	/**
	 * 获取高德路段拥堵信息列表
	 *
	 * @param gdYdJson json
	 * @return list
	 */
	private List<AlarmDataDto> getRoadCongestionAlarmList(JSONObject gdYdJson) {
		if (gdYdJson == null || gdYdJson.isEmpty()) {
			log.debug("CACHE_GD_YD 缓存为空!");
			return Collections.emptyList();
		}
		List<Integer> states = Arrays.asList(2, 3, 4);
		List<AlarmDataDto> collect = ToList.collect(gdYdJson.keySet().stream()
				.filter(key -> null != gdYdJson.getJSONObject(key) && states.contains(gdYdJson.getJSONObject(key).getInteger("state"))).map(key -> {
					JSONObject jsonObject = gdYdJson.getJSONObject(key);
					// 筛选拥堵的数据
					Integer state = jsonObject.getInteger("state");
					// 拥堵长度
					Integer distance = jsonObject.getInteger("congestLength");
					// 拥堵趋势
					Integer trend = jsonObject.getInteger("trend");
					String trendStr = trend == 1 ? "拥堵" : trend == 2 ? "趋向严重" : "趋向疏通";
					// 格式化数据
					AlarmDataDto alarmDataDto = new AlarmDataDto();
					alarmDataDto.setAlarmType(ElectromechanicalConstant.ALARM_TYPE_GD_YD);
					alarmDataDto.setAlarmName(state == 2 ? "缓行" : state == 3 ? "拥堵" : "严重拥堵");
					alarmDataDto.setCode(key);
					String content = jsonObject.getString("roadName") + "  拥堵长度:" + distance.toString() + "米  拥堵趋势:"
							+ trendStr;
					alarmDataDto.setAlarmContent(content);
					alarmDataDto.setCategory(ElectromechanicalConstant.ALARM_TYPE_GD_YD);
					alarmDataDto.setName(alarmDataDto.getAlarmName());
					alarmDataDto.setStartTime("");
					alarmDataDto.setRoadName(jsonObject.getString("roadName"));
					alarmDataDto.setStartAddress(jsonObject.getString("startAddress"));
					alarmDataDto.setEndAddress(jsonObject.getString("endAddress"));
					alarmDataDto.setDistance(distance.toString());
					alarmDataDto.setTrend(trendStr);
					alarmDataDto.setDurationMin(jsonObject.getString("durationMin"));
					alarmDataDto.setStateName(state == 2 ? "缓行" : state == 3 ? "拥堵" : "严重拥堵");
					alarmDataDto.setSpeed(jsonObject.getBigDecimal("speed"));
					switch (state) {
					case 4:
						alarmDataDto.setType("204");
						break;
					case 3:
						alarmDataDto.setType("203");
						break;
					default:
						alarmDataDto.setType("202");
					}
					alarmDataDto.setEventDesc(alarmDataDto.getAlarmContent());
					return alarmDataDto;
				}).sorted((o1, o2) -> o2.getType().compareTo(o1.getType())));
		return collect;
	}

	/**
	 * 获取高德路段拥堵线路列表
	 *
	 * @return list
	 */
	private List<CongestionInfoDto> getRoadCongestionNum(JSONObject gdYdJson) {

		if (gdYdJson == null || gdYdJson.isEmpty()) {
			log.debug("CACHE_GD_YD 缓存为空!");
			return Collections.emptyList();
		}
		List<Integer> states = Arrays.asList(2, 3, 4);
		List<CongestionInfoDto> result = new LinkedList<>();
		for (String key : gdYdJson.keySet()) {
			JSONObject jsonObject = gdYdJson.getJSONObject(key);
			Integer state = jsonObject.getInteger("state");
			if (!states.contains(state)) {
				continue;
			}
			// 计算拥堵长度
			JSONArray stateArr = jsonObject.getJSONArray("stateLst");
			// 拥堵距离
			String distance = jsonObject.getString("congestLength");
			// 拥堵趋势
			Integer trend = jsonObject.getInteger("trend");
			// 持续拥堵时长
			String durationMin = jsonObject.getString("durationMin");
			// 起始位置
			String startAddress = jsonObject.getString("startAddress");
			// 终点位置
			String endAddress = jsonObject.getString("endAddress");
			// 总体道路拥堵状态
			if (stateArr != null && !stateArr.isEmpty()) {
				for (int i = 0; i < stateArr.size(); i++) {
					JSONObject stateLstJson = stateArr.getJSONObject(i);
					BigDecimal length = stateLstJson.getBigDecimal("length");
					JSONArray lngLatArr = stateLstJson.getJSONArray("lonlats");

					String content = jsonObject.getString("roadName") + "  拥堵长度:" + distance + "米  拥堵趋势:"
							+ (trend == 1 ? "拥堵" : trend == 2 ? "趋向严重" : "趋向疏通");
					CongestionInfoDto info = new CongestionInfoDto();
					info.setSpeed(jsonObject.getBigDecimal("speed"));
					info.setDistance(distance + "米");
					info.setTrend(trend == 1 ? "拥堵" : trend == 2 ? "趋向严重" : "趋向疏通");
					info.setDurationMin(durationMin);
					info.setStartAddress(startAddress);
					info.setEndAddress(endAddress);
					info.setPoints(getPointsByGdLngLatJsonArr(lngLatArr));
					info.setRoadName(jsonObject.getString("roadName"));
					info.setState(state);
					info.setType(state.toString());
					info.setStateName(state == 2 ? "缓行" : state == 3 ? "拥堵" : "严重拥堵");
					info.setName(info.getStateName());
					info.setCode(key);
					info.setLength(length.toString() + "米");
					info.setTravelTime(length.multiply(new BigDecimal(60))
							.divide(info.getSpeed().multiply(new BigDecimal(1000)), 0, RoundingMode.HALF_UP)
							+ "分钟");
					// 获取摄像头集合
					info.setCameraList(Collections.emptyList());
					info.setCategory(ElectromechanicalConstant.ALARM_TYPE_GD_YD);
					info.setContent(content);
					info.setEventDesc(content);
					info.setStartTime("");
					result.add(info);
				}
			}
		}
		if (!result.isEmpty()) {
			CongestionInfoDto dto = result.get(0);
			List<LngLatDto> points = dto.getPoints();
			if (points != null && !points.isEmpty()) {
				LngLatDto lngLatDto = points.get(0);
				dto.setLatitude(lngLatDto.getLatitude());
				dto.setLongitude(lngLatDto.getLongitude());
			}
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

	private List<ConGdInfoDto> getTrafficControlNumNew(List<String> type, JSONObject gdConJson) {
		if (gdConJson == null) {
			return Collections.emptyList();
		}
		SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		List<ConGdInfoDto> result = gdConJson.keySet().stream()
				.filter(key -> isTrafficControlNew(gdConJson.getJSONObject(key).getString("eventType"), type))
				.map(key -> {
					JSONObject jsonObject = gdConJson.getJSONObject(key);
					String eventType = jsonObject.getString("eventType");
					ConGdInfoDto dto = new ConGdInfoDto();
					dto.setCode(key);
					dto.setName(getTrafficName(eventType));
					dto.setBrief(jsonObject.getString("brief"));
					dto.setEndTime(format.format(jsonObject.getDate("endTime")));
					dto.setEventDesc(jsonObject.getString("eventDesc"));
					dto.setLatitude(jsonObject.getString("lat"));
					dto.setLongitude(jsonObject.getString("lng"));
					dto.setNickName(jsonObject.getString("nickName"));
					dto.setRoadName(jsonObject.getString("roadName"));
					dto.setStartTime(format.format(jsonObject.getDate("startTime")));
					dto.setType(getDetailType(eventType));
					dto.setCategory(ElectromechanicalConstant.ALARM_TYPE_TRAFFIC);
					dto.setPoints(createGdConLine(jsonObject.getJSONArray("lineMaps")));
					return dto;
				}).sorted((o1, o2) -> o2.getStartTime().compareTo(o1.getStartTime())).collect(Collectors.toList());
		if (type.contains("1")) {
			// 高投故障数据
			List<ConGdInfoDto> collect = getConGdInfoDto();
			if (!collect.isEmpty()) {
				result.addAll(collect);
			}
		}
		return result;
	}

	private List<ConGdInfoDto> getConGdInfoDto() {
		JSONObject helpJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_HELP_INFO);
		JSONObject helpDetailJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_OTHERS_HITCH_LST);
		if (helpJson == null) {
			return Collections.emptyList();
		} else {
			Set<String> keySet = helpJson.keySet();
			return helpDetailJson.keySet().stream()
					.filter(key -> keySet.contains(helpDetailJson.getJSONObject(key).getString("rescueno")))
					.map(key -> {
						JSONObject jsonObject = helpDetailJson.getJSONObject(key);
						ConGdInfoDto dto = new ConGdInfoDto();
						dto.setCode(key);
						dto.setName("事故");
						dto.setBrief("前方道路有故障车");
						dto.setLatitude(jsonObject.getString("latitude"));
						dto.setLongitude(jsonObject.getString("longitude"));
						dto.setNickName("江西交投集团");
						dto.setRoadName(jsonObject.getString("location"));
						dto.setStartTime(jsonObject.getString("created"));
						dto.setStatus(jsonObject.getString("statusname"));
						dto.setType("1");
						dto.setCategory(ElectromechanicalConstant.ALARM_TYPE_TRAFFIC);
						// 事件描述：
//						dto.getEventDesc()
						return dto;
					}).collect(Collectors.toList());
		}
	}

	/**
	 * 创建高德交通事件路线
	 * if(eventType.equals("1")) { //采用交投的事故参数 // get }else { }
	 * @param jsonArray json
	 * @return list
	 */
	private List<LatLngDto> createGdConLine(JSONArray jsonArray) {
		if (jsonArray == null || jsonArray.isEmpty()) {
            return Collections.emptyList();
        }
		int size = jsonArray.size();
		List<LatLngDto> result = new ArrayList<>(size);
		for (int i = 0; i < size; i++) {
			JSONObject jsonObject = jsonArray.getJSONObject(i);
			LatLngDto latLngDto = new LatLngDto();
			latLngDto.setLatitude(jsonObject.getString("latitude"));
			latLngDto.setLongitude(jsonObject.getString("longitude"));
			result.add(latLngDto);
		}
		return result;
	}

	/**
	 * 获取交通类型详情描述
	 *
	 * @param eventType 事件类型
	 * @return str
	 */
	private String getTrafficName(String eventType) {
		int i = Integer.parseInt(eventType);
		if (isFault(i)) {
            return "事故";
        }
		if (isCon(i)) {
            return "施工";
        }
		if (isNote(i)) {
            return "公告";
        }
		if (isBadWeater(i)) {
            return "恶劣天气";
        }
		if (isSlipperyRoad(i)) {
            return "路面湿滑";
        }
		if (isControl(i)) {
            return "封路";
        }
		return null;
	}

	private void initTrafficData(RealTimeTrafficStaticDto result, List<ConGdInfoDto> trafficControl, String type) {
		List<ConGdInfoDto> faults = trafficControl.stream().filter(e -> "1".contentEquals(e.getType()))
				.collect(Collectors.toList());
		List<ConGdInfoDto> cons = trafficControl.stream().filter(e -> "2".contentEquals(e.getType()))
				.collect(Collectors.toList());
		List<ConGdInfoDto> controls = trafficControl.stream().filter(e -> "3".contentEquals(e.getType()))
				.collect(Collectors.toList());
		List<ConGdInfoDto> badWeters = trafficControl.stream().filter(e -> "4".contentEquals(e.getType()))
				.collect(Collectors.toList());
		List<ConGdInfoDto> slippers = trafficControl.stream().filter(e -> "5".contentEquals(e.getType()))
				.collect(Collectors.toList());
		List<ConGdInfoDto> notes = trafficControl.stream().filter(e -> "6".contentEquals(e.getType()))
				.collect(Collectors.toList());
		result.setFaults(faults);
		result.setFaultNum(faults.size());
		result.setCons(cons);
		result.setConNum(cons.size());
		result.setControls(controls);
		result.setControlNum(controls.size());
		result.setBadWeters(badWeters);
		result.setBadWeterNum(badWeters.size());
		result.setSlippers(slippers);
		result.setSlipperRoadNum(slippers.size());
		result.setNotes(notes);
		result.setNoteNum(notes.size());
		List<ConGdInfoDto> collect;
		if (StringUtils.isBlank(type)) {
			collect = Collections.emptyList();
		} else {
			collect = Arrays.stream(type.split(",")).flatMap(e -> {
				switch (e) {
				case "1":
					return faults.stream();
				case "2":
					return cons.stream();
				case "3":
					return controls.stream();
				case "4":
					return badWeters.stream();
				case "5":
					return slippers.stream();
				default:
					return notes.stream();
				}
			}).collect(Collectors.toList());
		}
		result.setTrafficControlList(collect);
	}

	/**
	 * 获取交通类型详情
	 *
	 * @param eventType 事件类型
	 * @return str
	 */
	private String getDetailType(String eventType) {
		int i = Integer.parseInt(eventType);
		if (isFault(i)) {
            return "1";
        }
		if (isCon(i)) {
            return "2";
        }
		if (isNote(i)) {
            return "6";
        }
		if (isBadWeater(i)) {
            return "4";
        }
		if (isSlipperyRoad(i)) {
            return "5";
        }
		if (isControl(i)) {
            return "3";
        }
		return null;
	}

	private boolean isTrafficControlNew(String eventType, List<String> type) {
		if (StringUtils.isBlank(eventType)) {
            return false;
        }
		try {
			String detailType = getDetailType(eventType);
			return type.contains(detailType) && !"1".equals(detailType);
		} catch (Exception e) {
			return false;
		}
	}

	/**
	 * 判断公告
	 *
	 * @param i int
	 * @return boolean
	 */
	private boolean isNote(int i) {
		return 901 <= i && i <= 907;
	}

	/**
	 * 判断路面湿滑
	 *
	 * @param i int
	 * @return boolean
	 */
	private boolean isSlipperyRoad(int i) {
		return 501 <= i && i <= 512;
	}

	/**
	 * 判断恶劣天气
	 *
	 * @param i int
	 * @return boolean
	 */
	private boolean isBadWeater(int i) {
		return 401 <= i && i <= 421;
	}

	/**
	 * 判断管制
	 *
	 * @param i int
	 * @return boolean
	 */
	private boolean isControl(int i) {
		return (301 <= i && i <= 315) || (504302 <= i && i <= 601302);
	}

	/**
	 * 判断施工
	 *
	 * @param i int
	 * @return boolean
	 */
	private boolean isCon(int i) {
		return 201 <= i && i <= 203;
	}

	/**
	 * 判断事故
	 *
	 * @param i int
	 * @return boolean
	 */
	private boolean isFault(int i) {
		return 101 <= i && i <= 103;
	}

	/**
	 * 获取百度路段拥堵线路列表
	 *
	 * @return list
	 */
	private List<CongestionInfoDto> getBdRoadCongestionNumNew(JSONObject bdYdJson) {
		//获取用户权限
		PermissionDto permissionInfo = permissionService.getPermissionInfo();
		String orgLevel = permissionInfo.getOrgLevel();
		List<String> sectionCodes = Arrays.asList(permissionInfo.getSectionCode().split(","));

		if (bdYdJson == null || bdYdJson.isEmpty()) {
			log.debug("CACHE_SECTION_CONGESTION 缓存为空!");
			return Collections.emptyList();
		}
		List<CongestionInfoDto> result = new LinkedList<>();
		for (String key : bdYdJson.keySet()) {
			JSONObject jsonObject = bdYdJson.getJSONObject(key);
			if(null != jsonObject) {
				//根据sectionCode过滤
				if(orgLevel.equals(ElectromechanicalConstantPC.PERMISSION_GLZX) && !sectionCodes.contains(jsonObject.getString("sectionCode"))){
					continue;
				}

				Object[] lonlats = (Object[]) jsonObject.get("lonlats");
				if(null != lonlats)
				{
					String[] strLonlats = (String[]) lonlats;
					String[] split;

                    for (String strLonlat : strLonlats) {
                        String state = jsonObject.getString("state");
                        if ("1".equals(state)) {
                            continue;
                        }
                        split = strLonlat.split(";");
                        List<String> lonlatList = Arrays.asList(split);
                        CongestionInfoDto info = new CongestionInfoDto();

                        info.setType(state);
                        info.setState(Integer.valueOf(state));
                        info.setStateName("2".equals(state) ? "缓行" : "3".equals(state) ? "拥堵" : "严重拥堵");
                        info.setStartAddress(jsonObject.getString("startAddress"));
                        info.setEndAddress(jsonObject.getString("endAddress"));

                        info.setDistance(jsonObject.getString("congestLength"));
                        info.setSpeed(new BigDecimal(jsonObject.getString("speed")));
                        info.setDurationMin(jsonObject.getString("congestDuration"));
                        String trend = jsonObject.getString("trend");
                        String trendStr = "1".equals(trend) ? "拥堵" : "2".equals(trend) ? "趋向严重" : "趋向疏通";

                        info.setTrend(trendStr);
                        info.setRoadName(jsonObject.getString("roadName"));
                        info.setCode(key);
                        if (!lonlatList.isEmpty()) {
                            List<LngLatDto> lngLatDtos = new ArrayList<>();
                            for (String lngLatStr : lonlatList) {
                                if (StrUtil.isNotEmpty(lngLatStr) && lngLatStr.contains(",")) {
                                    String[] lngLatArray = lngLatStr.split(",");
                                    if (lngLatArray.length == 2) {
                                        LngLatDto dto = new LngLatDto();
                                        dto.setLongitude(lngLatArray[0]);
                                        dto.setLatitude(lngLatArray[1]);
                                        lngLatDtos.add(dto);
                                    }
                                }
                            }
                            info.setPoints(lngLatDtos);
                        }
                        // 获取摄像头集合
                        info.setCameraList(Collections.emptyList());
                        info.setCategory(ElectromechanicalConstant.ALARM_TYPE_BD_YD);

                        info.setFillStatus(jsonObject.getString("fillStatus"));
                        info.setIsAccurate(jsonObject.getString("isAccurate"));
                        info.setReasonType(jsonObject.getString("reasonType"));
                        info.setReason(jsonObject.getString("reason"));
                        info.setUpdateTime(jsonObject.getDate("updateTime"));
                        result.add(info);
                    }
				}
			}
		}
		return result;
	}

	/**
	 * 获取百度路段拥堵线路列表
	 *
	 * @return list
	 */
	private List<CongestionInfoDto> getBdRoadCongestionNum(JSONObject bdYdJson) {

		if (bdYdJson == null) {
			return Collections.emptyList();
		}
		List<CongestionInfoDto> result = new LinkedList<>();
		for (String key : bdYdJson.keySet()) {
			JSONObject jsonObject = bdYdJson.getJSONObject(key);
			double congestIndex = Double.parseDouble(jsonObject.getString("congestIndex"));
			/* 拥堵指数小于1.5畅通 */
			if (congestIndex < 1.5D) {
				continue;
			}
			JSONObject linkStatesArr = jsonObject.getJSONObject("linkStates");
			if (linkStatesArr != null && !linkStatesArr.isEmpty())
            {
                int total = 4;
				for (int i = 1; i <= total; i++)
                {
					String string = linkStatesArr.getString(String.valueOf(i));
					if (StringUtils.isNotEmpty(string)) {
						String[] split = string.split(";");
                        for (String s : split) {
                            CongestionInfoDto info = new CongestionInfoDto();
                            List<LngLatDto> list = new LinkedList<>();
                            String[] split1 = s.split(",");
                            for (int k = 0; k < split1.length; k += 2) {
                                LngLatDto lngLatDto = new LngLatDto();
                                double[] doubles = GPSUtil.bd09_To_gps84(Double.parseDouble(split1[k + 1]),
                                        Double.parseDouble(split1[k]));
                                lngLatDto.setLatitude(String.valueOf(doubles[0]));
                                lngLatDto.setLongitude(String.valueOf(doubles[1]));
                                list.add(lngLatDto);
                            }
                            String stateName;
                            if (congestIndex < 2D) {
                                stateName = "缓行";
                                info.setType("2");
                                info.setState(2);
                            } else if (congestIndex < 3D) {
                                stateName = "拥堵";
                                info.setType("3");
                                info.setState(3);
                            } else {
                                stateName = "严重拥堵";
                                info.setType("4");
                                info.setState(4);
                            }
                            info.setStateName(stateName);
                            info.setStartAddress(getAddress(jsonObject.getString("semantic")));
                            info.setEndAddress(getAddress(jsonObject.getString("congestTailDesc")));

                            info.setDistance(jsonObject.getString("congestLength"));
                            info.setSpeed(new BigDecimal(jsonObject.getString("speed")));
                            info.setDurationMin(jsonObject.getString("congestDuration"));
                            info.setTrend(jsonObject.getString("extraEventStatus"));
                            info.setRoadName(jsonObject.getString("roadName"));
                            info.setCode(key);
                            info.setPoints(list);
                            // 获取摄像头集合
                            info.setCameraList(Collections.emptyList());
                            info.setCategory(ElectromechanicalConstant.ALARM_TYPE_BD_YD);
                            result.add(info);
                        }
					}
				}
			}
		}
		return result;
	}

	private List<AlarmDataDto> getBdRoadCongestionAlarmListNew(JSONObject bdYdJson) {
		//获取用户权限
		PermissionDto permissionInfo = permissionService.getPermissionInfo();
		String orgLevel = permissionInfo.getOrgLevel();
		String[] split = permissionInfo.getSectionCode().split(",");
		List<String> sectionCodes = Arrays.asList(split);

		if (bdYdJson == null || bdYdJson.isEmpty()) {
			log.debug("CACHE_SECTION_CONGESTION 缓存为空!");
			return Collections.emptyList();
		}
		List<AlarmDataDto> collect =
				ToList.collect(bdYdJson.keySet().stream().filter(key -> null != bdYdJson.getJSONObject(key))
					.filter(key -> {
						JSONObject jsonObject = bdYdJson.getJSONObject(key);
						String sectionCode = jsonObject.getString("sectionCode");
						return !orgLevel.equals(ElectromechanicalConstantPC.PERMISSION_GLZX) || sectionCodes.contains(sectionCode);
					})
					.filter(key -> {
						JSONObject jsonObject = bdYdJson.getJSONObject(key);
						String state = jsonObject.getString("state");
						return !"1".equals(state);
					}).map(key -> {
						JSONObject jsonObject = bdYdJson.getJSONObject(key);
						// 拥堵长度单位m
						BigDecimal distance = new BigDecimal(jsonObject.getString("congestLength")).setScale(2, RoundingMode.HALF_UP);
						// 拥堵趋势,百度文档：额外状态信息 String trendStr = jsonObject.getString("extraEventStatus");
						String trend = jsonObject.getString("trend");
						String trendStr = "1".equals(trend) ? "拥堵" : "2".equals(trend)?"趋向严重":"趋向疏通";
						// 格式化数据
						AlarmDataDto alarmDataDto = new AlarmDataDto();
						alarmDataDto.setCode(key);
						alarmDataDto.setAlarmType(ElectromechanicalConstant.ALARM_TYPE_BD_YD);
						String state = jsonObject.getString("state");
						String stateName = "2".equals(state)?"缓行":"3".equals(state)?"拥堵":"严重拥堵";
						alarmDataDto.setType("20"+state);
						alarmDataDto.setAlarmName(stateName);
						String content = jsonObject.getString("roadName") + "  拥堵长度:" + distance + "米  拥堵趋势:" + trendStr;
						alarmDataDto.setAlarmContent(content);
						alarmDataDto.setCategory(ElectromechanicalConstant.ALARM_TYPE_BD_YD);
						alarmDataDto.setName(stateName);
						// 时间戳 单位秒
						String startTime = jsonObject.getString("startTime");
						alarmDataDto.setStartTime(startTime);
						alarmDataDto.setRoadName(jsonObject.getString("roadName"));
						// 起点，百度文档：拥堵事件位置语义化描述 alarmDataDto.setStartAddress(getAddress(jsonObject.getString("semantic")));
						alarmDataDto.setStartAddress(jsonObject.getString("startAddress"));
						// 终点，百度文档：拥堵末端描述 alarmDataDto.setEndAddress(getAddress(jsonObject.getString("congestTailDesc")));

						// app端描述
						DateTime parse = DateUtil.parse(startTime, "yyyy-MM-dd HH:mm:ss");
						String format = DateUtil.format(parse, "yyyy年MM月dd日 HH:mm");
						String roadCode = jsonObject.getString("roadCode");
						roadCode = roadCode==null ? "":roadCode;
						String appContent = roadCode + jsonObject.getString("roadName") + "，" + format + "开始拥堵，拥堵长度" + distance.setScale(0, RoundingMode.DOWN) + "米";

                        // app端弹窗标题
						String brief = roadCode + jsonObject.getString("roadName") + "拥堵";
						String sectionName = StrUtil.trimToEmpty(jsonObject.getString("sectionName"));
						sectionName = StringUtils.isEmpty(sectionName) ? "":"-"+sectionName;

						alarmDataDto.setEndAddress(jsonObject.getString("endAddress"));
						alarmDataDto.setDistance(distance.toString());
						alarmDataDto.setTrend(trendStr);
						alarmDataDto.setDurationMin(jsonObject.getString("congestDuration"));
						alarmDataDto.setStateName(stateName);
						alarmDataDto.setSpeed(new BigDecimal(jsonObject.getString("speed")));
						alarmDataDto.setEventDesc(content);
						alarmDataDto.setEventDescApp(appContent);
						alarmDataDto.setBrief(brief);
						alarmDataDto.setDirection(jsonObject.getString("direction"));
						alarmDataDto.setBelongSection(roadCode + jsonObject.getString("roadName") + sectionName);

						alarmDataDto.setFillStatus(jsonObject.getString("fillStatus"));
						alarmDataDto.setIsAccurate(jsonObject.getString("isAccurate"));
						alarmDataDto.setReasonType(jsonObject.getString("reasonType"));
						alarmDataDto.setReason(jsonObject.getString("reason"));
						alarmDataDto.setUpdateTime(jsonObject.getDate("updateTime"));
						return alarmDataDto;
					}));
		return collect;
	}

	/**
	 * 获取百度路段拥堵信息列表
	 *
	 * @param bdYdJson json
	 * @return list
	 */
	private List<AlarmDataDto> getBdRoadCongestionAlarmList(JSONObject bdYdJson) {
		if (bdYdJson == null) {
			return Collections.emptyList();
		}
		List<AlarmDataDto> collect = ToList.collect(bdYdJson.keySet().stream().filter(key -> {
			JSONObject jsonObject = bdYdJson.getJSONObject(key);
            double congestIndex = Double.parseDouble(jsonObject.getString("congestIndex"));
			return congestIndex >= 1.5D;
		}).map(key -> {
			JSONObject jsonObject = bdYdJson.getJSONObject(key);
			// 拥堵长度单位m
			BigDecimal distance = new BigDecimal(jsonObject.getString("congestLength")).setScale(2, RoundingMode.HALF_UP);
			// 拥堵趋势,百度文档：额外状态信息
//			String trendStr = jsonObject.getString("extraEventStatus");
			String trendStr = jsonObject.getString("trend");
			// 格式化数据
			AlarmDataDto alarmDataDto = new AlarmDataDto();
			alarmDataDto.setCode(key);
			alarmDataDto.setAlarmType(ElectromechanicalConstant.ALARM_TYPE_BD_YD);
			double congestIndex = Double.parseDouble(jsonObject.getString("congestIndex"));
			String stateName;
			if (congestIndex < 2) {
				stateName = "缓行";
				alarmDataDto.setType("202");
			} else if (congestIndex < 3) {
				stateName = "拥堵";
				alarmDataDto.setType("203");
			} else {
				stateName = "严重拥堵";
				alarmDataDto.setType("204");
			}

			alarmDataDto.setAlarmName(stateName);
			String content = jsonObject.getString("roadName") + "  拥堵长度:" + distance + "米  拥堵趋势:" + trendStr;
			alarmDataDto.setAlarmContent(content);
			alarmDataDto.setCategory(ElectromechanicalConstant.ALARM_TYPE_BD_YD);
			alarmDataDto.setName(stateName);
			// 时间戳 单位秒
			String startTime = jsonObject.getString("startTime");
			long aLong = Long.parseLong(startTime) * 1000;
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");// 这个是你要转成后的时间的格式
			String sd = sdf.format(new Date(aLong)); // 时间戳转换成时间
			alarmDataDto.setStartTime(sd);
			alarmDataDto.setRoadName(jsonObject.getString("roadName"));
			// 起点，百度文档：拥堵事件位置语义化描述 alarmDataDto.setStartAddress(getAddress(jsonObject.getString("semantic")));
			alarmDataDto.setStartAddress("");
			// 终点，百度文档：拥堵末端描述 alarmDataDto.setEndAddress(getAddress(jsonObject.getString("congestTailDesc")));
			alarmDataDto.setEndAddress("");
			alarmDataDto.setDistance(distance.toString());
			alarmDataDto.setTrend(trendStr);
			alarmDataDto.setDurationMin(jsonObject.getString("congestDuration"));
			alarmDataDto.setStateName(stateName);
			alarmDataDto.setSpeed(new BigDecimal(jsonObject.getString("speed")));
			alarmDataDto.setEventDesc(content);
			return alarmDataDto;
		}));
		return collect;
	}

	/**
	 * 获取百度拥堵收费站列表
	 *
	 * @return list
	 */
	private List<TrafficRoadTollDto> getBdTollStationsCongestionNum() {
		PermissionDto permissionInfo = permissionService.getPermissionInfo();
		List<String> sectionCodes = Arrays.asList(permissionInfo.getSectionCode().split(","));

		List<TollScreenInfoDto> tollList = screenTollController.selectScreenTollData("").getData().getTollList();
		List<TollScreenInfoDto> collect = new ArrayList<>();
		if(CollectionUtil.isNotEmpty(tollList))
		{
			collect = tollList.stream().filter(e -> !"1".equals(e.getYdType())).collect(Collectors.toList());
		}else {
			log.debug("TollScreenDataDto List为空!");
		}

		JSONObject tollCacheJson = cache.getJsonByHash(ElectromechanicalConstant.TOLL_CACHE);
		JSONObject bdCacheJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_TOLL_CONGESTION);
		if (bdCacheJson == null || bdCacheJson.isEmpty()) {
			log.debug("CACHE_TOLL_CONGESTION 缓存为空!");
			return Collections.emptyList();
		}
		List<TrafficRoadTollDto> result = new ArrayList<>();
		for (String key : bdCacheJson.keySet()) {
			boolean isAuthorize = true;
			JSONObject bdJsonObject = bdCacheJson.getJSONObject(key);
			TrafficRoadTollDto dto = new TrafficRoadTollDto();
			if(tollCacheJson != null){
				for (String toll : tollCacheJson.keySet()) {
					JSONObject tollJsonObject = tollCacheJson.getJSONObject(toll);
					if (tollJsonObject != null) {
						String name = tollJsonObject.getString("tollName");
						if(name != null && name.equals(bdJsonObject.getString("tollName"))){
							//按 sectionCode过滤
							String sectionCode = tollJsonObject.getString("sectionCode");
							if(!sectionCodes.contains(sectionCode)){
								isAuthorize = false;
							}
							dto.setCode(toll);
						}
					}
				}
			}else
			{
				log.debug("TOLL_CACHE 缓存为空!");
			}
			if(bdJsonObject != null){
				dto.setStartTime(bdJsonObject.getString("startTime"));
				String trend = bdJsonObject.getString("trend");
				String trendStr = "1".equals(trend) ? "拥堵" : "2".equals(trend)?"趋向严重":"趋向疏通";
				dto.setEventDesc(bdJsonObject.getString("directionDesc") + "  拥堵长度:"
						+ bdJsonObject.getDouble("congestLength") + "米  拥堵趋势:" + trendStr);
				dto.setLenght(bdJsonObject.getBigDecimal("congestLength").setScale(0, RoundingMode.DOWN).intValue());
				dto.setName(bdJsonObject.getString("tollName"));
			}
			dto.setCategory("6"); //拥堵收费站类型:6

			if(isAuthorize){
				result.add(dto);
			}
		}
		// 设置经纬度、拥堵类型
		for (TrafficRoadTollDto dto : result) {
			for (TollScreenInfoDto baseDto : collect) {
				if(dto.getCode().equals(baseDto.getTollCode())){
					dto.setLatitude(baseDto.getLatitude());
					dto.setLongitude(baseDto.getLongitude());
					dto.setTollName(baseDto.getTollName());
					CacheTollInfo cacheTollInfo = RedisCacheConvertUtils.getCacheByKey(dto.getCode(), CacheTollInfo.class);
					dto.setOrgName(cacheTollInfo.getOrgName());
					//ydType:1畅通 2缓行 3拥堵
					String type = "2".equals(baseDto.getYdType()) ? "101" : "102";
					dto.setType(type);
				}
			}
		}

		return result;
	}

	private String getAddress(String oldStr){
		Pattern pattern = Pattern.compile("([A-Za-z0-9]+)");
		if(!oldStr.contains(",")) {
			return oldStr;
		}
		String left = oldStr.substring(0,oldStr.indexOf(","))+" ";
		Matcher matcher = pattern.matcher(oldStr);
		String right = matcher.find()?matcher.group(0).replace("M","+"):"";
		return left+right;
	}
}
