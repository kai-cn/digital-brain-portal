package com.kingroad.brainui.web.brainFlowRank.controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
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
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.utils.DateUtils;
import com.kingroad.brainui.web.brainFlowRank.client.BrainFlowRankClient;
import com.kingroad.brainui.web.brainFlowRank.dto.QueryCacheDto;
import com.kingroad.brainui.web.brainFlowRank.dto.QueryListDto;
import com.kingroad.brainui.web.brainFlowRank.dto.QueryRatioChangeDto;
import com.kingroad.brainui.web.brainFlowRank.dto.QueryTopDto;
import com.kingroad.brainui.web.brainFlowRank.dto.ResultCacheDto;
import com.kingroad.brainui.web.brainFlowRank.dto.ResultChangeDto;
import com.kingroad.brainui.web.brainFlowRank.dto.ResultListDto;
import com.kingroad.brainui.web.brainFlowRank.dto.ResultRatioDto;
import com.kingroad.brainui.web.video.util.CameraSignUtils;

@Slf4j
@RestController
@Api(tags = "流量信息")
@RequestMapping("brainFlowRank")
public class BrainFlowRankController {

	@Autowired
	private BrainFlowRankClient brainFlowRankClient;

	@Autowired
	private PermissionService permissionService;

	@Autowired
	private CacheUtil cache;

	final String TimeType0 = "0";
	final String TimeType1 = "1";
	final String TimeType2 = "2";

	final String Time0 = "yyyyMMdd";
	final String Time1 = "yyyyMM";
	final String Time2 = "yyyy";

	final String ASC = "asc";
	final String DESC = "desc";

	final String ORG = "0";
	final String SECTION = "1";
	final String BOUNDARY = "2";
	final String TOLL = "3";
	final String SERVICE = "4";

	@GetMapping("/getCache")
	@ApiOperation("缓存_获取")
	public JsonResult<List<ResultCacheDto>> getCache(@Validated QueryCacheDto dto) {
		List<ResultCacheDto> result;
		switch (dto.getFlowName()) {
			case ORG:
				result = getOrgCache();
				break;
			case SECTION:
				result = getSectionCache(dto);
				break;
			case BOUNDARY:
				result = getBoundaryCache(dto);
				break;
			case TOLL:
				result = getTollCache(dto);
				break;
			case SERVICE:
				/*result = getServiceCache(dto);*/
				result = new ArrayList<>();
				break;
			default:
				return JsonResult.error("参数错误");
		}
		return JsonResult.ok(result);
	}

	public List<ResultCacheDto> getOrgCache() {
		JSONObject json = cache.getJsonByHash(ElectromechanicalConstant.MANAGE_CENTER_ORG_CACHE);
		if (json == null || json.isEmpty()) {
			return Collections.emptyList();
		}
		List<ResultCacheDto> result = new ArrayList<>();
		Set<String> strings = json.keySet();
		for (String key:strings) {
			ResultCacheDto resultCacheDto = json.getJSONObject(key).toJavaObject(ResultCacheDto.class);
			if (resultCacheDto.getOrgCode()!=null && resultCacheDto.getOrgCode()!="" && resultCacheDto!=null){
				result.add(resultCacheDto);
			}
		}
		ArrayList<ResultCacheDto> collect = result.stream().collect(Collectors.collectingAndThen(
				Collectors.toCollection(() -> new TreeSet<>(
						Comparator.comparing(ResultCacheDto::getOrgSequence))), ArrayList::new));
		return collect;
	}

