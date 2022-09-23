package com.kingroad.brainui.web.realTimeTraffic.controller;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.api.rescue.client.IRescueService;
import com.kingroad.brainui.api.rescue.util.RescueSignUtil;
import com.kingroad.brainui.api.tVehicleWaste.dto.LatLngDto;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.pc.cacheEntity.business.CacheRescueDetail;
import com.kingroad.brainui.pc.cacheEntity.business.inside.DetailDto;
import com.kingroad.brainui.pc.cacheEntity.business.inside.SafPointDto;
import com.kingroad.brainui.pc.cacheEntity.section.LocationPlatformCache;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import com.kingroad.brainui.utils.GPSUtil;
import com.kingroad.brainui.web.alarm.dto.AlarmDataDto;
import com.kingroad.brainui.web.alarm.dto.ConGdInfoDto;
import com.kingroad.brainui.web.alarm.dto.CongestionInfoDto;
import com.kingroad.brainui.web.crosscache.dto.LngLatDto;
import com.kingroad.brainui.web.crosscache.dto.LngLatStateDto;
import com.kingroad.brainui.web.crosscache.dto.PointDto;
import com.kingroad.brainui.web.realTimeTraffic.dto.RealTimeTrafficStaticDto;
import com.kingroad.brainui.web.realTimeTraffic.dto.TrafficControlTypeQueryDto;
import com.kingroad.brainui.web.realTimeTraffic.dto.TrafficRoadTollDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import shz.ToList;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Api(tags = "实时路况信息(点击实时路况后 - 右一)")
@RestController
@RequestMapping("realTimeTraffic")
@Slf4j
public class RealTimeTrafficController {

	@Autowired
	private CacheUtil cache;

	@Autowired
	private IRescueService rescueService;


	@GetMapping("realTimeTiafficStatic")
	@ApiOperation("详情_实时路况数量信息详情")
	public JsonResult<RealTimeTrafficStaticDto> getRealTimeTiafficStatic(@Validated TrafficControlTypeQueryDto dto) {

		/** 交通管制列表 */
		/*JSONObject gdConJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_GD_CON);*/
		List<ConGdInfoDto> trafficControlList = getCacheRescueDetail();
		/*trafficControlList = getTrafficControlNumNew(Arrays.asList("1", "2", "3", "4", "5", "6"), gdConJson);*/

		List<CongestionInfoDto> roadCongestionList = null;
		List<AlarmDataDto> roadCongestingAlarmList = null;
		if ("2".equals(dto.getDataFrom())){
//			JSONObject bdYdJson = this.cache.getJsonByHash(ElectromechanicalConstant.CACHE_BD_YD);
			JSONObject bdYdJson = this.cache.getJsonByHash(ElectromechanicalConstant.CACHE_TOLL_CONGESTION);
			/** 百度-拥堵路段路线列表 */
			roadCongestionList = getBdRoadCongestionNum(bdYdJson);

			/** 百度-拥堵路段信息列表 */
			roadCongestingAlarmList = getBdRoadCongestionAlarmList(bdYdJson);
		}else {
			JSONObject gdYdJson = this.cache.getJsonByHash(ElectromechanicalConstant.CACHE_GD_YD);
			/** 高德-拥堵路段路线列表 */
			roadCongestionList = getRoadCongestionNum(gdYdJson);

			/** 高德-拥堵路段信息列表 */
			roadCongestingAlarmList = getRoadCongestionAlarmList(gdYdJson);
		}

		/** 获取简化路线信息 */
//		List<LngLatStateDto> statePoints = initStatePoints(roadCongestionList);

		/** 初始化简易路线信息 */
//		initAlarmStatePoints(roadCongestingAlarmList, statePoints);

		/** 拥堵收费站列表 */
		List<TrafficRoadTollDto> tollStationsCongestionList = getBdTollStationsCongestionNum();

		/** 定位车辆列表 */
		List<LocationPlatformCache> positionCarList = new ArrayList<>();

		RealTimeTrafficStaticDto result = new RealTimeTrafficStaticDto();
		if (dto.getType().contains("7")){
			positionCarList = positionCarList();
			result.setPositionCarList(positionCarList);
			result.setPositionCarNum(positionCarList.size());
		}else {
			result.setPositionCarList(positionCarList);
			result.setPositionCarNum(positionCarList.size());
		}

		result.setRoadCongestionList(roadCongestionList);
		result.setRoadCongestionNum(roadCongestingAlarmList.size());
		result.setRoadCongestingAlarmList(roadCongestingAlarmList);
		result.setTollStationsCongestionList(tollStationsCongestionList);
		result.setTollStationsCongestionNum(tollStationsCongestionList.size());

		/** 事故点GIS显示 */
		List<ConGdInfoDto> sgList = getSgGzlist();
		result.setTrafficControlList(sgList);

		/*initTrafficData(result, trafficControlList, dto.getType());*/
		int appCount = result.getFaultNum() + result.getConNum() + result.getControlNum() + result.getBadWeterNum() + result.getNoteNum();
		if("phone".equals(dto.getCall())) {
//			result.setTrafficControlNum(appCount);
			result.setTrafficControlNum(sgList.size());
		}else {
			result.setTrafficControlNum(appCount + result.getSlipperRoadNum());
		}

		return JsonResult.ok(result);
	}

