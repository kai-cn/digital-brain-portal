package com.kingroad.brainui.phone.help.client;

import com.alibaba.fastjson.JSONObject;
import com.dtflys.forest.annotation.Get;
import com.dtflys.forest.annotation.Headers;
import com.dtflys.forest.annotation.Query;

/**
 * 恒达接口
 * @author Qiuchen
 * 2021年9月30日
 */
public interface IHenDaService {

	/**
	 * "&appid=" + appid + "&nonce=" + nonce + "&signature=" + signature + "&timestamp=" + timestamp;
	 * 桩号转经纬度
	 * @param param 参数
	 * @return
	 */
	@Headers({ "Connection:close"})
	@Get(url = "${hendaUrl}/getLonLatByPos")
	public JSONObject getLonLatByPos(@Query("params") String params, @Query("appid") String appid, @Query("nonce") String nonce,
								@Query("signature") String signature, @Query("timestamp") String timestamp);
}
