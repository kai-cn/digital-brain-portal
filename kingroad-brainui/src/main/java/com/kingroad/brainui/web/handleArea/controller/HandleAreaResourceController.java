package com.kingroad.brainui.web.handleArea.controller;

import java.util.Date;
import java.util.TreeMap;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.time.DateFormatUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.web.handleArea.dto.ResourceQueryDto;
import com.kingroad.brainui.web.video.client.ICameraService;
import com.kingroad.brainui.web.video.util.CameraSignUtils;
@Slf4j
@RestController
@Api(tags = "处理区域资源")
@RequestMapping("areaResource")
public class HandleAreaResourceController {

	@Autowired
	private ICameraService cameraService;

	@Deprecated
	@GetMapping("resourceList")
	@ApiOperation("列表_区域资源列表（已废弃）")
	public JsonResult<JSONArray> getResourceList(@Validated ResourceQueryDto dto){
		TreeMap<String, String> header = getSignHeader();
		TreeMap<String, Object> param = new TreeMap<>();
		param.put("pIndexCode", dto.getPIndexCode());
		// 加入签名
		CameraSignUtils.sign(header, param);
		try {
			// 发送请求
			JSONObject resource = cameraService.getResource(header, param);
			log.debug(resource.toJSONString());
			/** 获取摄像头集合 end */
			if(!resource.getInteger("code").equals(JsonResult.STATUS_CODE_OK)) return JsonResult.error(resource.getString("msg"));
			return JsonResult.ok(resource.getJSONArray("obj"));
		} catch (Exception e) {
			log.error("摄像头数据请求失败！", e);
			return JsonResult.error(e.getMessage());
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