	/**
	 * 事故故障列表
	 *
	 * @return
	 */
	private List<ConGdInfoDto> getSgGzlist() {
		List<ConGdInfoDto> list = new ArrayList<>();
		CacheRescueDetail cache = RedisCacheConvertUtils.getCache(CacheRescueDetail.class);
		List<SafPointDto> accidentPoint = cache.getAccidentPoint();
		List<SafPointDto> troublePoint = cache.getTroublePoint();
		accidentPoint.addAll(troublePoint);
		List<SafPointDto> collect = new ArrayList<>();
		if (accidentPoint != null) {
			collect = accidentPoint.stream()
					.filter(dto -> dto.getLatitude() != null && !"结束".equals(dto.getDetail().getDispatch_statusname()))
					.collect(Collectors.toList());
		}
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
	 * 事故列表
	 *
	 * @return
	 */
	private List<ConGdInfoDto> getCacheRescueDetail(){
		List<ConGdInfoDto> list = new ArrayList<>();
		CacheRescueDetail cache = RedisCacheConvertUtils.getCache(CacheRescueDetail.class);
		List<SafPointDto> accidentPoint = cache.getAccidentPoint();
		List<SafPointDto> collect = accidentPoint.stream().filter(dto -> dto.getLatitude() != null).collect(Collectors.toList());
		/*for (SafPointDto dto:collect) {
			DetailDto detail = dto.getDetail();
			ConGdInfoDto result = new ConGdInfoDto();
			result.setCategory("5");
			result.setLatitude(detail.getLatitude());
		}*/

		return Collections.emptyList();
	}

	/**
	 * 定位车辆列表
	 *
	 * @return
	 */
	private List<LocationPlatformCache> positionCarList() {
		Map<String, LocationPlatformCache> cacheToMap = RedisCacheConvertUtils.getCacheToMap(LocationPlatformCache.class);
		List<LocationPlatformCache> result = new ArrayList<>();
		for (String key:cacheToMap.keySet()) {
			LocationPlatformCache equipmentDto = cacheToMap.get(key);
			if (equipmentDto.getLat() != 0 && equipmentDto.getLng() != 0){
				double[] now = GPSUtil.gcj02_To_Gps84(equipmentDto.getLat(), equipmentDto.getLng());
				equipmentDto.setLatitude(String.valueOf(now[0]));
				equipmentDto.setLongitude(String.valueOf(now[1]));
				if (equipmentDto.getOldLat() != 0 && equipmentDto.getOldLng() != 0){
					double[] old = GPSUtil.gcj02_To_Gps84(equipmentDto.getOldLat(), equipmentDto.getOldLng());
					double angle = getAngle(old[1], old[0], now[1], now[0]);
					equipmentDto.setAngle(angle);
				}else {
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
	 * @return
	 */
	public static double getAngle(double oldLng,double oldLat, double nowLng,double nowLat) {
		double dRotateAngle = Math.atan2(Math.abs(oldLng - nowLng), Math.abs(oldLat - nowLat));
		if (nowLng >= oldLng) {
			if (nowLat >= oldLat) {
			} else {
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
		double f1 = b.setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue();
		return f1;
	}

	/**
	 * 获取拥堵收费站列表
	 *
	 * @return
	 */
	/*private List<TrafficRoadTollDto> getTollStationsCongestionNum() {
		List<String> states = Arrays.asList("1", "2");
		JSONObject tollRampConJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_TOLL_RAMP_CON_RANK);
		JSONObject tollCacheJson = cache.getJsonByHash(ElectromechanicalConstant.TOLL_HASH_CACHE_KEY);
		if (tollRampConJson == null) {
			return Collections.emptyList();
		}
		SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		Date now = new Date();
		List<TrafficRoadTollDto> result = ToList.collect(tollRampConJson.keySet().stream()
				.filter(key -> isYd(states, BlockLevel
						.getByLength(tollRampConJson.getJSONObject(key).getInteger("congestLength")).getValue()))
				.map(key -> {
					JSONObject jsonObject = tollRampConJson.getJSONObject(key);
					Integer congestLength = jsonObject.getInteger("congestLength");
					int inOutType = jsonObject.getIntValue("inOutType");
					Long time = jsonObject.getLong("congestStartTime");
					String value = BlockLevel.getByLength(congestLength).getValue();
					String code = getCodeByState(tollCacheJson, key);
					if (code == null) {
						return null;
					}
					TrafficRoadTollDto dto = new TrafficRoadTollDto();
					dto.setCode(code);
					switch(value) {
					case "1":
						dto.setType("101");
						dto.setName("缓行");
						break;
					default:
						dto.setType("102");
						dto.setName("拥堵");
					}
					JSONObject tollJson = tollCacheJson.getJSONObject(code);
					dto.setTollName(tollJson.getString("tollName"));
					dto.setOrgName(tollJson.getString("orgName"));
					dto.setLenght(congestLength);
					dto.setLongitude(tollJson.getString("longitude"));
					dto.setLatitude(tollJson.getString("latitude"));
					dto.setCategory(ElectromechanicalConstant.ALARM_TYPE_TOLL);
					dto.setStartTime(format.format(time == null ? now : new Date(time)));
					dto.setEventDesc(jsonObject.getString("name") + (inOutType == 0 ? "主线" : inOutType == 1 ? "出口" : "入口") + "方向  持续时间"
							+ jsonObject.getString("congestDurationMin") + "分钟  长度" + congestLength + "米");
					return dto;
				}).filter(Objects::nonNull).sorted((o1, o2) -> o2.getStartTime().compareTo(o1.getStartTime())));
		return result;
	}*/

	/**
	 * 根据国编查询收费站编码
	 *
	 * @param tollCacheJson 收费站缓存
	 * @param stateCode     国编
	 * @return 收费站编码
	 */
	private String getCodeByState(JSONObject tollCacheJson, String stateCode) {
		if (StringUtils.isBlank(stateCode))
			return null;
		for (String key : tollCacheJson.keySet()) {
			JSONObject jsonObject = tollCacheJson.getJSONObject(key);
			if (stateCode.equals(jsonObject.getString(ElectromechanicalConstant.TOLL_CACHE_KEY_NAME))) {
				return key;
			}
		}
		return null;
	}

	/**
	 * 获取高德路段拥堵信息列表
	 *
	 * @param gdYdJson
	 * @return
	 */
	private List<AlarmDataDto> getRoadCongestionAlarmList(JSONObject gdYdJson) {
		if (gdYdJson == null) {
			return Collections.emptyList();
		}
		List<Integer> states = Arrays.asList(2, 3, 4);
		List<AlarmDataDto> collect = ToList.collect(gdYdJson.keySet().stream().filter(key -> states.contains(gdYdJson.getJSONObject(key).getInteger("state")))
				.map(key -> {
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
					switch(state) {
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
	 * 初始化简易路线信息
	 * @param roadCongestingAlarmList
	 * @param statePoints
	 */
	protected void initAlarmStatePoints(List<AlarmDataDto> roadCongestingAlarmList, List<LngLatStateDto> statePoints) {
		for(AlarmDataDto dto : roadCongestingAlarmList) {
			String code = dto.getCode();
			List<LngLatStateDto> points = new LinkedList<>();
			dto.setStatePoints(points);
			for(LngLatStateDto dto1 : statePoints) {
				String code2 = dto1.getCode();
				if(!code.equals(code2)) {
					continue;
				}
				points.add(dto1);
			}
		}
	}

	/**
	 * 获取高德路段拥堵线路列表
	 *
	 * @return
	 */
	private List<CongestionInfoDto> getRoadCongestionNum(JSONObject gdYdJson) {

		if (gdYdJson == null) {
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
//					BigDecimal speed = stateLstJson.getBigDecimal("speed");
//					Integer arrState = stateLstJson.getInteger("state");
					String content = jsonObject.getString("roadName") + "  拥堵长度:" + distance.toString() + "米  拥堵趋势:"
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
//					info.setState(arrState);
					info.setState(state);
//					info.setType(arrState.toString());
					info.setType(state.toString());
					info.setStateName(state == 2 ? "缓行" : state == 3 ? "拥堵" : "严重拥堵");
					info.setName(info.getStateName());
					info.setCode(key);
					info.setLength(length.toString() + "米");
					info.setTravelTime(length.multiply(new BigDecimal(60))
							.divide(info.getSpeed().multiply(new BigDecimal(1000)), 0, RoundingMode.HALF_UP).toString() + "分钟");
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
		if(!result.isEmpty()) {
			CongestionInfoDto dto = result.get(0);
			List<LngLatDto> points = dto.getPoints();
			if(points != null && !points.isEmpty()) {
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

	private <T> boolean isYd(List<T> ydStates, T state) {
		if (ydStates == null)
			return false;
		return ydStates.contains(state);
	}

	/**
	 * 获取整体的简化路线信息
	 * @param roadCongestionList
	 * @return
	 */
	protected List<LngLatStateDto> initStatePoints(List<CongestionInfoDto> roadCongestionList) {
		return ToList.collect(roadCongestionList.stream().map(dto -> {
			List<PointDto> collect = ToList.collect(dto.getPoints().stream().map(point -> {
				return new PointDto(point.getLongitude(), point.getLatitude());
			}));
			LngLatStateDto lngLatStateDto = new LngLatStateDto(dto.getState(), dto.getCode());
			lngLatStateDto.setPoints(collect);
			return lngLatStateDto;
		}));
	}

	/**
	 * 获取交通管制信息数量
	 *
	 * @param gdConJson
	 * @return
	 */
	private int getTrafficControlCount(JSONObject gdConJson) {
		if (gdConJson == null || gdConJson.isEmpty())
			return 0;
		long count = gdConJson.keySet().stream()
				.filter(key -> isTrafficControl(gdConJson.getJSONObject(key).getString("eventType"))).count();
		return (int) count;
	}

	/**
	 * 获取高德交通管制列表
	 *
	 * @return
	 */
	private List<ConGdInfoDto> getTrafficControlNum(List<String> type, JSONObject gdConJson) {
		if (gdConJson == null) {
			return Collections.emptyList();
		}
		SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		List<ConGdInfoDto> result = ToList.collect(gdConJson.keySet().stream()
				.filter(key -> isTrafficControl(gdConJson.getJSONObject(key).getString("eventType"), type)).map(key -> {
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
				}).sorted((o1, o2) -> o2.getStartTime().compareTo(o1.getStartTime())));
		return result;
	}

	private List<ConGdInfoDto> getTrafficControlNumNew(List<String> type, JSONObject gdConJson){
		if (gdConJson == null) {
			return Collections.emptyList();
		}
		SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		List<ConGdInfoDto> result = gdConJson.keySet().stream()
				.filter(key -> isTrafficControlNew(gdConJson.getJSONObject(key).getString("eventType"), type)).map(key -> {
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
		if(type.indexOf("1") >= 0) {
			//高投故障数据
			List<ConGdInfoDto> collect = getConGdInfoDto1();
			if(!collect.isEmpty()) {
				result.addAll(collect);
			}
		}
		return result;
	}

	/**
	 * 获取高投故障数据
	 * @return
	 */
	@Deprecated
	public List<ConGdInfoDto> getConGdInfoDto(){
		JSONObject helpJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_HELP_INFO);
		TreeMap<String, Object> param = new TreeMap<>();
		param.put("time", System.currentTimeMillis());
		JSONObject hitchJson = RescueSignUtil.parseResponseToJsonObject(rescueService.getAllRescueList(RescueSignUtil.sign(param)));
		JSONArray jsonArray = hitchJson.getJSONArray("data");
		Set<String> keySet = helpJson.keySet();
		Set<String> noSet = new HashSet<>();
		return IntStream.range(0, jsonArray.size()).filter(i -> {
			JSONObject jsonObject = jsonArray.getJSONObject(i);
			String no = jsonObject.getString("rescueno");
			if(noSet.contains(no)) {
				return false;
			}
			noSet.add(no);
			return keySet.contains(no);
		}).mapToObj(i -> {
			JSONObject jsonObject = jsonArray.getJSONObject(i);
			ConGdInfoDto dto = new ConGdInfoDto();
			String no = jsonObject.getString("rescueno");
			JSONObject jsonObject2 = helpJson.getJSONObject(no);
			dto.setCode(no);
			dto.setName("事故");
			dto.setBrief("前方道路有故障车");
			dto.setLatitude(jsonObject2.getString("latitude"));
			dto.setLongitude(jsonObject2.getString("longitude"));
			dto.setNickName("江西交投集团");
			dto.setRoadName(jsonObject.getString("location"));
			dto.setStartTime(jsonObject.getString("created"));
			dto.setStatus(jsonObject.getString("statusname"));
			dto.setType("1");
			dto.setCategory(ElectromechanicalConstant.ALARM_TYPE_TRAFFIC);
			return dto;
		}).filter(e -> e.getLatitude() != null && e.getLongitude() != null).collect(Collectors.toList());
	}

	private List<ConGdInfoDto> getConGdInfoDto1(){
		JSONObject helpJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_HELP_INFO);
		JSONObject helpDetailJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_OTHERS_HITCH_LST);
		if(helpJson == null) {
			return Collections.emptyList();
		}else {
			Set<String> keySet = helpJson.keySet();
			return helpDetailJson.keySet().stream()
					.filter(key -> keySet.contains(helpDetailJson.getJSONObject(key).getString("rescueno"))).map(key -> {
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
						return dto;
					}).collect(Collectors.toList());
		}
	}

	/**
	 * 创建高德交通事件路线
	 *
	 * @param jsonArray
	 * @return
	 *
	 * if(eventType.equals("1")) {
	//采用交投的事故参数
	//						get
	}else {
	}
	 */
	private List<LatLngDto> createGdConLine(JSONArray jsonArray) {
		if (jsonArray == null || jsonArray.isEmpty())
			return Collections.emptyList();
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
	 * @param eventType
	 * @return
	 */
	private String getTrafficName(String eventType) {
		Integer i = Integer.valueOf(eventType);
		if (isFault(i))
			return "事故";
		if (isCon(i))
			return "施工";
		if (isNote(i))
			return "公告";
		if (isBadWeater(i))
			return "恶劣天气";
		if (isSlipperyRoad(i))
			return "路面湿滑";
		if (isControl(i))
			return "封路";
		return null;
	}

	private void initTrafficData(RealTimeTrafficStaticDto result, List<ConGdInfoDto> trafficControl, String type) {
		List<ConGdInfoDto> faults = trafficControl.stream().filter(e -> "1".contentEquals(e.getType())).collect(Collectors.toList());
		List<ConGdInfoDto> cons = trafficControl.stream().filter(e -> "2".contentEquals(e.getType())).collect(Collectors.toList());
		List<ConGdInfoDto> controls = trafficControl.stream().filter(e -> "3".contentEquals(e.getType())).collect(Collectors.toList());
		List<ConGdInfoDto> badWeters = trafficControl.stream().filter(e -> "4".contentEquals(e.getType())).collect(Collectors.toList());
		List<ConGdInfoDto> slippers = trafficControl.stream().filter(e -> "5".contentEquals(e.getType())).collect(Collectors.toList());
		List<ConGdInfoDto> notes = trafficControl.stream().filter(e -> "6".contentEquals(e.getType())).collect(Collectors.toList());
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
		if(StringUtils.isBlank(type)) {
			collect = Collections.emptyList();
		}else {
			collect = Arrays.asList(type.split(",")).stream().flatMap(e -> {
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
	 * @param eventType
	 * @return
	 */
	private String getDetailType(String eventType) {
		Integer i = Integer.valueOf(eventType);
		if (isFault(i))
			return "1";
		if (isCon(i))
			return "2";
		if (isNote(i))
			return "6";
		if (isBadWeater(i))
			return "4";
		if (isSlipperyRoad(i))
			return "5";
		if (isControl(i))
			return "3";
		return null;
	}

	/**
	 * 判断是否指定交通信息
	 *
	 * @param eventType 交通类型
	 * @param type      筛选交通类型
	 * @return
	 */
	private boolean isTrafficControl(String eventType, List<String> type) {
		if (StringUtils.isBlank(eventType))
			return false;
		try {
			String detailType = getDetailType(eventType);
			return type.contains(detailType);
		} catch (Exception e) {
			return false;
		}
	}

	private boolean isTrafficControlNew(String eventType, List<String> type) {
		if (StringUtils.isBlank(eventType))
			return false;
		try {
			String detailType = getDetailType(eventType);
			return type.contains(detailType) && !"1".equals(detailType);
		} catch (Exception e) {
			return false;
		}
	}

	/**
	 * 判断是否交通信息
	 *
	 */
	private boolean isTrafficControl(String eventType) {
		return isTrafficControl(eventType, Arrays.asList("1", "2", "3", "4", "5", "6"));
	}

	/**
	 * 判断公告
	 *
	 * @param i
	 * @return
	 */
	private boolean isNote(int i) {
		return 901 <= i && i <= 907;
	}

	/**
	 * 判断路面湿滑
	 *
	 * @param i
	 * @return
	 */
	private boolean isSlipperyRoad(int i) {
		return 501 <= i && i <= 512;
	}

	/**
	 * 判断恶劣天气
	 *
	 * @param i
	 * @return
	 */
	private boolean isBadWeater(int i) {
		return 401 <= i && i <= 421;
	}

	/**
	 * 判断管制
	 *
	 * @param i
	 * @return
	 */
	private boolean isControl(int i) {
		return (301 <= i && i <= 315) || (504302 <= i && i <= 601302);
	}

	/**
	 * 判断施工
	 *
	 * @param i
	 * @return
	 */
	private boolean isCon(int i) {
		return 201 <= i && i <= 203;
	}

	/**
	 * 判断事故
	 *
	 * @param i
	 * @return
	 */
	private boolean isFault(int i) {
		return 101 <= i && i <= 103;
	}

	/**
	 * 获取百度路段拥堵线路列表
	 *
	 * @return
	 */
	private List<CongestionInfoDto> getBdRoadCongestionNum(JSONObject bdYdJson) {

		if (bdYdJson == null) {
			return Collections.emptyList();
		}
		List<CongestionInfoDto> result = new LinkedList<>();
		for (String key : bdYdJson.keySet()) {
			JSONObject jsonObject = bdYdJson.getJSONObject(key);
			Double congestIndex = Double.valueOf(jsonObject.getString("congestIndex"));
			/*拥堵指数小于1.5畅通*/
			if (congestIndex<1.5){
				continue;
			}
			String state = jsonObject.getString("state");
			if("1".equals(state)){
				continue;
			}
			String lonlats = jsonObject.getString("lonlats");
			lonlats = lonlats.substring(0,lonlats.lastIndexOf(";"));
			String[] split = lonlats.replaceAll(";",",").split(",");
			List<String> lonlatList = Arrays.asList(split);
			if (lonlatList != null && !lonlatList.isEmpty()) {
				CongestionInfoDto info = new CongestionInfoDto();
				List<LngLatDto> list = new ArrayList<>();
				for (int i = 0; i < lonlatList.size(); i++) {
					LngLatDto dto = new LngLatDto();
					if((i+2)%2==0){
						dto.setLongitude(lonlatList.get(i));
						dto.setLatitude(lonlatList.get(i+1));
					}else{
						dto.setLongitude(lonlatList.get(i));
						dto.setLatitude(lonlatList.get(i-1));
					}
					list.add(dto);
					i++;
					String stateName;
					if ("2".equals(state)){
						stateName = "缓行";
						info.setType("2");
						info.setState(2);
//							}else if (congestIndex<3){
					}else if ("3".equals(state)){
						stateName = "拥堵";
						info.setType("3");
						info.setState(3);
					}else {
						stateName = "严重拥堵";
						info.setType("4");
						info.setState(4);
					}
					info.setStateName(stateName);
					info.setStartAddress(jsonObject.getString("startAddress"));
					info.setEndAddress(jsonObject.getString("endAddress"));
					Double distance = Double.valueOf(jsonObject.getString("congestLength")) * 1000;
					info.setDistance(distance.toString());
					info.setSpeed(new BigDecimal(jsonObject.getString("speed")));
					info.setDurationMin(jsonObject.getString("congestDuration"));
					info.setTrend(jsonObject.getString("trend"));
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
		return result;
	}

	/**
	 * 获取百度路段拥堵信息列表
	 *
	 * @param bdYdJson
	 * @return
	 */
	private List<AlarmDataDto> getBdRoadCongestionAlarmList(JSONObject bdYdJson) {
		if (bdYdJson == null) {
			return Collections.emptyList();
		}
		List<AlarmDataDto> collect = ToList.collect(bdYdJson.keySet().stream()
				.filter(key -> {
					JSONObject jsonObject = bdYdJson.getJSONObject(key);
					Double congestIndex = Double.valueOf(jsonObject.getString("congestIndex"));
					return congestIndex>=1.5;
				})
				.map(key -> {
					JSONObject jsonObject = bdYdJson.getJSONObject(key);
					// 拥堵长度单位m
//					Double distance = Double.valueOf(jsonObject.getString("congestIndex")) * 1000;
					Double distance = Double.valueOf(jsonObject.getString("congestLength"));
					// 拥堵趋势,百度文档：额外状态信息
//					String trendStr = jsonObject.getString("extraEventStatus");
					String trendStr = jsonObject.getString("trend");
					// 格式化数据
					AlarmDataDto alarmDataDto = new AlarmDataDto();
					alarmDataDto.setCode(key);
					alarmDataDto.setAlarmType(ElectromechanicalConstant.ALARM_TYPE_BD_YD);
//					Double congestIndex = Double.valueOf(jsonObject.getString("congestIndex"));
					Double congestIndex = Double.valueOf(jsonObject.getString("congestLength"));
					String stateName;
					if (congestIndex<2){
						stateName = "缓行";
						alarmDataDto.setType("202");
					}else if (congestIndex<3){
						stateName = "拥堵";
						alarmDataDto.setType("203");
					}else {
						stateName = "严重拥堵";
						alarmDataDto.setType("204");
					}

					alarmDataDto.setAlarmName(stateName);
					String content = jsonObject.getString("roadName")
							+ "  拥堵长度:" + distance.toString()
							+ "米  拥堵趋势:" + trendStr;
					alarmDataDto.setAlarmContent(content);
					alarmDataDto.setCategory(ElectromechanicalConstant.ALARM_TYPE_BD_YD);
					alarmDataDto.setName(stateName);
					//时间戳 单位秒
					String startTime = jsonObject.getString("startTime");
					Long aLong = Long.valueOf(startTime) * 1000;
					SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");//这个是你要转成后的时间的格式
					String sd = sdf.format(new Date(aLong));   // 时间戳转换成时间
					alarmDataDto.setStartTime(sd);
					alarmDataDto.setRoadName(jsonObject.getString("roadName"));
					//起点，百度文档：拥堵事件位置语义化描述
//					alarmDataDto.setStartAddress(jsonObject.getString("semantic"));
					alarmDataDto.setStartAddress(jsonObject.getString("startAddress"));
					//终点，百度文档：拥堵末端描述
//					alarmDataDto.setEndAddress(jsonObject.getString("congestTailDesc"));
					alarmDataDto.setEndAddress(jsonObject.getString("endAddress"));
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
	 * @return
	 */
	private List<TrafficRoadTollDto> getBdTollStationsCongestionNum() {
		JSONObject tollCacheJson = cache.getJsonByHash(ElectromechanicalConstant.TOLL_CACHE);
//		JSONObject bdCacheJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_TOLL_YD_BD);
		JSONObject bdCacheJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_TOLL_CONGESTION);
		if (bdCacheJson == null) {
			return Collections.emptyList();
		}
		List<TrafficRoadTollDto> result = new ArrayList<>();
		for (String key:bdCacheJson.keySet()) {
			JSONObject bdJsonObject = bdCacheJson.getJSONObject(key);
			TrafficRoadTollDto dto = new TrafficRoadTollDto();
			for (String toll:tollCacheJson.keySet()) {
				JSONObject tollJsonObject = tollCacheJson.getJSONObject(toll);
//				if (tollJsonObject.getString("tollName").equals(bdJsonObject.getString("stationName"))){
				if (tollJsonObject.getString("tollName").equals(bdJsonObject.getString("tollName"))){
					dto.setCode(toll);
				}
			}
			dto.setType("6");
//			dto.setName(bdJsonObject.getString("stationName"));
			dto.setName(bdJsonObject.getString("tollName"));
			Long startTime = bdJsonObject.getLong("startTime") * 1000;
			SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");//这个是你要转成后的时间的格式
			String sd = sdf.format(new Date(startTime));   // 时间戳转换成时间
			dto.setStartTime(sd);
//			Integer continueInt = bdJsonObject.getInteger("continueCongestStatus");
//			String continueString = continueInt==1?"发生拥堵":continueInt==2?"拥堵减缓":"拥堵加剧";
			String trend = bdJsonObject.getString("trend");
			String trendStr = "1".equals(trend) ? "拥堵" : "2".equals(trend)?"趋向严重":"趋向疏通";
			dto.setEventDesc(bdJsonObject.getString("roadName")
					+"  拥堵长度:"+bdJsonObject.getDouble("congestLength") * 1000
					+"米  拥堵趋势:"+trendStr);
			result.add(dto);
		}
		return result;
	}
}