	public List<ResultCacheDto> getServiceCache(QueryCacheDto dto) {
		JSONObject json = cache.getJsonByHash(ElectromechanicalConstant.SERVICE_AREA_CACHE);
		if (json == null || json.isEmpty()) {
			return Collections.emptyList();
		}
		List<ResultCacheDto> result = new ArrayList<>();
		Set<String> strings = json.keySet();
		if (dto.getOrgCode()=="" || dto.getOrgCode()==null){
			for (String key:strings) {
				ResultCacheDto resultCacheDto = json.getJSONObject(key).toJavaObject(ResultCacheDto.class);
				if (resultCacheDto.getServiceCode()!=null && resultCacheDto.getServiceCode()!="" && resultCacheDto!=null){
					result.add(resultCacheDto);
				}
			}
		}else {
			for (String key:strings) {
				String orgCode = json.getJSONObject(key).getString("orgCode");
				if (dto.getOrgCode().equals(orgCode)){
					ResultCacheDto resultCacheDto = json.getJSONObject(key).toJavaObject(ResultCacheDto.class);
					if (resultCacheDto.getServiceCode()!=null && resultCacheDto.getServiceCode()!="" && resultCacheDto!=null){
						result.add(resultCacheDto);
					}
				}
			}
		}
		result = result.stream().filter(distinctByKey(b -> b.getServiceCode())).collect(Collectors.toList());
		return result;
	}

	// 根据属性去重
	public static <T> Predicate<T> distinctByKey(Function<? super T, ?> keyExtractor) {
		Map<Object, Boolean> seen = new ConcurrentHashMap<>();
		return t -> seen.putIfAbsent(keyExtractor.apply(t), Boolean.TRUE) == null;
	}

	public List<ResultCacheDto> getTollCache(QueryCacheDto dto) {
		JSONObject json = cache.getJsonByHash(ElectromechanicalConstant.TOLL_CACHE);
		if (json == null || json.isEmpty()) {
			return Collections.emptyList();
		}
		List<ResultCacheDto> result = new ArrayList<>();
		Set<String> strings = json.keySet();
		if (dto.getOrgCode()=="" || dto.getOrgCode()==null){
			for (String key:strings) {
				ResultCacheDto resultCacheDto = json.getJSONObject(key).toJavaObject(ResultCacheDto.class);
				if (resultCacheDto.getTollCode()!=null && resultCacheDto.getTollCode()!="" && resultCacheDto!=null){
					result.add(resultCacheDto);
				}
			}
		}else {
			for (String key:strings) {
				String orgCode = json.getJSONObject(key).getString("orgCode");
				if (dto.getOrgCode().equals(orgCode)){
					ResultCacheDto resultCacheDto = json.getJSONObject(key).toJavaObject(ResultCacheDto.class);
					if (resultCacheDto.getTollCode()!=null && resultCacheDto.getTollCode()!="" && resultCacheDto!=null){
						result.add(resultCacheDto);
					}
				}
			}
		}
		ArrayList<ResultCacheDto> collect = result.stream().collect(Collectors.collectingAndThen(
				Collectors.toCollection(() -> new TreeSet<>(
						Comparator.comparing(ResultCacheDto::getTollCode))), ArrayList::new));
		return collect;
	}

