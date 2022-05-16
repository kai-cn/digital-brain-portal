package com.kingroad.brainui.web.video.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.utils.CalculateTwoLanLonUtil;
import com.kingroad.brainui.web.crosscache.dto.LngLatDto;
import com.kingroad.brainui.web.video.client.ICameraService;
import com.kingroad.brainui.web.video.dto.CameraResultDto;
import com.kingroad.brainui.web.video.service.ICameraQueryService;
import com.kingroad.brainui.web.video.util.CameraSignUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.time.DateFormatUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

import static java.util.Map.Entry.comparingByValue;

@Slf4j
@Service
public class CameraQueryServiceImpl implements ICameraQueryService {

	@Autowired
	private ICameraService cameraService;

	@Override
	public List<CameraResultDto> batch(List<LngLatDto> lonlats) {
		return batch(lonlats, null);
	}

	@Override
	public List<CameraResultDto> batch(List<LngLatDto> lonlats, String limit) {

		/** 获取摄像头集合 start */

		// 请求头
		TreeMap<String, String> header = getSignHeader();

		// 请求参数
		TreeMap<String, Object> param = new TreeMap<>();
		param.put("lonlats", lonlats);
		param.put("limit", limit == null ? "3000" : limit);

		// 加入签名
		CameraSignUtils.sign(header, param);

		try {
			// 发送请求
			JSONObject cameraResult = cameraService.batch(header, param);
			log.debug(cameraResult.toJSONString());
			/** 获取摄像头集合 end */
			return convertData(cameraResult);
		} catch (Exception e) {
			log.error("摄像头数据请求失败！", e);
			return Collections.emptyList();
		}

	}

	@Override
	public List<CameraResultDto> get(String longitude, String latitude) {
		return get(longitude, latitude, null);
	}

	@Override
	public List<CameraResultDto> get(String longitude, String latitude, String limit) {
		/** 获取摄像头集合 start */

		// 请求头
		TreeMap<String, String> header = getSignHeader();

		// 请求参数
		TreeMap<String, Object> param = new TreeMap<>();
		param.put("longitude", longitude);
		param.put("latitude", latitude);
		param.put("limit", limit == null ? "3000" : limit);

		// 加入签名
		CameraSignUtils.sign(header, param);

		try {
			// 发送请求
			JSONObject cameraResult = cameraService.get(header, param);
			log.debug(cameraResult.toJSONString());
			/** 获取摄像头集合 end */
			return convertData(cameraResult);
		} catch (Exception e) {
			log.error("摄像头数据请求失败！", e);
			return Collections.emptyList();
		}
	}

	/**
	 * 获取最近一条在线的摄像头设备
	 * @param cameraResultList
	 * @param list
	 * @return
	 */
	@Override
	public List<CameraResultDto> getCameraResult(List<CameraResultDto> cameraResultList, List<LngLatDto> list){
		if(CollUtil.isEmpty(cameraResultList)){
			return Collections.emptyList();
		}

		// 将所有在线的设备放入map中
		Map<CameraResultDto, Double> map = new HashMap<>(16);
		list.forEach(v ->{
			cameraResultList.forEach(entity ->{
				if("1".equals(entity.getStatus())){
					double length = CalculateTwoLanLonUtil.calculateLineDistance(v.getLatitude(), v.getLongitude(), entity.getLatitude(), entity.getLongitude());
					map.put(entity, length);
				}
			});
		});

		// 获取value的最小值，在查找对应的key
		AtomicReference<Double> distance = new AtomicReference<>(0.0);
		Optional<Double> first = map.values().stream().sorted().findFirst();
		first.ifPresent(distance::set);
		Optional<CameraResultDto> keyOptional = map.entrySet()
					.stream()
					.filter(kvEntry -> Objects.equals(kvEntry.getValue(), distance.get()))
					.map(Map.Entry::getKey).distinct().findFirst();

		// 判断是否存在
		CameraResultDto cameraResultDto = null;
		if(keyOptional.isPresent()){
			cameraResultDto = keyOptional.get();
		}

		for (CameraResultDto cameraResult : cameraResultList) {
			if(cameraResultDto == null) {
				cameraResult.setIsTrue("0");
			} else {
				cameraResult.setIsTrue(Objects.equals(cameraResult.getDeviceId(), cameraResultDto.getDeviceId()) ? "1" : "0");
			}
		}
		return cameraResultList;
	}

	// 转换像头集合数据
	private List<CameraResultDto> convertData(JSONObject cameraResult) {

		if (!"200".equals(cameraResult.getString("code"))) {
			return Collections.emptyList();
		}

		List<CameraResultDto> cameraList = new ArrayList<>();
		JSONArray jsonArray = cameraResult.getJSONArray("obj");
		for (int i = 0; i < jsonArray.size(); i++) {
			JSONObject jsonObject = jsonArray.getJSONObject(i);
			CameraResultDto camera = new CameraResultDto();
			camera.setDeviceId(jsonObject.getString("CAMERA_INDEX_CODE"));
			camera.setName(jsonObject.getString("NAME"));
			camera.setLongitude(jsonObject.getString("LONGITUDE"));
			camera.setLatitude(jsonObject.getString("LATITUDE"));
			camera.setCameraType(jsonObject.getString("CAMERA_TYPE"));
			camera.setStatus(jsonObject.getString("STATUS"));
			cameraList.add(camera);

		}

		return cameraList;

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
