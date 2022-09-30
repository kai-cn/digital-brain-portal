package com.kingroad.brainui.phone.gantry.controller;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.dtflys.forest.exceptions.ForestRuntimeException;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.enums.CameraFaultEnum;
import com.kingroad.brainui.exception.BusinessException;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.pc.tollAge.dto.FlowQueryDto;
import com.kingroad.brainui.pc.tollAge.dto.TrafficFlowDto;
import com.kingroad.brainui.pc.tollAge.service.TollageService;
import com.kingroad.brainui.phone.client.IGantryApi;
import com.kingroad.brainui.phone.gantry.dto.*;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import com.kingroad.brainui.utils.JsonObjectDecorator;
import com.kingroad.brainui.web.flow.client.TrafficFlowService;
import com.kingroad.brainui.web.video.util.CameraSignUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.time.DateFormatUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
@Api(tags = "移动端门架信息")
@RestController
@RequestMapping("phone/gantry")
@Slf4j
public class GantryPhoneController {

	@Autowired
	private CacheUtil cache;

	@Autowired
	private PermissionService permissionService;

	@Resource
	private TrafficFlowService trafficFlowService;

	@Resource
	private IGantryApi gantryApi;

	@Autowired
	private TollageService tollageService;

	@GetMapping("gantryList")
	@ApiOperation("列表_门架信息列表")
	public JsonResult<GantryStaticDto> gantryList(){
		// 获取权限
		PermissionDto permissionInfo = permissionService.getPermissionInfo();
		List<String> sectionCodeList = Arrays.asList(permissionInfo.getSectionCode().split(","));

		JSONObject gantryJson = cache.getJsonByHash(ElectromechanicalConstant.GANTRY_HASH_CACHE_KEY);
		JSONObject gantryFlowJson = cache.getJsonByHash(ElectromechanicalConstant.GANTRY_FLOW);

		List<GantryDto> collect = gantryFlowJson.keySet().stream()
				.filter(key -> gantryJson.getJSONObject(key) != null)
				.map(key -> {
					JSONObject json = gantryFlowJson.getJSONObject(key);
					JSONObject jsonObject = gantryJson.getJSONObject(key);
					GantryDto dto = new GantryDto();
					dto.setCode(key);
					dto.setSectionCode(jsonObject.getString("sectionCode"));
					dto.setName(jsonObject.getString("gantryName"));
					dto.setOrgName(json.getString("orgName"));
					dto.setLatitude(jsonObject.getString("lat"));
					dto.setLongitude(jsonObject.getString("lon"));
					dto.setLocation(json.getString("sectionName") + json.getString("pileNo"));
					dto.setDirection(json.getString("direction"));
					JSONArray cameraArray = json.getJSONArray("deviceState");
					JSONArray flowArray = json.getJSONArray("latestFlow");
					List<CameraDeviceDto> cameras = initCameras(cameraArray);
					List<FlowDto> flows = initFlows(flowArray);
					flows.add(0, new FlowDto(json.getString("statisticsDate"), json.getIntValue("flow"), json.getIntValue("level"), null, null, false));
					dto.setCameras(cameras);
					dto.setFlows(flows);
					//不统计省界门架
					dto.setFlowStatus(flows.stream().anyMatch(e -> e.isAbnormal() && (ObjectUtils.isEmpty(json.get("boundary")) || !json.getBoolean("boundary"))) ? 1 : 0);
					dto.setDeviceStatus(cameras.stream().anyMatch(e -> e.getStatus() != 0 && (ObjectUtils.isEmpty(json.get("boundary")) || !json.getBoolean("boundary"))) ? 1 : 0);
					dto.setDayPhotoNum(json.getIntValue("flow"));
					return dto;
				}).collect(Collectors.toList());
		// 根据路段编码过滤
		collect.removeIf(e -> !sectionCodeList.contains(e.getSectionCode()));
		GantryStaticDto result = new GantryStaticDto();
		result.setGantrys(collect);
		result.setEtcGantryNum(collect.size());
		int flowExceptionNum = (int) collect.stream().filter(e -> e.getFlowStatus() == 1).count();
		result.setFlowExceptionNum(flowExceptionNum);
		int faultNum = (int) collect.stream().filter(e -> e.getDeviceStatus() == 1).count();
		result.setFulatNum(faultNum);
		result.setCameraNum((int)collect.stream().mapToInt(e -> e.getCameras().size()).sum());
		//统计门架故障总数
//		result.setSumNum((int)collect.stream().filter(e -> e.getFlowStatus()==1 || e.getDeviceStatus() == 1).count());
		result.setSumNum(flowExceptionNum + faultNum);
		return JsonResult.ok(result);
	}