	public List<ResultCacheDto> getBoundaryCache(QueryCacheDto dto) {
		JSONObject boundaryGantry = cache.getJsonByHash(ElectromechanicalConstant.BOUNDARY_GANTRY_CACHE);
		JSONObject gantryCache = cache.getJsonByHash(ElectromechanicalConstant.GANTRY_CACHE);
		if (boundaryGantry == null || boundaryGantry.isEmpty()) {
			return Collections.emptyList();
		}
		String orgName = null;
		if (dto.getOrgCode()!="" && dto.getOrgCode()!=null){
			JSONObject json = cache.getJsonByHash(ElectromechanicalConstant.MANAGE_CENTER_ORG_CACHE);
			Set<String> strings = json.keySet();
			for (String key:strings) {
				String orgCode = json.getJSONObject(key).getString("orgCode");
				if (orgCode.equals(dto.getOrgCode())){
					orgName = json.getJSONObject(key).getString("orgName");
					break;
				}
			}
		}

		List<ResultCacheDto> result = new ArrayList<>();
		Set<String> boundaryKey = boundaryGantry.keySet();
		Set<String> gantrykey = gantryCache.keySet();
		for (String key:boundaryKey) {
			if (dto.getOrgCode()=="" || dto.getOrgCode()==null){
				ResultCacheDto resultCacheDto = boundaryGantry.getJSONObject(key).toJavaObject(ResultCacheDto.class);
				for (String key2:gantrykey) {
					String gantryName = gantryCache.getJSONObject(key2).getString("gantryName");
					if (gantryName.equals(resultCacheDto.getGantryName())){
						resultCacheDto.setGantryCode(gantryCache.getJSONObject(key2).getString("gantryCode"));
					}
				}
				if (resultCacheDto.getGantryCode()!=null && resultCacheDto.getGantryCode()!="" && resultCacheDto!=null){
					result.add(resultCacheDto);
				}
			}else {
				if (orgName.equals(boundaryGantry.getJSONObject(key).getString("orgName"))){
					ResultCacheDto resultCacheDto = boundaryGantry.getJSONObject(key).toJavaObject(ResultCacheDto.class);
					for (String key2:gantrykey) {
						String gantryName = gantryCache.getJSONObject(key2).getString("gantryName");
						if (gantryName.equals(resultCacheDto.getGantryName())){
							resultCacheDto.setGantryCode(gantryCache.getJSONObject(key2).getString("gantryCode"));
						}
					}
					if (resultCacheDto.getGantryCode()!=null && resultCacheDto.getGantryCode()!="" && resultCacheDto!=null){
						result.add(resultCacheDto);
					}
				}
			}

		}
		ArrayList<ResultCacheDto> collect = result.stream().collect(Collectors.collectingAndThen(
				Collectors.toCollection(() -> new TreeSet<>(
						Comparator.comparing(ResultCacheDto::getGantryCode))), ArrayList::new));
		return collect;
	}

	public List<ResultCacheDto> getSectionCache(QueryCacheDto dto) {
		JSONObject json = cache.getJsonByHash(ElectromechanicalConstant.SECTION_CACHE);
		if (json == null || json.isEmpty()) {
			return Collections.emptyList();
		}
		List<ResultCacheDto> result = new ArrayList<>();
		Set<String> strings = json.keySet();
		if (dto.getOrgCode()=="" || dto.getOrgCode()==null){
			for (String key:strings) {
				ResultCacheDto resultCacheDto = json.getJSONObject(key).toJavaObject(ResultCacheDto.class);
				if (resultCacheDto.getSectionCode()!=null && resultCacheDto.getSectionCode()!="" && resultCacheDto!=null){
					result.add(resultCacheDto);
				}
			}
		}else {
			for (String key:strings) {
				String orgCode = json.getJSONObject(key).getString("orgCode");
				if (dto.getOrgCode().equals(orgCode)){
					ResultCacheDto resultCacheDto = json.getJSONObject(key).toJavaObject(ResultCacheDto.class);
					if (resultCacheDto.getSectionCode()!=null && resultCacheDto.getSectionCode()!="" && resultCacheDto!=null){
						result.add(resultCacheDto);
					}
				}
			}
		}

		ArrayList<ResultCacheDto> collect = result.stream().collect(Collectors.collectingAndThen(
				Collectors.toCollection(() -> new TreeSet<>(
						Comparator.comparing(ResultCacheDto::getSectionCode))), ArrayList::new));
		return collect;
	}

	@GetMapping("/getListTopFive")
	@ApiOperation("数据_列表前五")
	public JsonResult<List<ResultListDto>> getListTopFive(@Validated QueryTopDto dto){
		TreeMap<String, Object> param = new TreeMap<>();

		param.put("type", "0");
		param.put("timeType", "0");
		param.put("time",DateUtils.parseDateToStr(Time0, new Date()));

		JsonResult<List<ResultListDto>> result = null;
		switch (dto.getFlowName()) {
			case SECTION:
				result = sendPostGetList(param, "getSectionList", "路段流量_列表",false,true);
				break;
			case BOUNDARY:
				result = sendPostGetList(param, "getBoundaryList", "省界流量_列表",false,true);
				break;
			case TOLL:
				result = sendPostGetList(param, "getTollList", "收费站流量_列表",false,true);
				break;
			case SERVICE:
				/*result = sendPostGetList(param, "getServiceList", "服务区流量_列表",false,true);*/
				result = JsonResult.ok(new ArrayList<>());
				break;
			default:
				return JsonResult.error("参数错误");
		}
		return result;
	}

