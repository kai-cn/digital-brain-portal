package com.kingroad.brainui.web.locationPlatform.client;

import com.alibaba.fastjson.JSONObject;
import com.dtflys.forest.annotation.Header;
import com.dtflys.forest.annotation.Headers;
import com.dtflys.forest.annotation.JSONBody;
import com.dtflys.forest.annotation.Post;

import java.util.Map;

public interface LocationPlatformClient {

	/**
	 *
	 * 获取Token
	 *
	 * @param param
	 * @return
	 */
	@Headers({ "Connection:close"})
	@Post(value = "${locationPlatformUrl}/postment/app/v1.0/getToken", timeout = 1000 * 5)
	public JSONObject getToken(@JSONBody Map<String, Object> param);

	/**
	 *
	 * 设备查询
	 *
	 * @param header
	 * @param param
	 * @return
	 */
	@Headers({ "Connection:close"})
	@Post(value = "${locationPlatformUrl}/postment/zdsbInfo/v1.0/getList", timeout = 1000 * 5)
	public JSONObject getEquipment(@Header Map<String, String> header, @JSONBody Map<String, Object> param);

	/**
	 *
	 * 获取设备视频流
	 *
	 * @param header
	 * @param param
	 * @return
	 */
	@Headers({ "Connection:close"})
	@Post(value = "${locationPlatformUrl}/postment/zdsbInfo/v1.0/getDeviceLiveAddr", timeout = 1000 * 5)
	public JSONObject getDeviceLiveAddr(@Header Map<String, String> header, @JSONBody Map<String, Object> param);

	/**
	 *
	 * 获取设备视频流
	 *
	 * @param header
	 * @param param
	 * @return
	 */
	@Headers({ "Connection:close"})
	@Post(value = "${locationPlatformUrl}/postment/hisGis/v1.0/getList", timeout = 1000 * 5)
	public JSONObject gethisGis(@Header Map<String, String> header, @JSONBody Map<String, Object> param);

}
