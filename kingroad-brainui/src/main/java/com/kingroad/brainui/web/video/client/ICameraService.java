package com.kingroad.brainui.web.video.client;

import java.util.Map;

import com.alibaba.fastjson.JSONObject;
import com.dtflys.forest.annotation.Header;
import com.dtflys.forest.annotation.Headers;
import com.dtflys.forest.annotation.JSONBody;
import com.dtflys.forest.annotation.Post;

public interface ICameraService {

	/**
	 * 单个获取
	 * 
	 * @return
	 */
	@Headers({ "Connection:close"})
	@Post("${cameraUrl}/app/V1/monitor/resource/get")
	public JSONObject get(@Header Map<String, String> header, @JSONBody Map<String, Object> param);
	
	/**
	 * 批量获取
	 * 
	 * @return
	 */
	@Headers({ "Connection:close"})
	@Post("${cameraUrl}/app/V1/monitor/resource/batch")
	public JSONObject batch(@Header Map<String, String> header, @JSONBody Map<String, Object> param);
	
	/**
	 * 
	 * 获取摄像头接口 - 胡禄辉
	 * 
	 * @param header
	 * @param param
	 * @return
	 */
	@Headers({ "Connection:close"})
	@Post("${cameraUrl}/handle/area/resource/get")
	public JSONObject getResource(@Header Map<String, String> header, @JSONBody Map<String, Object> param);
	
}