	@GetMapping("gantryFlowCondition")
	@ApiOperation("门架抓拍流情况")
	public JsonResult<JSONObject> gantryFlowCondition(){
		JSONObject json = new JSONObject();
		JsonResult<TrafficFlowDto> result1 = this.queryGantryWeekly();

		//当日抓拍 LEATEST_WEEK_FLOW
		JSONObject dayJson = cache.getJsonByHashCache(ElectromechanicalConstant.LEATEST_WEEK_FLOW, "day");
		String dayTake = dayJson.getBigDecimal("today_flow").toPlainString();
		//近一周抓拍误差率
		BigDecimal weekTakeRate = new BigDecimal(result1.getData().getZcf());

		json.put("dayTake", dayTake);
		json.put("weekTakeRate", weekTakeRate);
		return JsonResult.ok(json);
	}

	@GetMapping("queryGantryWeekly")
	@ApiOperation("近一周抓拍图表")
	public JsonResult<TrafficFlowDto> queryGantryWeekly(){
		PermissionDto permissionInfo = permissionService.getPermissionInfo();

		LocalDateTime localDateTime = LocalDateTime.now().minusDays(7);
		Instant instant = localDateTime.atZone(ZoneId.systemDefault()).toInstant();
		String startTime = DateUtil.format(Date.from(instant), "yyyy-MM-dd");
		String endTime = DateUtil.format(new Date(), "yyyy-MM-dd");
		TreeMap<String, String> header = getSignHeader();
		TreeMap<String, Object> param = new TreeMap<>();
		param.put("isGantry", "1");//门架抓拍数
		param.put("orgCode", permissionInfo.getOrgCode());
		param.put("inOut", ""); //默认出入口
		param.put("orderBy", "desc");
		param.put("timeMin", startTime.concat(" 00:00:00"));
		param.put("timeMax", endTime.concat(" 23:59:59"));

		TrafficFlowDto trafficFlowDto = new TrafficFlowDto();
		// 加入签名
		CameraSignUtils.sign(header, param);
		try {
			// 发送请求
			JSONObject resource = gantryApi.get(header, param);
			log.debug(resource.toJSONString());

			if(!resource.getInteger("code").equals(JsonResult.STATUS_CODE_OK)) return JsonResult.error(resource.getString("msg"));
			JSONObject obj = resource.getJSONObject("obj");
			JSONArray list = obj.getJSONArray("list");

			List<String> statisticsDate = new ArrayList<>();
			List<String> crossName = new ArrayList<>();
			List<String> zps = new ArrayList<>();
			List<String> lss = new ArrayList<>();
			List<String> ce = new ArrayList<>();
			List<String> cf = new ArrayList<>();
			List<String> positiveRange = new ArrayList<>();
			List<String> negativeRange = new ArrayList<>();
			//获取区间日期
			DateTime start = DateUtil.parseDate(startTime);
			DateTime end = DateUtil.parseDate(endTime);
			List<String> dateList = new ArrayList<>();
			dateList.add(startTime);
			while (start.compareTo(end) < 0){
				start = DateUtil.offsetDay(start, 1);
				dateList.add(DateUtil.formatDate(start));
			}
			statisticsDate = dateList;

			if(CollectionUtil.isNotEmpty(list)){
				// 时间排序
				list.sort((e1,e2) -> {
					JSONObject j1 = JSONObject.parseObject(JSON.toJSONString(e1));
					JSONObject j2 = JSONObject.parseObject(JSON.toJSONString(e2));
					String str1 = j1.getString("statisticsDate");
					String str2 = j2.getString("statisticsDate");
					DateTime dateTime1 = DateUtil.parse(str1, "yyyy-MM-dd");
					DateTime dateTime2 = DateUtil.parse(str2, "yyyy-MM-dd");
					return dateTime1.compareTo(dateTime2);
				});

				Map<String, JSONObject> map = new LinkedHashMap<>();
				for (int i = 0; i < list.size(); i++) {
					JSONObject jsonObject = list.getJSONObject(i);
					String date = jsonObject.getString("statisticsDate");
					map.put(date, jsonObject);
				}
				//判断选定日期是否缺失数据
				for (int i = 0; i < dateList.size(); i++) {
					JSONObject jsonObject = map.get(dateList.get(i));
					if(jsonObject != null){
						BigDecimal cf1 = jsonObject.getBigDecimal("cf");
						cf1 = cf1==null ? BigDecimal.ZERO : cf1;
						positiveRange.add(cf1.compareTo(BigDecimal.ZERO) < 0 ? null : cf1.toString());
						negativeRange.add(cf1.compareTo(BigDecimal.ZERO) > 0 ? null : cf1.toString());
						zps.add(jsonObject.getString("zps")==null ? "":jsonObject.getString("zps"));
						lss.add(jsonObject.getString("lss")==null ? "":jsonObject.getString("lss"));
						ce.add(String.valueOf(Integer.parseInt(zps.get(i)) - Integer.parseInt(lss.get(i))));
					}else{
						positiveRange.add(null);
						negativeRange.add(null);
						zps.add("");
						lss.add("");
					}
				}
			}

			trafficFlowDto.setLwsfCount(obj.getString("lwsfCount"));
			trafficFlowDto.setBrainCount(obj.getString("brainCount"));
			trafficFlowDto.setZce(obj.getString("zce"));
			trafficFlowDto.setZcf(obj.getString("zcf"));
			trafficFlowDto.setCrossName(crossName);
			trafficFlowDto.setStatisticsDate(statisticsDate);
			trafficFlowDto.setPositiveRange(positiveRange);
			trafficFlowDto.setNegativeRange(negativeRange);
			trafficFlowDto.setZps(zps);
			trafficFlowDto.setLss(lss);
			trafficFlowDto.setCe(ce);
			trafficFlowDto.setCf(cf);
			return JsonResult.ok(trafficFlowDto);
		} catch (ForestRuntimeException e) {
			log.error("省界/收费站数据请求失败！", e);
			return JsonResult.error("省界/收费站接口调用异常");
		}
	}

