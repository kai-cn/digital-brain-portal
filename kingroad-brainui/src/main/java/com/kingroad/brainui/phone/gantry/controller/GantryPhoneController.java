package com.kingroad.brainui.phone.gantry.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import com.kingroad.brainui.utils.JsonObjectDecorator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.enums.CameraFaultEnum;
import com.kingroad.brainui.exception.BusinessException;
import com.kingroad.brainui.phone.gantry.dto.AbCarRankDto;
import com.kingroad.brainui.phone.gantry.dto.CameraDeviceDto;
import com.kingroad.brainui.phone.gantry.dto.CarUjDto;
import com.kingroad.brainui.phone.gantry.dto.FlowDto;
import com.kingroad.brainui.phone.gantry.dto.GantryCarDataDto;
import com.kingroad.brainui.phone.gantry.dto.GantryCarInfoDto;
import com.kingroad.brainui.phone.gantry.dto.GantryDayTakeDto;
import com.kingroad.brainui.phone.gantry.dto.GantryDto;
import com.kingroad.brainui.phone.gantry.dto.GantryFaultTimeDto;
import com.kingroad.brainui.phone.gantry.dto.GantryOrgFaultDto;
import com.kingroad.brainui.phone.gantry.dto.GantryOrgRateDto;
import com.kingroad.brainui.phone.gantry.dto.GantryRateDto;
import com.kingroad.brainui.phone.gantry.dto.GantryStaticDto;
import com.kingroad.brainui.phone.gantry.dto.GantryTakeAndRateDto;
import com.kingroad.brainui.phone.gantry.dto.GantryTakeDeviceDto;
import com.kingroad.brainui.phone.gantry.dto.GantryTakeFaultDto;
import com.kingroad.brainui.phone.gantry.dto.GantryTakeWeekFaultLineDto;
import com.kingroad.brainui.phone.gantry.dto.GantryWeekTakeLineDto;
import com.kingroad.brainui.phone.gantry.dto.SmallMarkDto;
import com.kingroad.brainui.resultutils.JsonResult;
@Api(tags = "移动端门架信息")
@RestController
@RequestMapping("phone/gantry")
public class GantryPhoneController {

	@Autowired
	private CacheUtil cache;
	
	@GetMapping("gantryList")
	@ApiOperation("列表_门架信息列表")
	public JsonResult<GantryStaticDto> gantryList(){
		JSONObject gantryJson = cache.getJsonByHash(ElectromechanicalConstant.GANTRY_HASH_CACHE_KEY);
		JSONObject gantryFlowJson = cache.getJsonByHash(ElectromechanicalConstant.GANTRY_FLOW);

		List<GantryDto> collect = gantryFlowJson.keySet().stream()
				.filter(key -> gantryJson.getJSONObject(key) != null)
				.map(key -> {
					JSONObject json = gantryFlowJson.getJSONObject(key);
					JSONObject jsonObject = gantryJson.getJSONObject(key);
					GantryDto dto = new GantryDto();
					dto.setCode(key);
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
		GantryStaticDto result = new GantryStaticDto();
		result.setGantrys(collect);
		result.setEtcGantryNum(collect.size());
		result.setFlowExceptionNum((int)collect.stream().filter(e -> e.getFlowStatus() == 1).count());
		result.setFulatNum((int)collect.stream().filter(e -> e.getDeviceStatus() == 1).count());
		result.setCameraNum((int)collect.stream().mapToInt(e -> e.getCameras().size()).sum());
		//统计门架故障总数
		result.setSumNum((int)collect.stream().filter(e -> e.getFlowStatus()==1 || e.getDeviceStatus() == 1).count());
		return JsonResult.ok(result);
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
}
