package com.kingroad.brainui.web.brainFlowRank.client;

import com.alibaba.fastjson.JSONObject;
import com.dtflys.forest.annotation.Header;
import com.dtflys.forest.annotation.Headers;
import com.dtflys.forest.annotation.JSONBody;
import com.dtflys.forest.annotation.Post;

import java.util.Map;

public interface BrainFlowRankClient {

	/**
	 *
	 * 获取路段流量列表
	 *
	 * @param header
	 * @param param
	 * @return
	 */
	@Headers({ "Connection:close"})
	@Post("${brainFlowRankUrl}/section/getSectionList")
	public JSONObject getSectionList(@Header Map<String, String> header, @JSONBody Map<String, Object> param);

	/**
	 *
	 * 获取路段流量占比
	 *
	 * @param header
	 * @param param
	 * @return
	 */
	@Headers({ "Connection:close"})
	@Post("${brainFlowRankUrl}/section/getSectionRatio")
	public JSONObject getSectionRatio(@Header Map<String, String> header, @JSONBody Map<String, Object> param);

	/**
	 *
	 * 获取路段流量变化趋势
	 *
	 * @param header
	 * @param param
	 * @return
	 */
	@Headers({ "Connection:close"})
	@Post("${brainFlowRankUrl}/section/getSectionChange")
	public JSONObject getSectionChange(@Header Map<String, String> header, @JSONBody Map<String, Object> param);

	/**
	 *
	 * 获取省界流量列表
	 *
	 * @param header
	 * @param param
	 * @return
	 */
	@Headers({ "Connection:close"})
	@Post("${brainFlowRankUrl}/boundary/getBoundaryList")
	public JSONObject getBoundaryList(@Header Map<String, String> header, @JSONBody Map<String, Object> param);

	/**
	 *
	 * 获取省界流量占比
	 *
	 * @param header
	 * @param param
	 * @return
	 */
	@Headers({ "Connection:close"})
	@Post("${brainFlowRankUrl}/boundary/getBoundaryRatio")
	public JSONObject getBoundaryRatio(@Header Map<String, String> header, @JSONBody Map<String, Object> param);

	/**
	 *
	 * 获取省界流量变化趋势
	 *
	 * @param header
	 * @param param
	 * @return
	 */
	@Headers({ "Connection:close"})
	@Post("${brainFlowRankUrl}/boundary/getBoundaryChange")
	public JSONObject getBoundaryChange(@Header Map<String, String> header, @JSONBody Map<String, Object> param);

	/**
	 *
	 * 获取收费站流量列表
	 *
	 * @param header
	 * @param param
	 * @return
	 */
	@Headers({ "Connection:close"})
	@Post("${brainFlowRankUrl}/toll/getTollList")
	public JSONObject getTollList(@Header Map<String, String> header, @JSONBody Map<String, Object> param);

	/**
	 *
	 * 获取收费站流量占比
	 *
	 * @param header
	 * @param param
	 * @return
	 */
	@Headers({ "Connection:close"})
	@Post("${brainFlowRankUrl}/toll/getTollRatio")
	public JSONObject getTollRatio(@Header Map<String, String> header, @JSONBody Map<String, Object> param);

	/**
	 *
	 * 获取收费站流量变化趋势
	 *
	 * @param header
	 * @param param
	 * @return
	 */
	@Headers({ "Connection:close"})
	@Post("${brainFlowRankUrl}/toll/getTollChange")
	public JSONObject getTollChange(@Header Map<String, String> header, @JSONBody Map<String, Object> param);

	/**
	 *
	 * 获取收费站流量小时列表
	 *
	 * @param header
	 * @param param
	 * @return
	 */
	@Headers({ "Connection:close"})
	@Post("${brainFlowRankUrl}/toll/getTollHourList")
	JSONObject getHourTollList(@Header Map<String, String> header, @JSONBody Map<String, Object> param);

	/**
	 *
	 * 获取服务区流量列表
	 *
	 * @param header
	 * @param param
	 * @return
	 */
	@Headers({ "Connection:close"})
	@Post("${brainFlowRankServiceUrl}/service/getServiceList")
	public JSONObject getServiceList(@Header Map<String, String> header, @JSONBody Map<String, Object> param);

	/**
	 *
	 * 获取服务区流量占比
	 *
	 * @param header
	 * @param param
	 * @return
	 */
	@Headers({ "Connection:close"})
	@Post("${brainFlowRankUrl}/service/getServiceRatio")
	public JSONObject getServiceRatio(@Header Map<String, String> header, @JSONBody Map<String, Object> param);

	/**
	 *
	 * 获取服务区流量变化趋势
	 *
	 * @param header
	 * @param param
	 * @return
	 */
	@Headers({ "Connection:close"})
	@Post("${brainFlowRankUrl}/service/getServiceChange")
	public JSONObject getServiceChange(@Header Map<String, String> header, @JSONBody Map<String, Object> param);

	/**
	 * 高德od接口
	 * @param header map
	 * @param param  map
	 * @return json
	 */
	@Headers({ "Connection:close"})
	@Post("http://36.200.20.12:8086/gd/od/odAreaRank")
	JSONObject getOdFlow(@Header Map<String, String> header, @JSONBody Map<String, Object> param);

	/**
	 * 高德od拥堵排名接口
	 * @param header map
	 * @param param map
	 * @return json
	 */
	@Headers({ "Connection:close"})
	@Post("http://36.200.20.12:8086/gd/congest/congestRank")
	JSONObject getOdCongestRank(@Header Map<String, String> header, @JSONBody Map<String, Object> param);

	@Headers({ "Connection:close"})
	@Post("http://36.200.20.12:8086/gd/congest/congestSource")
	JSONObject getOdCongestSource(@Header Map<String, String> header, @JSONBody Map<String, Object> param);
}
