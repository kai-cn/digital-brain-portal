package com.kingroad.brainui.web.lane.controller;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.web.lane.dto.LaneDataInfoDto;
import com.kingroad.brainui.web.lane.dto.TollCodeQueryDto;

/**
 * 车道信息
 * @author Qiuchen
 * @date 2021年3月25日
 */
@Api(tags = "车道信息")
@Validated
@RestController
@RequestMapping("lane")
public class LaneCacheController {

	@Autowired
	private CacheUtil cache;

	@Deprecated
	@GetMapping("laneDataList")
	@ApiOperation("列表_收费站车道列表（已废弃）")
	public JsonResult<List<LaneDataInfoDto>> getLaneDataListInfo(@Validated TollCodeQueryDto dto){
		List<LaneDataInfoDto> result;
		String tollCode = dto.getTollCode();
		try {
			/** 拿取对应的收费站信息 */
			JSONObject tollCacheJson = cache.getJsonByHashCache(ElectromechanicalConstant.TOLL_HASH_CACHE_KEY, tollCode);
			if(tollCacheJson == null || tollCacheJson.isEmpty()) {
				return JsonResult.ok(Collections.emptyList());
			}
			/** 拿取对应的车道车流量数据 */
			JSONObject laneFlowJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_TOLLAGE_LANE_FLOW + tollCode);
			
			/** 获取主键信息 */
			String tollKey = tollCacheJson.getString(ElectromechanicalConstant.TOLL_CACHE_KEY_NAME);
			if(StringUtils.isBlank(tollKey)) {
				return JsonResult.ok(Collections.emptyList());
			}
			
			JSONArray laneArr = cache.getJsonArrByHashCache(ElectromechanicalConstant.CACHE_TOLLAGE_LANE_STATUS, tollKey);
			if(laneArr == null || laneArr.isEmpty()) {
				return JsonResult.ok(Collections.emptyList());
			}
			
			int size = laneArr.size();
			result = new ArrayList<>(size);
			
			List<LaneDataInfoDto> inLanes = new ArrayList<>(size / 2);
			
			List<LaneDataInfoDto> outLanes = new ArrayList<>(size / 2);
			
			
			BigDecimal defaultFlow = new BigDecimal(0);
			for(int i = 0 ; i < size ; i++) {
				JSONObject lane = laneArr.getJSONObject(i);
				LaneDataInfoDto info = new LaneDataInfoDto();
				info.setLaneCode(lane.getString("SHOW_LANE_CODE"));
				info.setSort(lane.getString("lane_code".toUpperCase()));
				info.setLaneName(lane.getString("lane_name".toUpperCase()));
				String laneStatus = lane.getString("lane_status".toUpperCase());
				info.setLaneStatus(StringUtils.isBlank(laneStatus) ? "1" : laneStatus);
				String laneType = lane.getString("lane_type".toUpperCase());
				info.setLaneType(StringUtils.isBlank(laneType) ? "MTC车道" : laneType);
				laneType = info.getLaneType();
				info.setType(laneType.contains("ETC") ? "1" : laneType.contains("MTC") ? "3" : "2");
				if(laneFlowJson != null && !laneFlowJson.isEmpty()) {
					info.setFlow(laneFlowJson.getBigDecimal(info.getLaneCode()));
				}
				if(info.getFlow() == null) {
					info.setFlow(defaultFlow);
				}
				if(info.getLaneCode() != null && info.getLaneCode().startsWith("0")) {
					inLanes.add(info);
				}else {
					outLanes.add(info);
				}
			}
			if(!outLanes.isEmpty()) {
				outLanes.sort((o1, o2) -> o2.getSort().compareTo(o1.getSort()));
				result.addAll(outLanes);
			}
			if(!inLanes.isEmpty()) {
				inLanes.sort((o1, o2) -> o1.getSort().compareTo(o2.getSort()));
				result.addAll(inLanes);
			}
			
		}catch(Exception e) {
			result = Collections.emptyList();
			e.printStackTrace();
		}
		return JsonResult.ok(result);
	}
}