	@GetMapping("/getList")
	@ApiOperation("数据_流量列表")
	public JsonResult<List<ResultListDto>> getList(@Validated QueryListDto dto){
		TreeMap<String, Object> param = new TreeMap<>();
		JsonResult<List<ResultListDto>> result = null;

		// 获取权限信息
		PermissionDto permissionInfo = permissionService.getPermissionInfo();
		if(null == permissionInfo){
			return JsonResult.ok(Collections.emptyList());
		}
		if(ElectromechanicalConstantPC.PERMISSION_GY.equals(permissionInfo.getOrgLevel())
				|| ElectromechanicalConstantPC.PERMISSION_GLZX.equals(permissionInfo.getOrgLevel())){
			dto.setSectionCode(permissionInfo.getSectionCode());
		}
		param.put("orgCode", dto.getOrgCode());

		if (!"".equals(dto.getDirection()) && dto.getDirection()!=null){
			if (dto.getFlowName().equals(SERVICE)){
				param.put("direction", (Integer.parseInt(dto.getDirection())+1)+"");
			}else {
				param.put("direction", dto.getDirection());
			}
		}
		param.put("type", dto.getType());
		param.put("timeType", dto.getTimeType());
		if (TimeType0.equals(dto.getTimeType())){
			param.put("time",DateUtils.parseDateToStr(Time0, dto.getTime()));
		}else if (TimeType1.equals(dto.getTimeType())){
			param.put("time",DateUtils.parseDateToStr(Time1, dto.getTime()));
		}else if (TimeType2.equals(dto.getTimeType())){
			param.put("time",DateUtils.parseDateToStr(Time2, dto.getTime()));
		}
		switch (dto.getFlowName()) {
			case SECTION:
				param.put("sectionCode", dto.getSectionCode());
				result = sendPostGetList(param, "getSectionList", "路段流量_列表",dto.getOrder().equals(ASC)?true:dto.getOrder().equals(DESC)?false:true,false);
				break;
			case BOUNDARY:
				param.put("sectionCode", dto.getSectionCode());
				param.put("gantryCode", dto.getGantryCode());
				param.put("boundaryName", dto.getBoundaryName());
				result = sendPostGetList(param, "getBoundaryList", "省界流量_列表",dto.getOrder().equals(ASC)?true:dto.getOrder().equals(DESC)?false:true,false);
				break;
			case TOLL:
				param.put("sectionCode", dto.getSectionCode());
				param.put("tollCode", dto.getTollCode());
				result = sendPostGetList(param, "getTollList", "收费站流量_列表",dto.getOrder().equals(ASC)?true:dto.getOrder().equals(DESC)?false:true,false);
				break;
			case SERVICE:
				/*param.put("idCard", dto.getIdCard());
				param.put("serviceCode", dto.getServiceCode());
				result = sendPostGetList(param, "getServiceList", "服务区流量_列表",dto.getOrder().equals(ASC)?true:dto.getOrder().equals(DESC)?false:true,false);*/
				result = JsonResult.ok(new ArrayList<>());
				break;
			default:
				return JsonResult.error("参数错误");
		}
		return result;
	}