	@GetMapping("queryOrgDeviationRate")
	@ApiOperation("管理中心误差率")
	public JsonResult<List<GantryOrgRateDto>> queryOrgDeviationRate(){
		List<GantryOrgRateDto> rtnList = new ArrayList<>();

		PermissionDto permissionInfo = permissionService.getPermissionInfo();

		Map<String, PermissionDto> baseMap = RedisCacheConvertUtils.getCacheToMap(PermissionDto.class);

		LocalDateTime localDateTime = LocalDateTime.now().minusDays(7);
		Instant instant = localDateTime.atZone(ZoneId.systemDefault()).toInstant();
		String startTime = DateUtil.format(Date.from(instant), "yyyy-MM-dd");
		String endTime = DateUtil.format(new Date(), "yyyy-MM-dd");
		TreeMap<String, String> header = getSignHeader();
		TreeMap<String, Object> param = new TreeMap<>();
		param.put("isGantry", "4");//4:管理中心
		param.put("orgCode", permissionInfo.getOrgCode());
		param.put("inOut", ""); //默认出入口
		param.put("orderBy", "desc");
		param.put("timeMin", startTime.concat(" 00:00:00"));
		param.put("timeMax", endTime.concat(" 23:59:59"));

		// 加入签名
		CameraSignUtils.sign(header, param);

		try {
			// 发送请求
			JSONObject resource = gantryApi.get(header, param);

			if(!resource.getInteger("code").equals(JsonResult.STATUS_CODE_OK)) return JsonResult.error(resource.getString("msg"));
			JSONObject obj = resource.getJSONObject("obj");
			JSONArray array = obj.getJSONArray("list");
			if(CollectionUtil.isNotEmpty(array)){

				for (int i = 0; i < array.size(); i++) {
					GantryOrgRateDto dto = new GantryOrgRateDto();
					JSONObject temp = array.getJSONObject(i);
					String orgCode = temp.getString("orgCode");
					String orgName = "";
					PermissionDto permissionDto = baseMap.get(orgCode);
					if(null != permissionDto){
						orgName = permissionDto.getOrgName();
					}
					dto.setName(orgName);
					dto.setDeviationRate(temp.getBigDecimal("cf").setScale(2,BigDecimal.ROUND_HALF_UP));
					rtnList.add(dto);
				}
			}

			// 倒序
			rtnList.sort((o1,o2) -> o2.getDeviationRate().compareTo(o1.getDeviationRate()));

		} catch (ForestRuntimeException e) {
			log.error("管理中心误差率数据请求失败！", e);
			return JsonResult.error("管理中心误差率接口调用异常");
		}
		return JsonResult.ok(rtnList);
	}

