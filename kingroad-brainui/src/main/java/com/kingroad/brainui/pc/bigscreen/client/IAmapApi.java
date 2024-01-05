package com.kingroad.brainui.pc.bigscreen.client;

import com.dtflys.forest.annotation.BaseRequest;
import com.dtflys.forest.annotation.Post;
import com.dtflys.forest.annotation.Query;

/**
 * 高德Api
 * 
 * @author lew
 * @create 2022年5月25日
 */
@BaseRequest(
		// 默认域名
		baseURL = "#{rescue.aMap.url}",
		// 默认请求头
		headers = {
				"Accept:text/plain",
				"Connection:close"
		}
)
public interface IAmapApi {

	/**
	 * 路径规划1.0
	 *
	 * @param key 服务key
	 * @param origin 起点
	 * @param destination 终点
	 * @param strategy 驾车选择策略
	 * @param extensions 返回结果控制
	 * @return json String
	 */
	@Post(url = "/v3/direction/driving", contentType = "text/plain", timeout = 8000)
	String getAmapDriving(@Query("key") String key, @Query("origin") String origin, @Query("destination") String destination,
						  @Query("strategy") String strategy, @Query("extensions") String extensions);

}