	@GetMapping("/getRatio")
	@ApiOperation("数据_流量占比")
	public JsonResult<ResultRatioDto> getRatio(@Validated QueryRatioChangeDto dto){
		TreeMap<String, Object> param = new TreeMap<>();

		JsonResult<ResultRatioDto> result = null;
		param.put("orgCode", dto.getOrgCode());
		param.put("direction", dto.getDirection());
		param.put("timeType", dto.getTimeType());
		if (TimeType0.equals(dto.getTimeType())){
			param.put("time",DateUtils.parseDateToStr(Time0, dto.getTime()));
		}else if (TimeType1.equals(dto.getTimeType())){
			param.put("time",DateUtils.parseDateToStr(Time1, dto.getTime()));
		}else if (TimeType2.equals(dto.getTimeType())){
			param.put("time",DateUtils.parseDateToStr(Time2, dto.getTime()));
		}
		switch (dto.getFlowName()) {
			case SECTION:
				param.put("sectionCode", dto.getSectionCode());
				result = sendPostGetRatio(param, "getSectionRatio", "路段流量_占比");
				break;
			case BOUNDARY:
				param.put("gantryCode", dto.getGantryCode());
				param.put("boundaryName", dto.getBoundaryName());
				result = sendPostGetRatio(param, "getBoundaryRatio", "省界流量_占比");
				break;
			case TOLL:
				param.put("tollCode", dto.getTollCode());
				result = sendPostGetRatio(param, "getTollRatio", "收费站流量_占比");
				break;
			case SERVICE:
				/*param.put("idCard", dto.getIdCard());
				param.put("serviceCode", dto.getServiceCode());
				result = sendPostGetRatio(param, "getServiceRatio", "服务区流量_占比");*/
				result = JsonResult.ok(new ResultRatioDto());
				break;
			default:
				return JsonResult.error("参数错误");
		}
		return result;
	}


	@GetMapping("/getChange")
	@ApiOperation("数据_变化趋势")
	public JsonResult<ResultChangeDto> getChange(@Validated QueryRatioChangeDto dto){
		TreeMap<String, Object> param = new TreeMap<>();

		JsonResult<ResultChangeDto> result = null;
		param.put("orgCode", dto.getOrgCode());
		param.put("direction", dto.getDirection());
		param.put("timeType", dto.getTimeType());
		if (TimeType0.equals(dto.getTimeType())){
			param.put("time",DateUtils.parseDateToStr(Time0, dto.getTime()));
		}else if (TimeType1.equals(dto.getTimeType())){
			param.put("time",DateUtils.parseDateToStr(Time1, dto.getTime()));
		}else if (TimeType2.equals(dto.getTimeType())){
			param.put("time",DateUtils.parseDateToStr(Time2, dto.getTime()));
		}
		switch (dto.getFlowName()) {
			case SECTION:
				param.put("sectionCode", dto.getSectionCode());
				result = sendPostGetChange(param, "getSectionChange", "路段流量_变化趋势");
				break;
			case BOUNDARY:
				param.put("gantryCode", dto.getGantryCode());
				param.put("boundaryName", dto.getBoundaryName());
				result = sendPostGetChange(param, "getBoundaryChange", "省界流量_变化趋势");
				break;
			case TOLL:
				param.put("tollCode", dto.getTollCode());
				result = sendPostGetChange(param, "getTollChange", "收费站流量_变化趋势");
				break;
			case SERVICE:
				/*param.put("idCard", dto.getIdCard());
				param.put("serviceCode", dto.getServiceCode());
				result = sendPostGetChange(param, "getServiceChange", "服务区流量_变化趋势");*/
				result = JsonResult.ok(new ResultChangeDto());
				break;
			default:
				return JsonResult.error("参数错误");
		}
		return result;
	}