	@GetMapping("queryGantryDeviationRate")
	@ApiOperation("门架误差率")
	public JsonResult<JSONObject> queryGantryDeviationRate(){
		PermissionDto permissionInfo = permissionService.getPermissionInfo();
		// 取近一周误差率
		LocalDateTime localDateTime = LocalDateTime.now().minusDays(7);
		Instant instant = localDateTime.atZone(ZoneId.systemDefault()).toInstant();
		String startTime = DateUtil.format(Date.from(instant), "yyyy-MM-dd");
		String endTime = DateUtil.format(new Date(), "yyyy-MM-dd");

		FlowQueryDto dto = new FlowQueryDto();
		dto.setIsGantry("3");
		dto.setInout("");
		dto.setOrderBy("desc");
		dto.setStartTime(startTime);
		dto.setEndTime(endTime);

		JsonResult<JSONObject> resResult = tollageService.queryFlowFormData(permissionInfo, dto, 10, 1);
		JSONObject resJson = resResult.getData();

		JSONArray array = resJson.getJSONArray("list");
		if(CollectionUtil.isNotEmpty(array)){
			// 误差率倒序排序
			array.sort((o1, o2) -> {
				BigDecimal b1 = JSONObject.parseObject(JSON.toJSONString(o1)).getBigDecimal("diffRate");
				BigDecimal b2 = JSONObject.parseObject(JSON.toJSONString(o2)).getBigDecimal("diffRate");
				return b2.compareTo(b1);
			});
		}

		return JsonResult.ok(resJson);
	}

	@GetMapping("gantryTakeAndRate")
	@ApiOperation("详情_门架抓拍/一周抓拍折线/管理中心误差/门架误差(陶志强)")
	public JsonResult<GantryTakeAndRateDto> gantryTakeAndRate(){
		GantryTakeAndRateDto result = new GantryTakeAndRateDto();
		JSONObject json = cache.getJsonByHash(ElectromechanicalConstant.LEATEST_WEEK_FLOW);
		if(json != null) {
			result.setDayTake(initDayTake(json.getJSONObject("day")));
			result.setGantryRate(initGantryRate(json.getJSONObject("gantry_week")));
			result.setOrgRate(initOrgRate(json.getJSONObject("org_week")));
			result.setWeekTakeLine(initWeekTakeLine(json.getJSONObject("week")));
		}
		return JsonResult.ok(result);
	}

	@GetMapping("gantryTakeFault")
	@ApiOperation("详情_设备故障/一周故障折线/管理中心故障/门架故障(陶志强)")
	public JsonResult<GantryTakeFaultDto> gantryTakeFault(){
		GantryTakeFaultDto result = new GantryTakeFaultDto();
		JSONObject json = cache.getJsonByHash(ElectromechanicalConstant.LEATEST_DEVICE_DATA);
		if(json != null) {
			result.setDevice(initDevice(json.getJSONObject("day")));
			result.setFaultTime(initFaultTime(json.getJSONObject("gantry")));
			result.setOrgFault(initOrgFault(json.getJSONObject("org")));
			result.setWeekLine(initWeekFaultLine(json.getJSONObject("week")));
		}
		return JsonResult.ok(result);
	}

