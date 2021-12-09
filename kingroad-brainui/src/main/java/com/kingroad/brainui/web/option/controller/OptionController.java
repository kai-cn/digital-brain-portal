package com.kingroad.brainui.web.option.controller;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Map.Entry;

import javax.servlet.http.HttpServletRequest;

import java.util.Set;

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
import com.kingroad.brainui.enums.OptionEnum;
import com.kingroad.brainui.exception.BusinessException;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.utils.IpUtil;
import com.kingroad.brainui.utils.ReflectBeanUtil;
import com.kingroad.brainui.web.crosscache.dto.LngLatDto;
import com.kingroad.brainui.web.option.dto.HitchTeamInfoDto;
import com.kingroad.brainui.web.option.dto.OptionDataDto;
import com.kingroad.brainui.web.option.dto.OptionDetailDto;
import com.kingroad.brainui.web.option.dto.OptionDetailInfoDto;
import com.kingroad.brainui.web.option.dto.OptionQueryDto;
import com.kingroad.brainui.web.option.dto.OptionStaticResultDto;
import com.kingroad.brainui.web.option.dto.OptionTypeQueryDto;
import com.kingroad.brainui.web.option.dto.OrderQueryDto;
import com.kingroad.brainui.web.video.dto.CameraResultDto;
import com.kingroad.brainui.web.video.service.ICameraQueryService;
@Api(tags = "选项栏数据信息")
@RestController
@RequestMapping("option")
public class OptionController {

	@Autowired
	private CacheUtil cache;
	@Autowired
	private ICameraQueryService cameraQueryService;