	public JsonResult<List<ResultListDto>> sendPostGetList(TreeMap<String, Object> param, String methodName, String msg, Boolean order, Boolean top){
		TreeMap<String, String> header = getSignHeader();
		// 加入签名
		CameraSignUtils.sign(header, param);
		try {
			// 发送请求
			JSONObject resource = null;
			switch (methodName) {
				case "getSectionList":
					resource = brainFlowRankClient.getSectionList(header,param);
					break;
				case "getBoundaryList":
					resource = brainFlowRankClient.getBoundaryList(header,param);
					break;
				case "getTollList":
					resource = brainFlowRankClient.getTollList(header,param);
					break;
				case "getServiceList":
					resource = brainFlowRankClient.getServiceList(header,param);
					break;
				default:
					throw new Exception();
			}
			if(!resource.getInteger("code").equals(JsonResult.STATUS_CODE_OK)) {
				return JsonResult.error(resource.getString("msg"));
			}
			JSONArray array = jsonArraySort(resource.getJSONArray("obj"), "flow", order);
			if (top){
				return JsonResult.ok(array.size()>5?array.toJavaList(ResultListDto.class).subList(0,5):array.toJavaList(ResultListDto.class));
			}else {
				return JsonResult.ok(array.toJavaList(ResultListDto.class));
			}
		} catch (Exception e) {
			log.error(msg+"请求失败！", e);
			List<ResultListDto> list = new ArrayList<>();
			ResultListDto resultListDto = new ResultListDto();
			resultListDto.setSectionName("");
			resultListDto.setOrgName("");
			resultListDto.setGantryName("");
			resultListDto.setTollName("");
			resultListDto.setServiceName("");
			resultListDto.setBoundaryName("");
			resultListDto.setFlow("0");
			list.add(resultListDto);
			return JsonResult.ok(list);
		}
	}

	public JsonResult<ResultRatioDto> sendPostGetRatio(TreeMap<String, Object> param, String methodName, String msg){
		TreeMap<String, String> header = getSignHeader();
		// 加入签名
		CameraSignUtils.sign(header, param);
		try {
			// 发送请求
			JSONObject resource = null;
			switch (methodName) {
				case "getSectionRatio":
					resource = brainFlowRankClient.getSectionRatio(header,param);
					break;
				case "getBoundaryRatio":
					resource = brainFlowRankClient.getBoundaryRatio(header,param);
					break;
				case "getTollRatio":
					resource = brainFlowRankClient.getTollRatio(header,param);
					break;
				case "getServiceRatio":
					resource = brainFlowRankClient.getServiceRatio(header,param);
					break;
				default:
					throw new Exception();
			}
			log.debug(resource.toJSONString());
			System.out.println("-------------------------------------------------------------------------------------------------");
			System.out.println(resource.toJSONString());
			if(!resource.getInteger("code").equals(JsonResult.STATUS_CODE_OK)) {
				return JsonResult.error(resource.getString("msg"));
			}
			return JsonResult.ok(resource.getJSONObject("obj").toJavaObject(ResultRatioDto.class));
		} catch (Exception e) {
			log.error(msg+"请求失败！", e);
			ResultRatioDto resultRatioDto = new ResultRatioDto();
			resultRatioDto.setCarFlow("0");
			resultRatioDto.setCarFlowRatio("0");
			resultRatioDto.setCarFlowMax("");
			resultRatioDto.setTruckFlow("0");
			resultRatioDto.setTruckFlowRatio("0");
			resultRatioDto.setTruckFlowMax("");
			resultRatioDto.setFlow("0");
			resultRatioDto.setFlowMax("");
			return JsonResult.ok(resultRatioDto);
		}
	}

