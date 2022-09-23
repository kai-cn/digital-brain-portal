package com.kingroad.brainui.phone.help.controller;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.api.miniprogram.client.ITxMapService;
import com.kingroad.brainui.api.rescue.client.IRescueService;
import com.kingroad.brainui.api.rescue.dto.LineInfoDto;
import com.kingroad.brainui.api.rescue.dto.RescueInfoDto;
import com.kingroad.brainui.api.rescue.dto.TrackDto;
import com.kingroad.brainui.api.rescue.util.RescueSignUtil;
import com.kingroad.brainui.api.tVehicleWaste.dto.LatLngDto;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.enums.RescueTrackEnum;
import com.kingroad.brainui.exception.BusinessException;
import com.kingroad.brainui.pc.trafficIncident.dto.TrafficIncidentInfoDto;
import com.kingroad.brainui.pc.trafficIncident.dto.TrafficIncidentListDto;
import com.kingroad.brainui.pc.trafficIncident.dto.TrafficIncidentParam;
import com.kingroad.brainui.pc.trafficIncident.service.TrafficIncidentService;
import com.kingroad.brainui.phone.help.client.IHenDaService;
import com.kingroad.brainui.phone.help.dto.HitchDto;
import com.kingroad.brainui.phone.help.dto.HitchIngDto;
import com.kingroad.brainui.phone.help.dto.HitchOrderInfoDto;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.utils.DateTimeUtil;
import com.kingroad.brainui.utils.EncryptUtils;
import com.kingroad.brainui.utils.GPSUtil;
import com.kingroad.brainui.utils.TxMapUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
@Api(tags = "移动端救援控制器")
@RestController
@RequestMapping("phone/hitch")
public class HitchController {

	@Autowired
	private CacheUtil cache;

	@Autowired
    private ITxMapService txMapService;

	@Autowired
    private IRescueService rescueService;

	@Autowired
	private IHenDaService henDaService;

	@Autowired
	private TrafficIncidentService trafficIncidentService;

	@Value("${hengda.appid}")
	private String appid;

	@Value("${hengda.secret}")
	private String secretKey;

	@GetMapping("hitchIngList")
	@ApiOperation("详情_当前救援信息列表详情")
	public JsonResult<HitchIngDto> getHitchIng(){
		return JsonResult.ok(getHitchIngDto1());
	}