	@GetMapping("optionInfo")
	@ApiOperation("详情_选项栏统计数据信息")
	public JsonResult<OptionStaticResultDto> getOptionInfo(){
		/** 获取关闭收费站数量缓存信息 */
		JSONObject closeTollJson = cache.getJsonByHash(ElectromechanicalConstant.TOLL_CLOSE_STATIC_HASH_CACHE_KEY);
		int closeTollCount = closeTollJson == null ? 0 : closeTollJson.size();
		/** 获取收费站详情信息 */
		JSONObject tollInfoJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_TOLLAGE_INFO);
		//根据收费站详情信息统计出对应出入口关闭数量
		for(String key : tollInfoJson.keySet()) {
			if(key == null || key.trim().equals("null") || (closeTollJson != null && closeTollJson.getJSONObject(key) != null)) {
				continue;
			}
			JSONObject jsonObject = tollInfoJson.getJSONObject(key);
			if(isColse(jsonObject.getInteger("IN_LANE_OPEN_NUMBER")) ||
					isColse(jsonObject.getInteger("OUT_LANE_OPEN_NUMBER"))) {
				closeTollCount++;
			}
		}
		/** 获取车道封闭数量缓存信息 */
		int closeLaneCount = cache.getCountForHashCache(ElectromechanicalConstant.LANE_CLOSE_STATIC_HASH_CACHE_KEY);
		/** 获取事故救援数量缓存信息*/
		int helpCount = cache.getCountForHashCache(ElectromechanicalConstant.CACHE_OTHERS_HELP);
		/** 获取施工作业数量缓存信息 */
		int consCount = cache.getCountForHashCache(ElectromechanicalConstant.CACHE_OTHERS_CONS);
		/** 获取排障作业数量缓存信息 */
		int hitchCount = cache.getCountForHashCache(ElectromechanicalConstant.CACHE_OTHERS_HITCH);
		/** 获取收费站拥堵缓存信息 */
		int rampCount = cache.getCountForHashCache(ElectromechanicalConstant.CACHE_TOLL_YD_BD);
		OptionStaticResultDto result = new OptionStaticResultDto();
		result.setCloseLaneCount(closeLaneCount);
		result.setCloseTollCount(closeTollCount);
		result.setHelpCount(helpCount);
		result.setConsCount(consCount);
		result.setHitchCount(hitchCount);
		result.setRampCount(rampCount);
		result.setHitchHelpCount(helpCount + hitchCount);
		int serverCount = serverCount();
		result.setServerCount(serverCount);
		if(serverCount > 0) {
			result.setLyCount(lyCount());
		}else {
			result.setLyCount(0);
		}
		return JsonResult.ok(result);
	}

	/**
	 * 动环告警数量
	 * @return
	 */
	private int dhAlarmCount() {
		int num = 0;
		/** 获取动环缓存信息 */
		JSONObject dhJson = cache.getJsonByHash(ElectromechanicalConstant.TOLL_DYNAMIC_HASH_CACHE_KEY);
		if(dhJson != null) {
			long count = dhJson.keySet().stream().filter(key -> {
				JSONArray jsonArray = dhJson.getJSONArray(key);
				try {
					for(int i = 0 ; i < jsonArray.size() ; i++) {
						if(jsonArray.getJSONObject(i).get("alarm") != null) {
							return true;
						}
					}
				}catch(Exception e) {}
				return false;
			}).count();
			num = (int) count;
		}
		return num;
	}

	/**
	 * 两客一危数量
	 * @return
	 */
	private int lyCount() {
		JSONObject jsonByHash = cache.getJsonByHash(ElectromechanicalConstant.CACHE_SERVICE_SPECIAL_FLOW);
		JSONObject serverJson = cache.getJsonByHash(ElectromechanicalConstant.SERVER_AREA_HASH_CACHE_KEY);
		int i = 0;
		if(jsonByHash != null) {
			Set<String> lySet = new HashSet<>(jsonByHash.size());
			for(String key : jsonByHash.keySet()) {
				BigDecimal bigDecimal = jsonByHash.getBigDecimal(key);
				if(bigDecimal == null || bigDecimal.intValue() == 0) {
					continue;
				}
				JSONObject jsonObject = serverJson.getJSONObject(key);
				if(jsonObject != null) {
					lySet.add(jsonObject.getString(ElectromechanicalConstant.SERVER_AREA_CACHE_NAME_KEY));
				}
			}
			i = lySet.size();
		}
		return i;
	}

	/**
	 * 服务区总数量
	 * @return
	 */
	private int serverCount() {
		JSONObject serviceAreaJson = cache.getJsonByHash(ElectromechanicalConstant.SERVER_AREA_HASH_CACHE_KEY);
		if(serviceAreaJson != null) {
			long count = serviceAreaJson.keySet().stream().filter(key -> {
				JSONObject json = serviceAreaJson.getJSONObject(key);
				String name = json.getString(ElectromechanicalConstant.SERVER_AREA_CACHE_NAME_KEY);
				String longitude = json.getString(ElectromechanicalConstant.LON_KEY);
				String latitude = json.getString(ElectromechanicalConstant.LAT_KEY);
				String direction = json.getString("direction");
				return "1".equals(direction) && StringUtils.isNotBlank(name) && StringUtils.isNotBlank(longitude)
						&& StringUtils.isNotBlank(latitude);
			}).count();
			return (int)count;
		}
		return 0;
	}

	private boolean isColse(Integer openNum) {
		return openNum == null || 0 == openNum;
	}

	@SuppressWarnings("unchecked")
	@GetMapping("helpOption")
	@ApiOperation("列表_选项栏业务数据集")
	public JsonResult<List<OptionDataDto>> getHelpOptionData(@Validated OptionTypeQueryDto dto){
		JSONObject json;
		String optionType = dto.getOptionType();
		switch (optionType) {
			case ElectromechanicalConstant.OPTION_TYPE_CONS:
				json = cache.getJsonByHash(ElectromechanicalConstant.CACHE_OTHERS_CONS);
				break;
			case ElectromechanicalConstant.OPTION_TYPE_HITCH:
				json = cache.getJsonByHash(ElectromechanicalConstant.CACHE_OTHERS_HITCH);
				break;
			default:
				json = cache.getJsonByHash(ElectromechanicalConstant.CACHE_OTHERS_HELP);
		}
		if(json == null || json.isEmpty()) {
			return JsonResult.ok(Collections.EMPTY_LIST);
		}
		Set<Entry<String, Object>> entrySet = json.entrySet();
		List<OptionDataDto> result = new ArrayList<>(entrySet.size());
		JSONObject lstJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_OTHERS_HITCH_LST);

		for(Entry<String, Object> entry : entrySet) {
			JSONObject jo = json.getJSONObject(entry.getKey());
			OptionDataDto optionDataDto = new OptionDataDto();
			switch (optionType) {
				case ElectromechanicalConstant.OPTION_TYPE_CONS:
					optionDataDto.setCode(jo.getString("code"));
					optionDataDto.setLatitude(jo.getString("lat"));
					optionDataDto.setLongitude(jo.getString("lon"));
					optionDataDto.setOptionType(optionType);
					break;
				case ElectromechanicalConstant.OPTION_TYPE_HITCH:
				default:
					String no = jo.getString("rescueno");
					String detailId;
					try {
						detailId = lstJson.keySet().stream().filter(key -> Objects.equals(lstJson.getJSONObject(key).getString("rescueno"), no)).findFirst().get();
					}catch(Exception e) {
						detailId = no;
					}
					optionDataDto.setCode(no);
					optionDataDto.setLatitude(jo.getString("latitude"));
					optionDataDto.setLongitude(jo.getString("longitude"));
					optionDataDto.setOptionType(optionType);
					optionDataDto.setDetailId(detailId);
			}
			result.add(optionDataDto);
		}
		return JsonResult.ok(result);
	}


	@SuppressWarnings("unchecked")
	@GetMapping("helpOptionCamera")
	@ApiOperation("列表_选项栏业务摄像头数据集")
	public JsonResult<List<CameraResultDto>> getHelpOptionDataCamera(@Validated OptionTypeQueryDto dto){
		JSONObject json;
		String optionType = dto.getOptionType();
		switch (optionType) {
			case ElectromechanicalConstant.OPTION_TYPE_CONS:
				json = cache.getJsonByHash(ElectromechanicalConstant.CACHE_OTHERS_CONS);
				break;
			case ElectromechanicalConstant.OPTION_TYPE_HITCH:
				json = cache.getJsonByHash(ElectromechanicalConstant.CACHE_OTHERS_HITCH);
				break;
			default:
				json = cache.getJsonByHash(ElectromechanicalConstant.CACHE_OTHERS_HELP);
		}
		if(json == null || json.isEmpty()) {
			return JsonResult.ok(Collections.EMPTY_LIST);
		}

		Set<Entry<String, Object>> entrySet = json.entrySet();
		List<LngLatDto> points = new ArrayList<LngLatDto>(entrySet.size());
		for(Entry<String, Object> entry : entrySet) {
			JSONObject jo = json.getJSONObject(entry.getKey());

			switch (optionType) {
				case ElectromechanicalConstant.OPTION_TYPE_CONS:
					points.add(new LngLatDto(jo.getString("lon"), jo.getString("lat")));
					break;
				case ElectromechanicalConstant.OPTION_TYPE_HITCH:
				default:
					points.add(new LngLatDto(jo.getString("longitude"), jo.getString("latitude")));
			}
		}
		return JsonResult.ok(cameraQueryService.batch(points));
	}

	@GetMapping("optionDetail")
	@ApiOperation("详情_救援 / 排障详情信息")
	public JsonResult<OptionDetailDto> getOrderDetail(@Validated OrderQueryDto dto){
		JSONObject jo;
		OptionDetailDto result = new OptionDetailDto();
		result.setCode(dto.getCode());
		jo = cache.getJsonByHashCache(ElectromechanicalConstant.CACHE_HELP_DETAILS, dto.getCode());
		if(jo == null || jo.isEmpty()) {
			return JsonResult.flash("1".equals(dto.getOptionType()) ? "救援工作已结束" : "排障工作已结束");
		}
		result.setCameraList(cameraQueryService.get(jo.getString("longitude"), jo.getString("latitude")));
		result.setDirection(jo.getString("direction"));
		result.setRoadName(jo.getString("roadname"));
		result.setPileNo("K" + jo.getString("miles"));
		result.setOptionType(dto.getOptionType());
		result.setTypeName(jo.getString("typename"));
		result.setOrgName(jo.getString("compName"));
		JSONArray teamArr = jo.getJSONArray("dispatch");
		if(!teamArr.isEmpty()) {
			JSONObject teamJson = teamArr.getJSONObject(0);
			result.setDispatchmembernames(teamJson.getString("dispatchmembernames"));
			result.setStatusname(teamJson.getString("statusname"));
			result.setTeamName(teamJson.getString("teamname"));
			result.setAccepttime(teamJson.getString("accepttime"));
		}
		return JsonResult.ok(result);
	}



	@GetMapping("hitchTeamInfo")
	@ApiOperation("详情_排障队伍工作状态")
	public JsonResult<HitchTeamInfoDto> getHitchTeamDataInfo(){
		JSONObject json = cache.getJsonByHash(ElectromechanicalConstant.CACHE_HITCH_INFO);
		HitchTeamInfoDto info = new HitchTeamInfoDto();
		if(json != null && !json.isEmpty()) {
			info.setCompleteHitch(json.getBigDecimal("complete_hitch"));
			info.setWaitingRanks(json.getBigDecimal("waiting_ranks"));
			info.setWorkingRanks(json.getBigDecimal("working_ranks"));
			info.setTeamCount(info.getWaitingRanks().add(info.getWorkingRanks()));
		}
		return JsonResult.ok(info);
	}

	@GetMapping("optionInfoNew")
	@ApiOperation("(新)详情_选项栏统计数据信息")
	public JsonResult<List<OptionDetailInfoDto>> getOptionInfo(@Validated OptionQueryDto dto, HttpServletRequest req){
		System.out.println("请求ip:" + IpUtil.getIpAddr(req));
		List<OptionEnum> options = OptionEnum.getByType(dto.getType());
		List<OptionDetailInfoDto> result = new ArrayList<>(options.size());
		for(OptionEnum option : options) {
			long start = System.currentTimeMillis();
			result.add(reflectInfo(option));
			System.out.println(option.name() + "花费:" + (System.currentTimeMillis() - start) / 1000 + "秒");
		}
		result.sort((o1, o2) -> o1.getSort() - o2.getSort());
		return JsonResult.ok(result);
	}

	private OptionDetailInfoDto reflectInfo(OptionEnum option) {
		OptionDetailInfoDto result = ReflectBeanUtil.copy(option, OptionDetailInfoDto.class);
		long total, num;
		switch(option.getType()) {
			case "1"://收费站封闭
				/** 获取收费站总数量 */
				total = cache.getCountForHashCache(ElectromechanicalConstant.TOLL_HASH_CACHE_KEY);

				/** 获取关闭收费站数量缓存信息 */
				JSONObject closeTollJson = cache.getJsonByHash(ElectromechanicalConstant.TOLL_CLOSE_STATIC_HASH_CACHE_KEY);
				num = closeTollJson == null ? 0 : closeTollJson.size();

				/** 获取收费站详情信息 */
				JSONObject tollInfoJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_TOLLAGE_INFO);
				JSONObject laneJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_TOLLAGE_LANE_STATUS);
				num += tollInfoJson.keySet().stream().filter(key -> {
					JSONArray laneArr = laneJson.getJSONArray(key);
					boolean hasLane = laneArr != null && !laneArr.isEmpty();
					if(!hasLane) {
						return false;
					}
					boolean flag = key != null && !key.trim().equals("null")
							&& (closeTollJson == null || closeTollJson.getJSONObject(key) == null);
					if(flag) {
						JSONObject jsonObject = tollInfoJson.getJSONObject(key);
						flag = isColse(jsonObject.getInteger("IN_LANE_OPEN_NUMBER")) || isColse(jsonObject.getInteger("OUT_LANE_OPEN_NUMBER"));
					}
					return flag;
				}).count();

				break;
			case "2"://收费站预警
				/** 获取收费站总数量 */
				total = cache.getCountForHashCache(ElectromechanicalConstant.TOLL_HASH_CACHE_KEY);

				/** 获取收费站拥堵缓存信息 */
				int rampCount = cache.getCountForHashCache(ElectromechanicalConstant.CACHE_TOLL_YD_BD);
				num = rampCount;
				break;
			case "3"://车道管控
				JSONObject json = cache.getJsonByHash(ElectromechanicalConstant.CACHE_TOLLAGE_LANE_STATUS);
				total = 1824;
				if(json != null) {
					total = json.keySet().stream().flatMap(key -> json.getJSONArray(key).stream()).count();
				}
				/** 获取车道封闭数量缓存信息 */
				num = cache.getCountForHashCache(ElectromechanicalConstant.LANE_CLOSE_STATIC_HASH_CACHE_KEY);
				break;
			case "4"://求助救援
				/** 获取事故救援数量缓存信息*/
				int helpCount = cache.getCountForHashCache(ElectromechanicalConstant.CACHE_OTHERS_HELP);

				/** 获取排障作业数量缓存信息 */
				int hitchCount = cache.getCountForHashCache(ElectromechanicalConstant.CACHE_OTHERS_HITCH);

				total = helpCount + hitchCount;
				num = 0;
				break;
			case "5"://两客一危
				total = serverCount();
				if(total > 0) {
					num = lyCount();
				}else {
					num = 0;
				}
				break;
			case "7"://动环预警
				/** 获取收费站总数量 */
				total = cache.getCountForHashCache(ElectromechanicalConstant.TOLL_HASH_CACHE_KEY);
				if(total > 0) {
					num = dhAlarmCount();
				}else {
					num = 0;
				}
				break;
			case "8"://隧道预警
				/** 获取隧道总数量 */
				total = cache.getCountForHashCache(ElectromechanicalConstant.CACHE_TUNNEL);
				JSONObject poolJson = cache.getJsonByHash(ElectromechanicalConstant.CACHE_FIREPOOL_INFO);
				num = (int)cache.getJsonByHash(ElectromechanicalConstant.CACHE_TUNNEL).keySet().stream().filter(key -> {
					JSONObject jsonObject = poolJson.getJSONObject(key);
					if(jsonObject == null) return false;
					Boolean flag = jsonObject.getBoolean("isAlarm");
					return flag == null ? false : flag;
				}).count();
				break;
			default:
				throw new BusinessException("暂不支持的类型");
		}
		List<String> asList = Arrays.asList("1", "5");
		if(asList.contains(result.getOptionType())) {
			result.setTotal("/" + total);
		}else {
			result.setTotal(total + "");
		}
		result.setNum(num + "");
		return result;
	}

}
