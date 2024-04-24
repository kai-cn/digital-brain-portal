package com.kingroad.brainui.web.video.controller;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.api.rescue.client.IRescueService;
import com.kingroad.brainui.api.rescue.util.RescueSignUtil;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.exception.BusinessException;
import com.kingroad.brainui.exception.ResultDataNotFoundException;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.utils.GPSUtil;
import com.kingroad.brainui.utils.HikvisionUtils;
import com.kingroad.brainui.utils.VideoUrlChangeUtil;
import com.kingroad.brainui.web.crosscache.dto.LngLatDto;
import com.kingroad.brainui.web.video.dto.*;
import com.kingroad.brainui.web.video.entity.VideoPropertiesEntity;
import com.kingroad.brainui.web.video.service.ICameraQueryService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import shz.ToList;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

@Slf4j
@Api(tags = "视频控制器")
@RestController
@RequestMapping("video")
public class VideoController {

	@Resource
	private CacheUtil cache;

	@Resource
	private VideoPropertiesEntity entity;

	@Resource
	private ICameraQueryService cameraQueryService;

	@Resource
	private IRescueService rescueService;

	@Value("${tunnel.flag}")
	private boolean tunnelFlag;

	@Value("${https.used}")
	private Boolean httpsUsed;

	@Value("${tunnel.url}")
	private String tunnelUrl;

	@Resource
	private VideoUrlChangeUtil videoUrlChangeUtil;

	@GetMapping("videoData")
	@ApiOperation("详情_收费站视频信息")
	public JsonResult<VideoResultDto> getVideoData(@Validated VideoQueryDto dto) {
		/* 拿取对应的收费站信息 */
		JSONObject tollCacheJson = cache.getJsonByHashCache(ElectromechanicalConstant.TOLL_HASH_CACHE_KEY,
				dto.getCode());
		/* 获取主键信息 */
		String tollKey = tollCacheJson.getString(ElectromechanicalConstant.TOLL_CACHE_KEY_NAME);
		/* 根据主键信息获取收费站信息 */
		JSONObject tollInfoJson = cache.getJsonByHashCache(ElectromechanicalConstant.CACHE_TOLLAGE_INFO, tollKey);
		Integer location = dto.getLocation();
		Integer streamType = dto.getStreamType();
		String video;
		if (location == null || location != 2) {
			video = "LEFT_VIDEO_URL";
		} else {
			video = "RIGHT_VIDEO_URL";
		}
		if (streamType == null || (streamType != 1 && streamType != 2)) {
			streamType = ElectromechanicalConstant.VIDEO_CLEAR_TYPE;
		}
		String videoId = tollInfoJson.getString(video);
		String videoUrlResult = getHkVideoSurveillance(videoId, entity.getDefaultLeftId(), streamType);
		videoUrlResult = videoUrlChangeUtil.changeUrl(videoUrlResult);
		VideoResultDto result = new VideoResultDto();
		result.setStreamType(streamType);
		result.setVideoUrl(videoUrlResult);
		result.setTollCode(dto.getCode());
		return JsonResult.ok(result);
	}

	@GetMapping("videoDataWs")
	@ApiOperation("详情_收费站视频信息")
	public JsonResult<VideoResultDto> getVideoDataWs(@Validated VideoQueryDto dto) {
		/* 拿取对应的收费站信息 */
		JSONObject tollCacheJson = cache.getJsonByHashCache(ElectromechanicalConstant.TOLL_HASH_CACHE_KEY,
				dto.getCode());
		/* 获取主键信息 */
		String tollKey = tollCacheJson.getString(ElectromechanicalConstant.TOLL_CACHE_KEY_NAME);
		/* 根据主键信息获取收费站信息 */
		JSONObject tollInfoJson = cache.getJsonByHashCache(ElectromechanicalConstant.CACHE_TOLLAGE_INFO, tollKey);
		Integer location = dto.getLocation();
		Integer streamType = dto.getStreamType();
		String video;
		if (location == null || location != 2) {
			video = "LEFT_VIDEO_URL";
		} else {
			video = "RIGHT_VIDEO_URL";
		}
		if (streamType == null || (streamType != 1 && streamType != 2)) {
			streamType = ElectromechanicalConstant.VIDEO_CLEAR_TYPE;
		}
		String videoId = tollInfoJson.getString(video);
		String videoUrlResult = getHkVideoSurveillanceWs(videoId, streamType);
		videoUrlResult = videoUrlChangeUtil.changeUrl(videoUrlResult);
		VideoResultDto result = new VideoResultDto();
		result.setStreamType(streamType);
		result.setVideoUrl(videoUrlResult);
		result.setTollCode(dto.getCode());
		return JsonResult.ok(result);
	}