	/**
	 * 获取救援信息列表详情
	 * @return
	 */
	@Deprecated
	public HitchIngDto getHitchIngDto() {
		JSONObject helpJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_HELP_INFO);
		TreeMap<String, Object> param = new TreeMap<>();
        param.put("time", System.currentTimeMillis());
        JSONObject hitchJson = RescueSignUtil.parseResponseToJsonObject(rescueService.getAllRescueList(RescueSignUtil.sign(param)));
        JSONArray jsonArray = hitchJson.getJSONArray("data");
		Set<String> keySet = helpJson.keySet();
		Set<String> noSet = new HashSet<>();
		List<HitchDto> collect = IntStream.range(0, jsonArray.size()).filter(i -> {
			JSONObject jsonObject = jsonArray.getJSONObject(i);
			String no = jsonObject.getString("rescueno");
			if(noSet.contains(no)) {
				return false;
			}
			noSet.add(no);
			return keySet.contains(no);
		}).mapToObj(i -> {
			JSONObject jsonObject = jsonArray.getJSONObject(i);

			HitchDto dto = new HitchDto();
			String no = jsonObject.getString("rescueno");
			JSONObject jsonObject2 = helpJson.getJSONObject(no);
			dto.setCode(no);
			dto.setLongitude(jsonObject2.getString("longitude"));
			dto.setLatitude(jsonObject2.getString("latitude"));
			dto.setLocation(jsonObject.getString("location"));
			dto.setStatus(jsonObject.getString("statusname"));
			dto.setTime(jsonObject.getString("created"));
			dto.setType(jsonObject.getString("rescuetype"));
			return dto;
		}).filter(e -> e.getLatitude() != null && e.getLongitude() != null).collect(Collectors.toList());
		HitchIngDto result = new HitchIngDto();
		result.setNum(collect.size());
		result.setHitchs(collect);
		return result;
	}

	private HitchIngDto getHitchIngDto1() {
		HitchIngDto hitchIngDto = new HitchIngDto();
		JSONObject helpJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_HELP_INFO);
		JSONObject helpDetailJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_OTHERS_HITCH_LST);
		if(helpJson == null) {
			hitchIngDto.setHitchs(Collections.emptyList());
			hitchIngDto.setNum(0);
		}else {
			Set<String> keySet = helpJson.keySet();
			List<HitchDto> collect = helpDetailJson.keySet().stream()
					.filter(key -> keySet.contains(helpDetailJson.getJSONObject(key).getString("rescueno"))).map(key -> {
				HitchDto dto = new HitchDto();
				JSONObject jsonObject = helpDetailJson.getJSONObject(key);
				dto.setCode(key);
				dto.setLongitude(jsonObject.getString("longitude"));
				dto.setLatitude(jsonObject.getString("latitude"));
				dto.setLocation(jsonObject.getString("location"));
				dto.setStatus(jsonObject.getString("statusname"));
				dto.setTime(jsonObject.getString("created"));
				dto.setType(jsonObject.getString("rescuetype"));
				return dto;
			}).collect(Collectors.toList());
			hitchIngDto.setHitchs(collect);
			hitchIngDto.setNum(collect.size());
		}
		return hitchIngDto;
	}

	/*@GetMapping("detail/{code}")
	@ApiOperation("详情_救援信息详情 - 旧")
	public JsonResult<RescueInfoDto> getHitchDetail(@NotEmpty @PathVariable("code") String code){
		return JsonResult.ok(getRescueInfoDto1(code));
	}*/

	@GetMapping("detail")
	@ApiOperation("详情_救援信息详情 - pc事故弹窗逻辑")
	public JsonResult<TrafficIncidentInfoDto> getHitchDetail(@Validated TrafficIncidentParam param){
		TrafficIncidentInfoDto trafficIncident = trafficIncidentService.getTrafficIncident(param);
		if(trafficIncident == null){
			return JsonResult.error("交通事件缓存已失效");
		}

		/*
		//格式化app时间
		List<DispatchDto> dispathList = trafficIncident.getDispath();
		if(CollectionUtil.isNotEmpty(dispathList)){
			String created = dispathList.get(0).getCreated();
			DateTime dateTime = DateUtil.parse(created, "yyyy-MM-dd HH:ss:mm");
			String newCreated = DateUtil.format(dateTime, "yyyy年MM月dd日 HH时ss分mm秒");
			dispathList.get(0).setCreated(newCreated);
		}*/

		return JsonResult.ok(trafficIncident);
	}

	@GetMapping("getAccidentList")
	@ApiOperation("获取事故点集合")
	public JsonResult<List<TrafficIncidentListDto>> getAccidentList(){
		List<TrafficIncidentListDto> trafficIncident = trafficIncidentService.getTrafficIncident();
		trafficIncident.removeIf(e -> !"14".equals(e.getAlarmType()));
		return JsonResult.ok(trafficIncident);
	}

	public RescueInfoDto getRescueInfoDto1(String code) {
		JSONObject helpDetailJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_OTHERS_HITCH_LST);
		JSONObject json = helpDetailJson.getJSONObject(code);
		if(json == null) {
			throw new BusinessException("该订单正在接警中");
		}
		JSONObject jsonDetail = json.getJSONObject("detail");
		if(jsonDetail == null) {
			throw new BusinessException("该订单正在接警中");
		}
		RescueInfoDto info = jsonDetail.toJavaObject(RescueInfoDto.class);
		info.setLongitude(json.getString("longitude"));
		info.setLatitude(json.getString("latitude"));
		if(!"进行中".equals(info.getStatusname())) {
    		throw new BusinessException("该订单正在接警中");
    	}
		JSONArray trackArray = jsonDetail.getJSONArray("track");
		int size = trackArray.size();
    	if(trackArray == null || size == 0) {
    		throw new BusinessException("该订单正在接警中");
    	}
    	long count = IntStream.range(0, size).filter(i -> {
    		return trackArray.getJSONObject(i).getString("uploadtime") != null;
    	}).count();
    	info.setStatusname(trackArray.getJSONObject((int)count - 1).getString("trackname"));
    	info.setLocation(json.getString("location"));
    	/** 添加逻辑： 事故点 - 救援队位置点 生成路线集合 */
        initLineInfo(info);
        return info;
	}


	/**
	 * 获取救援详情
	 * @return
	 */
	@Deprecated
	public RescueInfoDto getRescueInfoDto(String code) {
		TreeMap<String, Object> param = new TreeMap<>();
        param.put("time", System.currentTimeMillis());
        JSONObject hitchJson = RescueSignUtil.parseResponseToJsonObject(rescueService.getAllRescueList(RescueSignUtil.sign(param)));
        JSONArray jsonArray = hitchJson.getJSONArray("data");
        HitchOrderInfoDto orderInfo = IntStream.range(0, jsonArray.size()).filter(i -> {
        	return code.equals(jsonArray.getJSONObject(i).getString("rescueno"));
        }).mapToObj(i -> {
        	JSONObject jsonObject = jsonArray.getJSONObject(i);
        	HitchOrderInfoDto dto = new HitchOrderInfoDto();
        	String location = jsonObject.getString("location");
        	dto.setLocation(location);
        	dto.setDirection(jsonObject.getString("directionno"));
        	dto.setRoadCode(jsonObject.getString("roadcode"));
        	dto.setBerescuedid(jsonObject.getString("berescuedid"));
        	dto.setRescueid(jsonObject.getString("rescueid"));
        	return dto;
        }).findFirst().orElseThrow(() -> new BusinessException("该订单正在接警中"));
        param.clear();
        param.put("rescueid", orderInfo.getRescueid());
        param.put("berescuedid", orderInfo.getBerescuedid());
        try {
        	JSONObject detailJson = RescueSignUtil.parseResponseToJsonObject(rescueService.getRescueInfoV1(RescueSignUtil.sign(param)));
        	JSONObject jsonObject = detailJson.getJSONObject("data");
        	RescueInfoDto info = jsonObject.toJavaObject(RescueInfoDto.class);
        	if(!"进行中".equals(info.getStatusname())) {
        		throw new BusinessException();
        	}
        	JSONArray trackArr = jsonObject.getJSONArray("track");
        	int size = trackArr.size();
        	if(trackArr == null || trackArr.size() == 0) {
        		throw new BusinessException("该订单正在接警中");
        	}
        	long count = IntStream.range(0, size).filter(i -> {
        		return trackArr.getJSONObject(i).getString("uploadtime") != null;
        	}).count();
        	info.setStatusname(trackArr.getJSONObject((int)count - 1).getString("trackname"));
        	JSONObject helpJson = cache.getJsonByHashCache(ElectromechanicalConstant.CACHE_HELP_INFO, code);
        	initInfoLatLon(info, helpJson, orderInfo);
        	/** 添加逻辑： 事故点 - 救援队位置点 生成路线集合 */
            initLineInfo(info);
            return info;
        }catch(Exception e) {
        	throw new BusinessException("救援订单尚在接警中或已结束");
        }
	}

	/**
	 * 初始化详情的经纬度
	 * @param info
	 * @param helpJson
	 * @param orderInfo
	 */
	private void initInfoLatLon(RescueInfoDto info, JSONObject helpJson, HitchOrderInfoDto orderInfo) {
		String location = orderInfo.getLocation();
		int index = -2;
		index = location.indexOf("K");
		if(index == -2) {
			index = location.indexOf("k");
		}
		try {
			String sake = location.substring(index + 1).replace("+", ".");
			Map<String, String> map = new HashMap<>();
	        map.put("layerName", "rdlinelong");
	        map.put("filter", "lxbh='" + orderInfo.getRoadCode() + "'  and gxfx = '" + orderInfo.getDirection() + "'");
	        map.put("m", sake);
	        Calendar calendar = Calendar.getInstance();
			SimpleDateFormat format = new SimpleDateFormat("yyyyMMddHHmmss");
		    String timestamp = format.format(new Date());
			String nonce = String.valueOf(calendar.getTimeInMillis());//随机字符串
			String signature = EncryptUtils.getCiphertext(appid, secretKey, nonce, timestamp);
			JSONObject lonLatByPos = henDaService.getLonLatByPos(JSONObject.toJSONString(map), appid, nonce, signature, timestamp);
			JSONObject jsonObject = lonLatByPos.getJSONObject("data");
			info.setLatitude(jsonObject.getString("y"));
        	info.setLongitude(jsonObject.getString("x"));
		}catch(Exception e) {
			info.setLatitude(helpJson.getString("latitude"));
        	info.setLongitude(helpJson.getString("longitude"));
		}
		info.setLocation(location);
	}

	private void initLineInfo(RescueInfoDto result) {
        //获取救援状态
        String helpStatus = result.getStatusname();
        //根据状态判断救援详情中的列表信息下标
        RescueTrackEnum rte = RescueTrackEnum.getByStatusName(helpStatus);
        if (rte == null) {
            return;
        }
        initLineInfoData(rte, result);
    }

	private void initLineInfoData(RescueTrackEnum rte, RescueInfoDto result) {
        Integer lineStatus = rte.getLineStatus();
        result.setStatus(lineStatus);
        result.setStatusIndex(rte.getIndex());
        switch (lineStatus) {
            case 0://展示距离与时间以及路线
                initLine(rte, result);
                BigDecimal bigDecimal = new BigDecimal(1);
                String startLat = result.getStartLat();
                String startLon = result.getStartLon();
                if(startLon == null || startLat == null || new BigDecimal(startLat).compareTo(bigDecimal) < 0
                		|| new BigDecimal(startLon).compareTo(bigDecimal) < 0) {
                	result.setShowLineStatus("1");
                }else if(result.getPolyline() == null) {
                	result.setShowLineStatus("2");
                }else {
                	result.setShowLineStatus("0");
                }
                break;
            case 2://展示救援总耗时
                initTotalTime(result);
                break;
                default:
                	result.setShowLineStatus("0");
        }
    }

	private void initTotalTime(RescueInfoDto result) {
        Integer startIndex = RescueTrackEnum.accept.getIndex();
        Integer endIndex = RescueTrackEnum.end.getIndex();
        List<TrackDto> tracks = result.getTrack();
        TrackDto startDto = tracks.get(startIndex);
        TrackDto endDto = tracks.get(endIndex);
        String startTimeStr = startDto.getUploadtime();
        String endTimeStr = endDto.getUploadtime();
        LocalDateTime startLocalDateTime = DateTimeUtil.getLocalDateTimeByStr(startTimeStr, ElectromechanicalConstant.FULL_DATE_TIME_FORMAT);
        LocalDateTime endLocalDateTime = DateTimeUtil.getLocalDateTimeByStr(endTimeStr, ElectromechanicalConstant.FULL_DATE_TIME_FORMAT);
        long minutes = Duration.between(startLocalDateTime, endLocalDateTime).toMinutes();
        StringBuffer sb = new StringBuffer();
        if (minutes / 60 > 0) {
            sb.append(minutes / 60).append("小时");
        }
        sb.append(minutes % 60).append("分钟");
        result.setTotalTime(sb.toString());
        result.setShowLineStatus("0");
    }

    private void initLine(RescueTrackEnum rte, RescueInfoDto result) {
        LineInfoDto lineInfoDto = new LineInfoDto();
        List<LineInfoDto> list = new ArrayList<>(1);
        list.add(lineInfoDto);
        List<TrackDto> tracks = result.getTrack();
        //获取状态下标下的坐标点
        TrackDto track = tracks.get(rte.getIndex());
        String startLat = track.getLatitude();
        String startLon = track.getLongitude();
        result.setStartLat(startLat);
        result.setStartLon(startLon);
        //根据两点距离向腾讯地图请求经纬度数据
        TreeMap<String, String> sigParam = new TreeMap<>();
        double[] fromArr = GPSUtil.gps84_To_Gcj02(Double.valueOf(startLat), Double.valueOf(startLon));
        double[] toArr = GPSUtil.gps84_To_Gcj02(Double.valueOf(result.getLatitude()), Double.valueOf(result.getLongitude()));
        String from = fromArr[0] + "," + fromArr[1];
        String to = toArr[0] + "," + toArr[1];
        sigParam.put("from", from);
        sigParam.put("to", to);
        try {
            JSONObject lngLat = txMapService.getLngLat(from, to, TxMapUtil.getKey(), TxMapUtil.sig(sigParam));
            int intValue = lngLat.getIntValue("status");
            if (intValue != 0) {
                throw new BusinessException();
            }
            JSONObject routeJson = lngLat.getJSONObject("result").getJSONArray("routes").getJSONObject(0);
            BigDecimal distance = routeJson.getBigDecimal("distance").divide(new BigDecimal(1000), 1, RoundingMode.HALF_UP);
            int duration = routeJson.getIntValue("duration");
            result.setDistance(distance);
            StringBuffer sb = new StringBuffer();
            if (duration / 60 > 0) {
                sb.append(duration / 60).append("小时");
            }
            sb.append(duration % 60).append("分钟");
            result.setArriveTime(sb.toString());
            //获取坐标点
            JSONArray jsonArray = routeJson.getJSONArray("polyline");
            int size = jsonArray.size();
            List<LatLngDto> lineList = new ArrayList<>(size / 2);
            lineInfoDto.setPoints(lineList);
            double lastLat = 0;
            double lastLon = 0;
            for (int i = 0; i < size / 2; i++) {
                LatLngDto latLngDto = new LatLngDto();
                lineList.add(latLngDto);
                if (i == 0) {
                    lastLat = jsonArray.getDoubleValue(i * 2);
                    lastLon = jsonArray.getDoubleValue(i * 2 + 1);
                } else {
                    lastLat = lastLat + jsonArray.getDoubleValue(i * 2) / 1000000;
                    lastLon = lastLon + jsonArray.getDoubleValue(i * 2 + 1) / 1000000;
                }
                double[] gcj02_To_Gps84 = GPSUtil.gcj02_To_Gps84(lastLat, lastLon);
                latLngDto.setLatitude(GPSUtil.retain6(gcj02_To_Gps84[0]) + "");
                latLngDto.setLongitude(GPSUtil.retain6(gcj02_To_Gps84[1]) + "");
            }
            result.setPolyline(list);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
