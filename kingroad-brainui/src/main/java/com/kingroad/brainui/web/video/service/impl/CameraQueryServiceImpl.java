package com.kingroad.brainui.web.video.service.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.TreeMap;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.time.DateFormatUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

import lombok.extern.slf4j.Slf4j;
import com.kingroad.brainui.web.crosscache.dto.LngLatDto;
import com.kingroad.brainui.web.video.client.ICameraService;
import com.kingroad.brainui.web.video.dto.CameraResultDto;
import com.kingroad.brainui.web.video.service.ICameraQueryService;
import com.kingroad.brainui.web.video.util.CameraSignUtils;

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