	private String getHkVideoSurveillance(String videoId, String defaultVideoId, int streamType) {
		JSONObject jsonBody = new JSONObject();
		jsonBody.put("cameraIndexCode", videoId);
		jsonBody.put("streamType", streamType);
		jsonBody.put("protocol", "hls");
		jsonBody.put("transmode", 1);
		jsonBody.put("expand", "systemformat=rtp&videotype=h264&transcode=1&audiotype=aac");
		HikvisionUtils.initArtemisConfig(entity);
		try {
			String result = HikvisionUtils.getHikvisionData("/artemis/api/video/v1/cameras/previewURLs",
					jsonBody.toString(), entity.getScheme());
			if (StringUtils.isNotBlank(result)) {
				JSONObject resultData = JSONObject.parseObject(result);
				String url = resultData.getJSONObject("data").getString("url");
				return tunnelFlag ? url.replace("http://36.200.10.3:22333", this.tunnelUrl) : url;
			}
			return null;
		} catch (Exception e) {
			return null;
		}
	}

	private String getHkVideoSurveillanceWs(String videoId, int streamType) {
		JSONObject jsonBody = new JSONObject();
		jsonBody.put("cameraIndexCode", videoId);
		jsonBody.put("streamType", streamType);
		if(httpsUsed)
		{
			jsonBody.put("protocol", "wss");
		}else {
			jsonBody.put("protocol", "ws");
		}
		jsonBody.put("transmode", 1);
		jsonBody.put("expand", "systemformat=rtp&videotype=h264&transcode=1&audiotype=aac");
		HikvisionUtils.initArtemisConfig(entity);
		try {
			String result = HikvisionUtils.getHikvisionData("/artemis/api/video/v1/cameras/previewURLs",
					jsonBody.toString(), entity.getScheme());
			if (StringUtils.isNotBlank(result)) {
				JSONObject resultData = JSONObject.parseObject(result);
                return resultData.getJSONObject("data").getString("url");
			}
			return null;
		} catch (Exception e) {
			return null;
		}
	}

	/**
	 * 测试获取历史视频
	 * @param videoId deviceId
	 * @return str
	 */
	private String getHisVideoUrl(String videoId) {
		JSONObject jsonBody = new JSONObject();
		jsonBody.put("cameraIndexCode", videoId);
		jsonBody.put("beginTime", "2023-11-13T00:00:00.000+08:00");
		jsonBody.put("endTime", "2023-11-15T00:00:00.000+08:00");
		jsonBody.put("protocol", "hls");
		jsonBody.put("expand", "transcode=0");
		HikvisionUtils.initArtemisConfig(entity);
		try {
			String result = HikvisionUtils.getHikvisionData("/artemis/api/video/v1/cameras/playbackURLs",
					jsonBody.toString(), entity.getScheme());
			if (StringUtils.isNotBlank(result)) {
				JSONObject resultData = JSONObject.parseObject(result);
				String url = resultData.getJSONObject("data").getString("url");
				log.info(resultData.getJSONObject("data").toJSONString());
				return url;
			}
			return null;
		} catch (Exception e) {
			return null;
		}
	}