	public JsonResult<ResultChangeDto> sendPostGetChange(TreeMap<String, Object> param, String methodName, String msg){
		TreeMap<String, String> header = getSignHeader();
		// 加入签名
		CameraSignUtils.sign(header, param);
		try {
			// 发送请求
			JSONObject resource = null;
			switch (methodName) {
				case "getSectionChange":
					resource = brainFlowRankClient.getSectionChange(header,param);
					break;
				case "getBoundaryChange":
					resource = brainFlowRankClient.getBoundaryChange(header,param);
					break;
				case "getTollChange":
					resource = brainFlowRankClient.getTollChange(header,param);
					break;
				case "getServiceChange":
					resource = brainFlowRankClient.getServiceChange(header,param);
					break;
				default:
					throw new Exception();
			}
			log.debug(resource.toJSONString());
			System.out.println("-------------------------------------------------------------------------------------------------");
			System.out.println(resource.toJSONString());
			if(!resource.getInteger("code").equals(JsonResult.STATUS_CODE_OK)) {
				return JsonResult.error(resource.getString("msg"));
			}
			return JsonResult.ok(resource.getJSONObject("obj").toJavaObject(ResultChangeDto.class));
		} catch (Exception e) {
			log.error(msg+"请求失败！", e);
			return JsonResult.ok(getDefultResultChangeDto((String) param.get("timeType")));
		}
	}

	public ResultChangeDto getDefultResultChangeDto(String timeType){
		ResultChangeDto resultChangeDto = new ResultChangeDto();
		if (TimeType0.equals(timeType)){
			String[] date = new String[24];
			String[] last = new String[24];
			String[] now = new String[24];
			for (int i=0;i<24;i++){
				date[i] = i<10?"0"+i+":00":i+":00";
				last[i] = "0";
				now[i] = "0";
			}
			resultChangeDto.setDate(date);
			resultChangeDto.setLast(last);
			resultChangeDto.setNow(now);
		}else if (TimeType1.equals(timeType)){
			String[] date = new String[31];
			String[] last = new String[31];
			String[] now = new String[31];
			for (int i=0;i<31;i++){
				date[i] = i+1+"日";
				last[i] = "0";
				now[i] = "0";
			}
			resultChangeDto.setDate(date);
			resultChangeDto.setLast(last);
			resultChangeDto.setNow(now);
		}else if (TimeType2.equals(timeType)){
			String[] date = new String[12];
			String[] last = new String[12];
			String[] now = new String[12];
			for (int i=0;i<12;i++){
				date[i] = i+1+"月";
				last[i] = "0";
				now[i] = "0";
			}
			resultChangeDto.setDate(date);
			resultChangeDto.setLast(last);
			resultChangeDto.setNow(now);
		}
		return resultChangeDto;
	}

	/**
	 * 获取签名用头部
	 *
	 * @return
	 */
	private TreeMap<String, String> getSignHeader() {
		TreeMap<String, String> header = new TreeMap<>();
		header.put("appID", "APL");
		header.put("nonce", RandomStringUtils.randomAlphabetic(12));
		header.put("timestamp", DateFormatUtils.format(new Date(), "yyyyMMddHHmmss"));
		header.put("secretKey", "45d6a321-fcba-4d38-9595-c04ffe90a6c6");
		return header;
	}

	/**
	 * array 传入待排序的 JSONArray
	 * sortColName 排序字段
	 * isAsc 升序还是降序，true表示升序
	 * sortColName,isAsc 需要加 final,否则现有环境 jenkins 打版本会失败
	 */
	public static JSONArray jsonArraySort(JSONArray array, final String sortColName,
										  final boolean isAsc) {
		JSONArray sortedJsonArray = new JSONArray();
		List<JSONObject> jsonList = new ArrayList<JSONObject>();
		for (int i = 0; i < array.size(); i++) {
			jsonList.add(array.getJSONObject(i));
		}

		//将 JSONArray 转换成 List,本质上还是对 List 进行排序
		Collections.sort(jsonList, new Comparator<JSONObject>() {
			@Override
			public int compare(JSONObject o1, JSONObject o2) {
				Integer valA = Integer.valueOf(o1.getString(sortColName));
				Integer valB = Integer.valueOf(o2.getString(sortColName));
				if (isAsc) {
					// 升序
					return valA.compareTo(valB);
				} else {
					return valB.compareTo(valA);
				}
			}
		});
		// 此时jsonList已经是排完序的集合了
		for(JSONObject obj : jsonList) {
			sortedJsonArray.add(obj);
		}
		return sortedJsonArray;
	}
}