	@GetMapping("gantryCarInfo")
	@ApiOperation("详情_异常车辆情况(陶志强)")
	public JsonResult<GantryCarInfoDto> gantryCarInfo(){
		GantryCarInfoDto result = new GantryCarInfoDto();
		JSONObject json = cache.getJsonByHash(ElectromechanicalConstant.CACHE_LEATEST_AB_DATA);
		if(json != null) {
			result.setSmallMark(initSmallMark(json.getJSONObject("smallMark")));
			result.setUjCarInfo(initUjCarInfo(json.getJSONObject("u"), json.getJSONObject("j")));
			result.setAbInSmallMark(initAbInfo(json.getJSONObject("topInSmallMark")));
			result.setAbOutSmallMark(initAbInfo(json.getJSONObject("topOutSmallMark")));
			result.setAbInCarJ(initAbInfo(json.getJSONObject("topInJ")));
			result.setAbOutCarJ(initAbInfo(json.getJSONObject("topOutJ")));
			result.setAbInCarU(initAbInfo(json.getJSONObject("topInU")));
			result.setAbOutCarU(initAbInfo(json.getJSONObject("topOutU")));
		}
		JSONObject abJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_AB_VEHICLE);
		result.setCarData(createAbCarDto(abJson));
		return JsonResult.ok(result);
	}

	private GantryCarDataDto createAbCarDto(JSONObject abJson) {
		if(abJson != null) {
			BigDecimal total = abJson.getBigDecimal("total");
			BigDecimal smallMar = abJson.getBigDecimal("small_mark");
			GantryCarDataDto result = new GantryCarDataDto();
			result.setDayCar(total);
			result.setDaySmallMark(smallMar);
			return result;
		}
		return null;
	}

	private List<AbCarRankDto> initAbInfo(JSONObject jsonObject) {
		if(jsonObject == null) return Collections.emptyList();
		return jsonObject.keySet().stream().map(key -> {
			AbCarRankDto dto = new AbCarRankDto();
			dto.setName(key);
			dto.setNum(jsonObject.getBigDecimal(key));
			return dto;
		}).sorted((o1, o2) -> o2.getNum().compareTo(o1.getNum())).collect(Collectors.toList());
	}

	private CarUjDto initUjCarInfo(JSONObject ujson, JSONObject jjson) {
		CarUjDto result = null;
		List<String> date = null;
		SimpleDateFormat beforeFormat = new SimpleDateFormat(ElectromechanicalConstant.BEFORE_FORMAT_PHONE_CAR_FLOW_DAY);
		SimpleDateFormat afterFormat = new SimpleDateFormat(ElectromechanicalConstant.FORMAT_PHONE_CAR_FLOW_DAY);
		if(ujson != null) {
			if(result == null) {
				result = new CarUjDto();
				date = ujson.keySet().stream().map(key -> key).sorted((o1, o2) -> o1.compareTo(o2)).collect(Collectors.toList());
			}
			result.setNumU(date.stream().map(key -> ujson.getBigDecimal(key)).collect(Collectors.toList()));
		}
		if(jjson != null) {
			if(result == null) {
				result = new CarUjDto();
				date = jjson.keySet().stream().map(key -> key).sorted((o1, o2) -> o1.compareTo(o2)).collect(Collectors.toList());
			}
			result.setNumJ(date.stream().map(key -> jjson.getBigDecimal(key)).collect(Collectors.toList()));
		}
		if(date != null) {
			result.setDate(date.stream().map(e -> flowDate(e, beforeFormat, afterFormat)).collect(Collectors.toList()));
		}
		return result;
	}

	private SmallMarkDto initSmallMark(JSONObject jsonObject) {
		if(jsonObject != null) {
			SimpleDateFormat beforeFormat = new SimpleDateFormat(ElectromechanicalConstant.BEFORE_FORMAT_PHONE_CAR_FLOW_DAY);
			SimpleDateFormat afterFormat = new SimpleDateFormat(ElectromechanicalConstant.FORMAT_PHONE_CAR_FLOW_DAY);
			SmallMarkDto result = new SmallMarkDto();
//			jsonObject.keySet().stream().map(key -> flowDate(key, beforeFormat, afterFormat)).collect(Collectors.toList());
			List<String> collect = jsonObject.keySet().stream().map(key -> key).sorted((key1, key2) -> key1.compareTo(key2)).collect(Collectors.toList());
//			result.setNum(jsonObject.keySet().stream().map(key -> jsonObject.getBigDecimal(key)).collect(Collectors.toList()));
			result.setNum(collect.stream().map(key -> jsonObject.getBigDecimal(key)).collect(Collectors.toList()));
			result.setDate(collect.stream().map(key -> flowDate(key, beforeFormat, afterFormat)).collect(Collectors.toList()));
			return result;
		}
		return null;
	}

	private GantryTakeWeekFaultLineDto initWeekFaultLine(JSONObject jsonObject) {
		if(jsonObject == null || jsonObject.isEmpty()){
			return null;
		}

		JsonObjectDecorator jsonObjectDecorator = new JsonObjectDecorator(jsonObject);

		SimpleDateFormat beforeFormat = new SimpleDateFormat(ElectromechanicalConstant.BEFORE_FORMAT_PHONE_CAR_FLOW_DAY);
		SimpleDateFormat afterFormat = new SimpleDateFormat(ElectromechanicalConstant.FORMAT_PHONE_CAR_FLOW_DAY);
		GantryTakeWeekFaultLineDto result = new GantryTakeWeekFaultLineDto();
		List<String> date = jsonObject.keySet().stream().map(key -> key).sorted((e1, e2) -> e1.compareTo(e2)).collect(Collectors.toList());
		result.setFaultNum(date.stream().map(key -> jsonObjectDecorator.getJSONArrayDecorator(key).getBigDecimal(0)).collect(Collectors.toList()));
		result.setFaultTime(date.stream().map(key -> jsonObjectDecorator.getJSONArrayDecorator(key).getBigDecimal(1)).collect(Collectors.toList()));
		result.setDate(date.stream().map(key -> flowDate(key, beforeFormat, afterFormat)).collect(Collectors.toList()));
		return result;
	}

	private List<GantryOrgFaultDto> initOrgFault(JSONObject jsonObject) {
		if(jsonObject == null) return Collections.emptyList();
		return jsonObject.keySet().stream().map(key -> {
			GantryOrgFaultDto dto = new GantryOrgFaultDto();
			dto.setName(key);
			dto.setNum(jsonObject.getBigDecimal(key));
			return dto;
		}).sorted((o1, o2) -> o2.getNum().compareTo(o1.getNum())).collect(Collectors.toList());
	}

	private List<GantryFaultTimeDto> initFaultTime(JSONObject jsonObject) {
		if(jsonObject == null) return Collections.emptyList();

		return jsonObject.keySet().stream().map(key -> {
			StringBuffer buffer = new StringBuffer() ;
			buffer.append(jsonObject.getJSONObject(key).getString("gantryName")).append("-")
					.append(jsonObject.getJSONObject(key).getString("sectionName")).append("段-")
					.append(jsonObject.getJSONObject(key).getString("orgName"));

			GantryFaultTimeDto dto = new GantryFaultTimeDto();
			dto.setName(buffer.toString());
			dto.setNum(jsonObject.getJSONObject(key).getBigDecimal("times") );

			buffer = null;
			return dto;
		}).sorted((o1, o2) -> o2.getNum().compareTo(o1.getNum())).collect(Collectors.toList());
	}

	private GantryTakeDeviceDto initDevice(JSONObject jsonObject) {
		if(jsonObject != null) {
			GantryTakeDeviceDto result = new GantryTakeDeviceDto();
			result.setDayFault(jsonObject.getBigDecimal("total"));
			result.setFaultTime(jsonObject.getBigDecimal("duration"));
			return result;
		}
		return null;
	}

	private GantryWeekTakeLineDto initWeekTakeLine(JSONObject jsonObject) {
		if(jsonObject != null) {
			SimpleDateFormat beforeFormat = new SimpleDateFormat(ElectromechanicalConstant.BEFORE_FORMAT_PHONE_CAR_FLOW_DAY);
			SimpleDateFormat afterFormat = new SimpleDateFormat(ElectromechanicalConstant.FORMAT_PHONE_CAR_FLOW_DAY);
			GantryWeekTakeLineDto result = new GantryWeekTakeLineDto();
			List<String> date = jsonObject.keySet().stream().map(key -> key).sorted((o1, o2) -> o1.compareTo(o2)).collect(Collectors.toList());
			result.setFlow(date.stream().map(key -> jsonObject.getJSONArray(key).getBigDecimal(0)).collect(Collectors.toList()));
			result.setTake(date.stream().map(key -> jsonObject.getJSONArray(key).getBigDecimal(1)).collect(Collectors.toList()));
			result.setDate(date.stream().map(key -> flowDate(key, beforeFormat, afterFormat)).collect(Collectors.toList()));
			return result;
		}
		return null;
	}

	private List<GantryOrgRateDto> initOrgRate(JSONObject jsonObject) {
		if(jsonObject == null) return Collections.emptyList();
		return jsonObject.keySet().stream().map(key -> {
			GantryOrgRateDto dto = new GantryOrgRateDto();
			dto.setName(key);
			dto.setNum(jsonObject.getBigDecimal(key));
			return dto;
		}).sorted((o1, o2) -> o2.getNum().compareTo(o1.getNum())).collect(Collectors.toList());
	}

	private List<GantryRateDto> initGantryRate(JSONObject jsonObject) {
		if(jsonObject == null) return Collections.emptyList();
		BigDecimal def = new BigDecimal(0);
		return jsonObject.keySet().stream().map(key -> {
			GantryRateDto dto = new GantryRateDto();
			StringBuffer buffer = new StringBuffer() ;
			buffer.append(jsonObject.getJSONObject(key).getString("gantryName")).append("-")
					.append(jsonObject.getJSONObject(key).getString("sectionName")).append("段-")
					.append(jsonObject.getJSONObject(key).getString("orgName"));

			dto.setName(buffer.toString());
			try {
				dto.setNum(jsonObject.getJSONObject(key).getBigDecimal("rate"));
			}catch(Exception e) {
				dto.setNum(def);
			}
			return dto;
		}).sorted((o1, o2) -> o2.getNum().compareTo(o1.getNum())).collect(Collectors.toList());
	}

	private GantryDayTakeDto initDayTake(JSONObject jsonObject) {
		if(jsonObject != null) {
			GantryDayTakeDto result = new GantryDayTakeDto();
			result.setDayTake(jsonObject.getBigDecimal("today_flow"));
			result.setWeekTakeRate(jsonObject.getBigDecimal("abnormal_rate"));
			return result;
		}
		return null;
	}

	private List<FlowDto> initFlows(JSONArray flowArray) {
		if(flowArray == null || flowArray.size() == 0) return new ArrayList<>();
		return IntStream.range(0, flowArray.size()).mapToObj(index -> {
			JSONObject jsonObject = flowArray.getJSONObject(index);
			FlowDto dto = new FlowDto();
			dto.setErrorRate(jsonObject.getDoubleValue("errorRate"));
			dto.setAbnormal(jsonObject.getBoolean("abnormal"));
			dto.setFlow(jsonObject.getIntValue("flow"));
			dto.setLevel(jsonObject.getIntValue("level"));
			dto.setReportFlow(jsonObject.getIntValue("reportFlow"));
			dto.setStatisticsDate(jsonObject.getString("statisticsDate"));
			return dto;
		}).collect(Collectors.toList());
	}

	private List<CameraDeviceDto> initCameras(JSONArray jsonArray) {
		if(jsonArray == null || jsonArray.size() == 0) return Collections.emptyList();
		return IntStream.range(0, jsonArray.size()).mapToObj(index -> {
			JSONObject cameraJson = jsonArray.getJSONObject(index);
			CameraDeviceDto camera = new CameraDeviceDto();
			camera.setName("抓拍" + cameraJson.getString("equipmentIp"));
			int state = cameraJson.getIntValue("state");
			camera.setStatus(state);
			camera.setFaultName(CameraFaultEnum.getByStatus(state).getFaultName());
			if(state != 0) {
				camera.setFaultTimeStart(cameraJson.getString("lastTime"));
				camera.setDuration(cameraJson.getString("duration"));
			}
			return camera;
		}).collect(Collectors.toList());
	}

	private String flowDate(String date, SimpleDateFormat beforeFormat, SimpleDateFormat format) {
		try {
			return format.format(beforeFormat.parse(date));
		} catch (Exception e) {
			System.out.println(date);
			throw new BusinessException("日期格式不支持");
		}
	}

	// 获取签名用头部
	private TreeMap<String, String> getSignHeader() {
		TreeMap<String, String> header = new TreeMap<>();
		header.put("appID", "APL");
		header.put("nonce", RandomStringUtils.randomAlphabetic(12));
		header.put("timestamp", DateFormatUtils.format(new Date(), "yyyyMMddHHmmss"));
		header.put("secretKey", "45d6a321-fcba-4d38-9595-c04ffe90a6c6");
		return header;
	}
}