	@GetMapping("videoInfo")
	@ApiOperation("详情_摄像头视频地址详情")
	public JsonResult<VideoInfoDto> getVideoInfo(VideoInfoQueryDto dto) {
		Integer streamType = dto.getStreamType();
		if (streamType == null || (streamType != 0 && streamType != 1)) {
			streamType = 1;
		}
		String deviceId = dto.getDeviceId();
		if(1 == streamType)
		{
			JSONObject json = cache.getJsonByHashCache(ElectromechanicalConstant.MONITOR_RESOURCE_CACHE, deviceId);
			if(null != json)
			{
				Integer temp = json.getInteger("streamType");
				if(null != temp)
				{
					streamType = temp;
				}
			}
		}
		VideoInfoDto videoInfoDto = new VideoInfoDto();
		videoInfoDto.setDeviceId(deviceId);
		videoInfoDto.setStreamType(streamType);
		String url = getHkVideoSurveillance(deviceId, entity.getDefaultLeftId(), streamType);
		url = videoUrlChangeUtil.changeUrl(url);
		videoInfoDto.setUrl(url);
		return JsonResult.ok(videoInfoDto);
	}

	@GetMapping("videoInfoWs")
	@ApiOperation("详情_摄像头视频地址详情")
	public JsonResult<VideoInfoDto> getVideoInfoWs(VideoInfoQueryDto dto) {
		Integer streamType = dto.getStreamType();
		if (streamType == null || (streamType != 0 && streamType != 1)) {
			streamType = 1;
		}
		String deviceId = dto.getDeviceId();
		if(1 == streamType)
		{
			JSONObject json = cache.getJsonByHashCache(ElectromechanicalConstant.MONITOR_RESOURCE_CACHE, deviceId);
			if(null != json)
			{
				Integer temp = json.getInteger("streamType");
				if(null != temp)
				{
					streamType = temp;
				}
			}
		}
		VideoInfoDto videoInfoDto = new VideoInfoDto();
		videoInfoDto.setDeviceId(deviceId);
		videoInfoDto.setStreamType(streamType);
//		String url = getHisVideoUrl(deviceId);
		String url = getHkVideoSurveillanceWs(deviceId, streamType);
		url = videoUrlChangeUtil.changeUrl(url);
		videoInfoDto.setUrl(url);
		return JsonResult.ok(videoInfoDto);
	}

	public String getHkVideoPicUrl(String deviceId) {
		JSONObject jsonBody = new JSONObject();
		jsonBody.put("pageNo", 1);
		jsonBody.put("pageSize", 10);
		JSONArray jsonArray = new JSONArray();
		jsonArray.add(deviceId);
		jsonBody.put("indexCodes", jsonArray);
		HikvisionUtils.initArtemisConfig(entity);
		try {
			String result = HikvisionUtils.getHikvisionData("/artemis/api/v1/vqd/list", jsonBody.toString(),
					entity.getScheme());
			if (StringUtils.isNotBlank(result)) {
				JSONObject resultData = JSONObject.parseObject(result);
				return resultData.getJSONObject("data").getJSONArray("list").getJSONObject(0).getString("picUrl");
			}
			return null;
		} catch (Exception e) {
			return null;
		}
	}

	@GetMapping("getAlarmCameras")
	@ApiOperation("列表_获取告警摄像头")
	public JsonResult<AlarmCameras> getAlarmCameras(String code) {

		/* 查询是否有指定的拥堵路段, 如果有指定拥堵路段, 查询拥堵路段对应的摄像头列表 并直接返回 start */
		JSONObject obj = StringUtils.isEmpty(code) ? null
				: cache.getJsonByHashCache(ElectromechanicalConstant.CACHE_GD_YD, code);
		if (obj != null) {
			// 提取坐标
			List<LngLatDto> points = new ArrayList<>(2);
			LngLatDto startPoint = getGdLngLat(obj.getString("startPoint"));
			if (startPoint != null) {
				points.add(startPoint);
			}
			LngLatDto endPoint = getGdLngLat(obj.getString("endPoint"));
			if (endPoint != null) {
				points.add(endPoint);
			}
			// 获取摄像头数据
			List<CameraResultDto> cameraList = points.isEmpty() ? Collections.emptyList()
					: cameraQueryService.batch(points);

			AlarmCameras alarmCameras = new AlarmCameras();
			alarmCameras.setCode(code);
			List<String> ids = ToList.collect(cameraList.stream().map(CameraResultDto::getDeviceId));
			alarmCameras.setVideoList(covertCameraIds(ids));

			return JsonResult.ok(alarmCameras);
		}
		/* 如果有指定拥堵路段,查询拥堵路段对应的摄像头列表 并直接返回 end */

		/* 轮询查询 拥堵路段 (一条条查询,返回第一条不为空的摄像头数据 和 它的code) start */
		List<Integer> states = Arrays.asList(2, 3, 4);
		JSONObject obj2 = cache.getJsonByHash(ElectromechanicalConstant.CACHE_AREA_PUB);
		List<JSONObject> list = obj2.keySet().stream().map(key -> {
			JSONObject jo = obj2.getJSONObject(key);
			jo.put("code", key);
			return jo;
		}).filter(jo -> states.contains(jo.getInteger("state"))).collect(Collectors.toList());
		for (JSONObject jo : list) {

			// 获取首尾经纬度
			List<LngLatDto> points = new ArrayList<>(2);
			LngLatDto startPoint = getGdLngLat(jo.getString("startPoint"));
			LngLatDto endPoint = getGdLngLat(jo.getString("endPoint"));
			if (startPoint == null || endPoint == null) {
				continue;
			}
			points.add(startPoint);
			points.add(endPoint);

			// 查询摄像头列表,如果不为空直接返回
			List<CameraResultDto> cameraList = cameraQueryService.batch(points);
			if (!cameraList.isEmpty()) {
				AlarmCameras alarmCameras = new AlarmCameras();
				alarmCameras.setCode(jo.getString("code"));
				List<String> ids = ToList.collect(cameraList.stream().map(CameraResultDto::getDeviceId));
				alarmCameras.setVideoList(covertCameraIds(ids));
				return JsonResult.ok(alarmCameras);
			}
		}
		/* 轮询查询 拥堵路段 (一条条查询,返回第一条不为空的摄像头数据 和 它的code) end */

		/* 轮询查询 收费站预警 (一条条查询,返回第一条不为空的摄像头数据 和 不返回code) start */
		// 预警收费站信息
		JSONObject rampJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_TOLL_RAMP_CON_RANK);
		// 数据格式转换，根据拥堵长度排序
		JSONObject tollInfoJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_TOLLAGE_INFO);
		if (rampJson != null) {
			List<JSONObject> tollList = rampJson.keySet().stream().sorted((key1, key2) -> {
				int i = rampJson.getJSONObject(key1).getIntValue("congestLength");
				int j = rampJson.getJSONObject(key2).getIntValue("congestLength");
				return i - j;
			}).map(tollInfoJson::getJSONObject).collect(Collectors.toList());

			// 获取第一个有摄像头的收费站信息，封装结果返回
			for (JSONObject jsonObject : tollList) {
				String left = jsonObject.getString("LEFT_VIDEO_URL");
				String right = jsonObject.getString("RIGHT_VIDEO_URL");
				if (StringUtils.isBlank(left) && StringUtils.isBlank(right)) {
					continue;
				}
				AlarmCameras alarmCameras = new AlarmCameras();
				List<String> ids = new ArrayList<>(2);
				if (StringUtils.isNotBlank(right)) {
					ids.add(right);
				}
				if (StringUtils.isNotBlank(left)) {
					ids.add(left);
				}
				alarmCameras.setVideoList(covertCameraIds(ids));
				return JsonResult.ok(alarmCameras);
			}
		}
		/* 轮询查询 收费站预警 (一条条查询,返回第一条不为空的摄像头数据 和 不返回code) end */

		// 最终方案显示 返回收费站流量排名前五的 收费站 外场和内场 摄像头数据
		return getTopTollFlowCameras(tollInfoJson);

	}

	@GetMapping("getInitAlarmCameras")
	@ApiOperation("列表_获取初始化告警摄像头")
	public JsonResult<AlarmCameras> getInitAlarmCameras() {
		JSONObject tollInfoJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_TOLLAGE_INFO);
		return getTopTollFlowCameras(tollInfoJson);
	}

	/**
	 * 云台控制
	 * @param dto dto
	 * @return json
	 */
	@GetMapping("/ptzsVideo")
	@ApiOperation("云台控制")
	public JsonResult<?> ptzsVideo(VideoPtzsDto dto) {
		JSONObject jsonBody = JSONObject.parseObject(JSONObject.toJSONString(dto));
		HikvisionUtils.initArtemisConfig(entity);
		try {
			String result = HikvisionUtils.getHikvisionData("/artemis/api/video/v1/ptzs/controlling",
					jsonBody.toString(), entity.getScheme());
			if (StringUtils.isNotBlank(result)) {
				JSONObject resultData = JSONObject.parseObject(result);
				return JsonResult.ok(resultData);
			}
			return null;
		} catch (Exception e) {
			return null;
		}
	}

	/**
	 * 查询预制点
	 * @param cameraIndexCode code
	 * @return json
	 */
	@GetMapping("/presetsSea")
	@ApiOperation("云台控制")
	public JsonResult<?> presetsSea(String cameraIndexCode) {
		JSONObject jsonBody = new JSONObject();
		jsonBody.put("cameraIndexCode", cameraIndexCode);
		HikvisionUtils.initArtemisConfig(entity);
		try {
			String result = HikvisionUtils.getHikvisionData("/artemis/api/video/v1/presets/searches",
					jsonBody.toString(), entity.getScheme());
			if (StringUtils.isNotBlank(result)) {
				JSONObject resultData = JSONObject.parseObject(result);
				return JsonResult.ok(resultData);
			}
			return null;
		} catch (Exception e) {
			return null;
		}
	}

	/**
	 * 返回收费站流量排名前五的 收费站 外场和内场 摄像头数据
	 *
	 * @param tollInfoJson json
	 * @return jsonResult
	 */
	private JsonResult<AlarmCameras> getTopTollFlowCameras(JSONObject tollInfoJson) {
		// 获取收费站流量排行信息
		JSONObject tollObject = cache.getJsonByHashCache(ElectromechanicalConstant.CACHE_FLOW_RANK,
				ElectromechanicalConstant.FLOW_TYPE_TOLL_CACHE_KEY_NAME);
		JSONArray arr = tollObject == null ? null : tollObject.getJSONArray("total");
		if (arr != null) {
			// 获取前5个收费站，封装收费站摄像头id结果返回
			int n = Math.min(arr.size(), 5);
			List<String> ids = new ArrayList<>(n * 2);
			for (int i = 0; i < n; i++) {
				// 根据流量中的收费站code值查找收费站信息
				JSONObject toll = cache.getJsonByHashCache(ElectromechanicalConstant.TOLL_HASH_CACHE_KEY,
						arr.getJSONObject(i).getString("code"));
				// 根据收费站国编信息拿取收费站详情信息
				JSONObject tollInfo = tollInfoJson.getJSONObject(toll.getString("stateCode"));
				// 获取摄像头左右id，封装进结果集中
				String left = tollInfo.getString("LEFT_VIDEO_URL");
				String right = tollInfo.getString("RIGHT_VIDEO_URL");
				if (StringUtils.isBlank(left) && StringUtils.isBlank(right)) {
					continue;
				}
				if (StringUtils.isNotBlank(right)) {
					ids.add(right);
				}
				if (StringUtils.isNotBlank(left)) {
					ids.add(left);
				}
			}

			AlarmCameras alarmCameras = new AlarmCameras();
			alarmCameras.setVideoList(covertCameraIds(ids));
			return JsonResult.ok(alarmCameras);

		}

		AlarmCameras alarmCameras = new AlarmCameras();
		alarmCameras.setVideoList(Collections.emptyList());
		return JsonResult.ok(alarmCameras);
	}

	private LngLatDto getGdLngLat(String lngLatStr) {
		if (lngLatStr == null) {
			return null;
		}
		String[] split = lngLatStr.replace("POINT(", "").replace(")", "").split(" ");
		return new LngLatDto(split[0], split[1]);
	}

	public List<VideoInfoDto> covertCameraIds(List<String> ids) {
		ids = ids.size() > 9 ? ids.subList(0, 9) : ids;
		return ToList.collect(ids.stream().map(id -> {
			VideoInfoQueryDto param = new VideoInfoQueryDto();
			param.setDeviceId(id);
			param.setStreamType(1);
			return getVideoInfo(param).getData();
		}));
	}

	@GetMapping("cameraListByTypeAndCode")
	@ApiOperation("列表_根据事件类型及编码获取摄像头列表")
	public JsonResult<List<CameraResultDto>> getCameraListByTypeAndCode(@Validated TypeCodeQueryDto dto) {
		String code = dto.getCode();
		String type = dto.getCategory();
		List<CameraResultDto> result;
		switch (type) {
			// 百度拥堵
			case ElectromechanicalConstant.ALARM_TYPE_BD_YD:
				result = getBdYdCameras(code);
				break;
			// 高德拥堵
			case ElectromechanicalConstant.ALARM_TYPE_GD_YD:
				result = getGdYdCameras(code);
				break;
			// 交通
			case ElectromechanicalConstant.ALARM_TYPE_TRAFFIC:
				long start = System.currentTimeMillis();
				result = getTrafficCameras(code);
				System.out.println(System.currentTimeMillis() - start);
				break;
			default:// 救援
				result = getAlarmHelpCameras(type, code);
		}

		return JsonResult.ok(result);
	}

	/**
	 * 交通管制摄像头
	 *
	 * @param code code
	 * @return list
	 */
	private List<CameraResultDto> getTrafficCameras(String code) {
		JSONObject gdConJson = cache.getJsonByHashCache(ElectromechanicalConstant.CACHE_GD_CON, code);
		if (gdConJson == null) {
			throw new ResultDataNotFoundException();
		}
		List<LngLatDto> points = null;
		JSONArray jsonArray = gdConJson.getJSONArray("lineMaps");
		if (jsonArray != null && !jsonArray.isEmpty()) {
			points = ToList.collect(
					IntStream.range(0, jsonArray.size())
							.mapToObj(jsonArray::getJSONObject)
							.map(json -> new LngLatDto(json.getString("longitude"), json.getString("latitude"))));
		}
		if (points == null) {
			points = new ArrayList<>(1);
		}
		points.add(new LngLatDto(gdConJson.getString("lng"), gdConJson.getString("lat")));
		return cameraQueryService.batch(points);
	}

	/**
	 * 高德拥堵摄像头
	 *
	 * @param code code
	 * @return list
	 */
	private List<CameraResultDto> getGdYdCameras(String code) {
		JSONObject gdYdJson = cache.getJsonByHashCache(ElectromechanicalConstant.CACHE_GD_YD, code);
		if (gdYdJson == null) {
			throw new ResultDataNotFoundException();
		}
		JSONArray jsonArray = gdYdJson.getJSONArray("stateLst");
		List<LngLatDto> collect = ToList.collect(
				IntStream.range(0, jsonArray.size()).mapToObj(jsonArray::getJSONObject).flatMap(jsonObject -> {
					JSONArray arr = jsonObject.getJSONArray("lonlats");
					if (arr == null || arr.isEmpty()) {
						return Stream.empty();
					}
					List<LngLatDto> points = new ArrayList<>(2);
					JSONObject jsonFirst = arr.getJSONObject(0);
					JSONObject jsonLast = arr.getJSONObject(arr.size() - 1);
					points.add(new LngLatDto(jsonFirst.getString("longitude"), jsonFirst.getString("latitude")));
					points.add(new LngLatDto(jsonLast.getString("longitude"), jsonLast.getString("latitude")));
					return points.stream();
				}));
		return cameraQueryService.batch(collect);
	}

	/**
	 * 百度拥堵摄像头
	 *
	 * @param code code
	 * @return list
	 */
	private List<CameraResultDto> getBdYdCameras(String code) {
		JSONObject gdYdJson = cache.getJsonByHashCache(ElectromechanicalConstant.CACHE_BD_YD, code);
		if (gdYdJson == null) {
			throw new ResultDataNotFoundException();
		}
		JSONObject linkStatesArr = gdYdJson.getJSONObject("linkStates");
		List<LngLatDto> collect = new ArrayList<>();
		if (linkStatesArr != null && !linkStatesArr.isEmpty()) {
			for (int i = 1; i <= 4; i++) {
				String string = linkStatesArr.getString(String.valueOf(i));
				if (StringUtils.isNotEmpty(string)){
					String[] split = string.split(";");
                    for (String s : split) {
                        String[] split1 = s.split(",");
                        for (int k = 0; k < split1.length; k += 2) {
                            LngLatDto lngLatDto = new LngLatDto();
                            double[] doubles = GPSUtil.bd09_To_gps84(Double.parseDouble(split1[k + 1]), Double.parseDouble(split1[k]));
                            lngLatDto.setLatitude(String.valueOf(doubles[0]));
                            lngLatDto.setLongitude(String.valueOf(doubles[1]));
                            collect.add(lngLatDto);
                        }
                    }
				}
			}
		}
		return cameraQueryService.batch(collect);
	}

	/**
	 * 救援 / 排障摄像头
	 *
	 * @param type type
	 * @param code code
	 * @return list
	 */
	private List<CameraResultDto> getAlarmHelpCameras(String type, String code) {
		List<LngLatDto> collect = new ArrayList<>(1);
		JSONObject json;
		switch (type) {
			// 救援
			case "201":
				json = cache.getJsonByHashCache(ElectromechanicalConstant.CACHE_OTHERS_HELP, code);
				if (json == null) {
					return Collections.emptyList();
				}
				collect.add(new LngLatDto(json.getString("longitude"), json.getString("latitude")));
				break;
			// 排障
			case "202":
				json = cache.getJsonByHashCache(ElectromechanicalConstant.CACHE_OTHERS_HITCH, code);
				if (json == null) {
					return Collections.emptyList();
				}
				collect.add(new LngLatDto(json.getString("longitude"), json.getString("latitude")));
				break;
			//清障救援
			case "203":
				JSONObject helpJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_HELP_INFO);
				TreeMap<String, Object> param = new TreeMap<>();
				param.put("time", System.currentTimeMillis());
				JSONObject hitchJson = RescueSignUtil.parseResponseToJsonObject(rescueService.getAllRescueList(RescueSignUtil.sign(param)));
				JSONArray jsonArray = hitchJson.getJSONArray("data");
				LngLatDto orElseThrow = IntStream.range(0, jsonArray.size())
						.filter(i -> code.equals(jsonArray.getJSONObject(i)
						.getString("rescueno"))).mapToObj(i -> {
							JSONObject jsonObject = helpJson.getJSONObject(code);
							return new LngLatDto(jsonObject.getString("longitude"), jsonObject.getString("latitude"));
						}).findFirst().orElseThrow(() -> new BusinessException("救援订单信息错误"));
				collect.add(orElseThrow);
				break;
			default:
				throw new BusinessException("暂不支持查询类型");
		}
		return cameraQueryService.batch(collect);
	}

}
