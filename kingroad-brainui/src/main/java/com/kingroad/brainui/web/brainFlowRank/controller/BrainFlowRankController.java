package com.kingroad.brainui.web.brainFlowRank.controller;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.support.ExcelTypeEnum;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.pc.cacheentity.servicearea.ServiceAreaFlowRankDetail;
import com.kingroad.brainui.pc.cacheentity.servicearea.ServiceAreaInfo;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.pc.tollage.excel.Custemhandler;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import com.kingroad.brainui.utils.AuthFilterUtil;
import com.kingroad.brainui.utils.DateUtils;
import com.kingroad.brainui.utils.ReflectBeanUtil;
import com.kingroad.brainui.web.brainFlowRank.client.BrainFlowRankClient;
import com.kingroad.brainui.web.brainFlowRank.dto.*;
import com.kingroad.brainui.web.brainFlowRank.service.IBrainFlowRankService;
import com.kingroad.brainui.web.brief.dto.*;
import com.kingroad.brainui.web.flow.client.TrafficFlowService;
import com.kingroad.brainui.web.video.util.CameraSignUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.time.DateFormatUtils;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.URLEncoder;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

@Slf4j
@RestController
@Api(tags = "流量信息")
@RequestMapping("brainFlowRank")
public class BrainFlowRankController {

	@Resource
	private TrafficFlowService trafficFlowService;

	@Resource
	private BrainFlowRankClient brainFlowRankClient;

	@Resource
	private PermissionService permissionService;

	@Resource
	private IBrainFlowRankService brainFlowRankService;

	@Resource
	AuthFilterUtil authFilterUtil;

	@Resource
	private CacheUtil cache;

	/**
	 * 线程池
	 */
	@Resource
	private ThreadPoolTaskExecutor taskExecutor;

	static final String BULLETIN = "bulletin";
	static final String SECTIONFLOWLIST = "sectionFlowList";
	static final String BOUNDARYFLOWLIST = "boundaryFlowList";
	static final String TOLLFLOWLIST = "tollFlowList";
	static final String SERVICEFLOWLIST = "serviceFlowList";

	final String TimeType0 = "0";
	final String TimeType1 = "1";
	final String TimeType2 = "2";
	final String TimeType3 = "3";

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
	final String FEE = "5";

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
				result = getServiceCache(dto);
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
			if (resultCacheDto!=null && StrUtil.isNotEmpty(resultCacheDto.getOrgCode())) {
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
		if ("".equals(dto.getOrgCode()) || dto.getOrgCode()==null){
			for (String key:strings) {
				ResultCacheDto resultCacheDto = json.getJSONObject(key).toJavaObject(ResultCacheDto.class);
				if (resultCacheDto != null && StrUtil.isNotEmpty(resultCacheDto.getServiceCode())) {
					result.add(resultCacheDto);
				}
			}
		}else {
			for (String key:strings) {
				String orgCode = json.getJSONObject(key).getString("orgCode");
				if (dto.getOrgCode().equals(orgCode)){
					ResultCacheDto resultCacheDto = json.getJSONObject(key).toJavaObject(ResultCacheDto.class);
					if (resultCacheDto != null && StrUtil.isNotEmpty(resultCacheDto.getServiceCode())) {
						result.add(resultCacheDto);
					}
				}
			}
		}
		result = result.stream().filter(distinctByKey(ResultCacheDto::getServiceCode)).collect(Collectors.toList());
		return result;
	}

	// 根据属性去重
	public static <T> Predicate<T> distinctByKey(Function<? super T, ?> keyExtractor) {
		Map<Object, Boolean> seen = new ConcurrentHashMap<>(10);
		return t -> seen.putIfAbsent(keyExtractor.apply(t), Boolean.TRUE) == null;
	}

	public List<ResultCacheDto> getTollCache(QueryCacheDto dto) {
		JSONObject json = cache.getJsonByHash(ElectromechanicalConstant.TOLL_CACHE);
		if (json == null || json.isEmpty()) {
			return Collections.emptyList();
		}
		List<ResultCacheDto> result = new ArrayList<>();
		Set<String> strings = json.keySet();
		if ("".equals(dto.getOrgCode()) || dto.getOrgCode()==null){
			for (String key:strings) {
				ResultCacheDto resultCacheDto = json.getJSONObject(key).toJavaObject(ResultCacheDto.class);
				if (resultCacheDto != null && StrUtil.isNotEmpty(resultCacheDto.getTollCode())) {
					result.add(resultCacheDto);
				}
			}
		}else {
			for (String key:strings) {
				String orgCode = json.getJSONObject(key).getString("orgCode");
				if (dto.getOrgCode().equals(orgCode)){
					ResultCacheDto resultCacheDto = json.getJSONObject(key).toJavaObject(ResultCacheDto.class);
					if (resultCacheDto != null && StrUtil.isNotEmpty(resultCacheDto.getTollCode())) {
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
		if ("".equals(dto.getOrgCode()) || dto.getOrgCode()==null){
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
			if ("".equals(dto.getOrgCode()) || dto.getOrgCode()==null){
				ResultCacheDto resultCacheDto = boundaryGantry.getJSONObject(key).toJavaObject(ResultCacheDto.class);
				for (String key2:gantrykey) {
					String gantryName = gantryCache.getJSONObject(key2).getString("gantryName");
					if (gantryName.equals(resultCacheDto.getGantryName())){
						resultCacheDto.setGantryCode(gantryCache.getJSONObject(key2).getString("gantryCode"));
					}
				}
				if (resultCacheDto != null && StrUtil.isNotEmpty(resultCacheDto.getGantryCode())) {
					result.add(resultCacheDto);
				}
			}else {
				if (orgName!=null && orgName.equals(boundaryGantry.getJSONObject(key).getString("orgName"))){
					ResultCacheDto resultCacheDto = boundaryGantry.getJSONObject(key).toJavaObject(ResultCacheDto.class);
					for (String key2:gantrykey) {
						String gantryName = gantryCache.getJSONObject(key2).getString("gantryName");
						if (gantryName.equals(resultCacheDto.getGantryName())){
							resultCacheDto.setGantryCode(gantryCache.getJSONObject(key2).getString("gantryCode"));
						}
					}
					if (resultCacheDto != null && StrUtil.isNotEmpty(resultCacheDto.getGantryCode())) {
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
		if ("".equals(dto.getOrgCode()) || dto.getOrgCode()==null){
			for (String key:strings) {
				ResultCacheDto resultCacheDto = json.getJSONObject(key).toJavaObject(ResultCacheDto.class);
				if (resultCacheDto != null && StrUtil.isNotEmpty(resultCacheDto.getSectionCode())) {
					result.add(resultCacheDto);
				}
			}
		}else {
			for (String key:strings) {
				String orgCode = json.getJSONObject(key).getString("orgCode");
				if (dto.getOrgCode().equals(orgCode)){
					ResultCacheDto resultCacheDto = json.getJSONObject(key).toJavaObject(ResultCacheDto.class);
					if (resultCacheDto != null && StrUtil.isNotEmpty(resultCacheDto.getSectionCode())) {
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

		JsonResult<List<ResultListDto>> result;
		switch (dto.getFlowName()) {
			case SECTION:
				result = brainFlowRankService.sendPostGetList(param, "getSectionList", "路段流量_列表",false,true);
				break;
			case BOUNDARY:
				result = brainFlowRankService.sendPostGetList(param, "getBoundaryList", "省界流量_列表",false,true);
				break;
			case TOLL:
				result = brainFlowRankService.sendPostGetList(param, "getTollList", "收费站流量_列表",false,true);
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

	@GetMapping("/getListTopFiveWithAuth")
	@ApiOperation("数据_列表前五_权限")
	public JsonResult<BriefCarDto> getListTopFiveWithAuth(){
		BriefCarDto result = new BriefCarDto();

		PermissionDto permissionInfo = permissionService.getPermissionInfo();
		if(null == permissionInfo){
			return JsonResult.ok(result);
		}

		// 简报
		JSONObject bulletin = cache.getJsonByHashCache(ElectromechanicalConstant.CACHE_FLOW_BULLETIN + "_" + permissionInfo.getOrgCode(),BULLETIN);
		// 路段
		JSONArray sectionFlowList = cache.getJsonArrByHashCache(ElectromechanicalConstant.CACHE_FLOW_BULLETIN  + "_" + permissionInfo.getOrgCode(),SECTIONFLOWLIST);
		// 省界
		JSONArray boundaryFlowList = cache.getJsonArrByHashCache(ElectromechanicalConstant.CACHE_FLOW_BULLETIN  + "_" + permissionInfo.getOrgCode(),BOUNDARYFLOWLIST);
		// 收费站
		JSONArray tollFlowList = cache.getJsonArrByHashCache(ElectromechanicalConstant.CACHE_FLOW_BULLETIN  + "_" + permissionInfo.getOrgCode(),TOLLFLOWLIST);


		result.setBulletin(bulletin == null ? new Bulletin() : bulletin.toJavaObject(Bulletin.class));

		if (sectionFlowList != null && !sectionFlowList.isEmpty()){
			result.setSectionFlowList(sectionFlowList.size() > 5 ? sectionFlowList.toJavaList(FlowListSection.class).subList(0,5) : sectionFlowList.toJavaList(FlowListSection.class));
		}
		if (boundaryFlowList != null && !boundaryFlowList.isEmpty()){
			result.setBoundaryFlowList(boundaryFlowList.size() > 5 ? boundaryFlowList.toJavaList(FlowListBoundary.class).subList(0,5) : boundaryFlowList.toJavaList(FlowListBoundary.class));
		}
		if (tollFlowList != null && !tollFlowList.isEmpty()){
			result.setTollFlowList(tollFlowList.size() > 5 ? tollFlowList.toJavaList(FlowListToll.class).subList(0,5) : tollFlowList.toJavaList(FlowListToll.class));
		}
        /*JSONArray serviceFlowList = cache.getJsonArrByHashCache(ElectromechanicalConstant.CACHE_FLOW_BULLETIN,SERVICEFLOWLIST);
        if (serviceFlowList != null && !serviceFlowList.isEmpty()){
            result.setServiceFlowList(serviceFlowList.toJavaList(FlowListService.class));
        }*/


		// 服务区前五
		// 根据登录角色取昨日车流排名
		String orgCode = permissionInfo.getOrgCode();
		String orgLevel = permissionInfo.getOrgLevel();
		// 服务区基础缓存
		Map<String, ServiceAreaInfo> baseServiceMap = RedisCacheConvertUtils.getCacheToMap(ServiceAreaInfo.class);
		// 当前登录用户服务区集合
		List<ServiceAreaInfo> serviceAreaInfoList = new ArrayList<>();
		baseServiceMap.forEach((k,v) -> {
			if(v.getOrgCode().equals(orgCode)){
				serviceAreaInfoList.add(v);
			}else if("JT".equals(orgLevel) || "LW".equals(orgLevel)){
				serviceAreaInfoList.add(v);
			}
		});
		List<String> serviceCodeList = serviceAreaInfoList.stream().map(e -> e.getServiceCode()).collect(Collectors.toList());

		// 昨日服务区车流
		Map<String, ServiceAreaFlowRankDetail> yesterdayCacheListByKey = RedisCacheConvertUtils.getCacheToMap(ServiceAreaFlowRankDetail.class);
		List<ServiceAreaFlowRankDetail> serviceAreaFlowRankDetails = new ArrayList<>();
		yesterdayCacheListByKey.forEach((k,v) -> {
			if (serviceCodeList.contains(k)){
				serviceAreaFlowRankDetails.add(v);
			}
		});
		List<ServiceAreaFlowRankDetail> limit = serviceAreaFlowRankDetails.stream().sorted((e1, e2) -> e2.getFlow() - e1.getFlow()).limit(5).collect(Collectors.toList());
		List<FlowListService> flowListServices = ReflectBeanUtil.copyList(limit, FlowListService.class);
		for (FlowListService service : flowListServices) {
			for (ServiceAreaInfo serviceAreaInfo : serviceAreaInfoList) {
				if(service.getServiceCode().equals(serviceAreaInfo.getServiceCode())){
					service.setServiceName(serviceAreaInfo.getServiceName());
					service.setIdCard(serviceAreaInfo.getIdCard());
					break;
				}
			}
		}

		result.setServiceFlowList(flowListServices);

		/*实得通行费路段排名*/
		List<FeeListService> feeListServiceList = new ArrayList<>();
		JSONObject json = cache.getJsonByHash(ElectromechanicalConstant.CACHE_SECTION_YESTERDAY_OBTAIN_FEE_SECTION);
		for (String key:json.keySet()) {
			FeeListService feeListService = json.getJSONObject(key).toJavaObject(FeeListService.class);
			feeListService.setFeelReal(new BigDecimal(feeListService.getFeelReal()).divide(new BigDecimal(10000),2, RoundingMode.HALF_UP).toString());
			feeListServiceList.add(feeListService);
		}
		if(ElectromechanicalConstantPC.PERMISSION_GY.equals(permissionInfo.getOrgLevel())
				|| ElectromechanicalConstantPC.PERMISSION_GLZX.equals(permissionInfo.getOrgLevel())){
			feeListServiceList = feeListServiceList.stream().filter(v -> {
				boolean flag = false;
				String sectionCode = permissionInfo.getSectionCode();
				if(StrUtil.isNotEmpty(sectionCode)){
					String[] split = sectionCode.split(",");
					for (String code : split) {
						if(code.equals(v.getSectionCode())){
							flag = true;
							break;
						}
					}
				}
				return flag;
			}).collect(Collectors.toList());
		}

		List<FeeListService> collect = feeListServiceList.stream()
				.sorted(Comparator.comparing(x -> Integer.valueOf(x.getRank()))).collect(Collectors.toList());

		result.setSectionFeeList(collect.size() > 5 ? collect.subList(0, 5) : collect);

		return JsonResult.ok(result);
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
		param.put("time", dto.getTime());

		boolean orderBool = dto.getOrder().equals(ASC) || (!dto.getOrder().equals(DESC));
		switch (dto.getFlowName()) {
			case SECTION:
				param.put("sectionCode", dto.getSectionCode());
				param.put("flowType", dto.getFlowType());
				param.put("sectionType", dto.getSectionType());
				result = brainFlowRankService.sendPostGetList(param, "getSectionList", "路段流量_列表", orderBool,false);
				break;
			case BOUNDARY:
				param.put("sectionCode", dto.getSectionCode());
				param.put("gantryCode", dto.getGantryCode());
				param.put("boundaryName", dto.getBoundaryName());
				result = brainFlowRankService.sendPostGetList(param, "getBoundaryList", "省界流量_列表", orderBool,false);
				break;
			case TOLL:
				param.put("sectionCode", dto.getSectionCode());
				param.put("tollCode", dto.getTollCode());
				result = brainFlowRankService.sendPostGetList(param, "getTollList", "收费站流量_列表", orderBool,false);
				break;
			case SERVICE:
				param.put("idCard", dto.getIdCard());
				param.put("serviceCode", dto.getServiceCode());
				result = brainFlowRankService.sendPostGetList(param, "getServiceList", "服务区流量_列表", orderBool,false);
				break;
			case FEE:
				result = brainFlowRankService.getRealFee(dto);
				break;
			default:
				return JsonResult.error("参数错误");
		}
		return result;
	}

	@GetMapping("/getOdFlow")
	public JsonResult<JSONObject> getOdFlow(String startDate, String endDate) throws ExecutionException, InterruptedException {
		TreeMap<String, Object> param = new TreeMap<>();
		param.put("startDate", startDate);
		param.put("endDate", endDate);
		// 省内
		param.put("type", "0");
		// 异步调用
		Future<List<JSONObject>> odFlowSn = taskExecutor.submit(() -> brainFlowRankService.getOdFlow(param, true));

		TreeMap<String, Object> param1 = new TreeMap<>();
		param1.put("startDate", startDate);
		param1.put("endDate", endDate);

		// 入省
		param1.put("type", "1");
		Future<List<JSONObject>> odFlowIP = taskExecutor.submit(() -> brainFlowRankService.getOdFlow(param1, true));

		TreeMap<String, Object> param2 = new TreeMap<>();
		param2.put("startDate", startDate);
		param2.put("endDate", endDate);
		// 出省
		param2.put("type", "2");
		Future<List<JSONObject>> odFlowOP = taskExecutor.submit(() -> brainFlowRankService.getOdFlow(param2, true));

		/*
		 * 拥堵收费站
		 */
		PermissionDto permissionInfo = permissionService.getPermissionInfo();
		param1.put("sort", "2");
		param1.put("sortOrder", "1");
		Future<List<JSONObject>> congestService = taskExecutor.submit(() -> brainFlowRankService.getCongestFlow(param1, true, permissionInfo));

		/*
		 * 拥堵道路
		 */
		param.put("sort", "2");
		param.put("sortOrder", "1");
		Future<List<JSONObject>> congestRoad = taskExecutor.submit(() -> brainFlowRankService.getCongestFlow(param, true, permissionInfo));

		JSONObject rtn = new JSONObject();
		// 省内
		rtn.put("prov", odFlowSn.get());
		// 入省
		rtn.put("iprov", odFlowIP.get());
		// 出省
		rtn.put("oprov", odFlowOP.get());
		// 收费站
		rtn.put("toll", congestService.get());
		// 道路
		rtn.put("road", congestRoad.get());

		return JsonResult.ok(rtn);
	}

	@GetMapping("/getOdFlowDetail")
	public JsonResult<JSONObject> getOdFlowDetail(String type, String order, String startDate, String endDate)
	{
		JSONObject rtn = new JSONObject();
		TreeMap<String, Object> param = new TreeMap<>();
		param.put("type", type);
		param.put("startDate", startDate);
		param.put("endDate", endDate);
		List<JSONObject> odFlow = brainFlowRankService.getOdFlow(param, false);
		if(CollectionUtil.isNotEmpty(odFlow))
		{
			BigDecimal tVehicleFlow = BigDecimal.ZERO;
			BigDecimal tCarFlow = BigDecimal.ZERO;
			BigDecimal tTrunkFlow = BigDecimal.ZERO;
			for (JSONObject js : odFlow) {
				BigDecimal vehicleFlow = js.getBigDecimal("vehicleFlow");
				BigDecimal carFlow = js.getBigDecimal("carFlow");
				BigDecimal trunkFlow = js.getBigDecimal("trunkFlow");

				tVehicleFlow = tVehicleFlow.add(vehicleFlow);
				tCarFlow = tCarFlow.add(carFlow);
				tTrunkFlow = tTrunkFlow.add(trunkFlow);
			}

			BigDecimal carRatio = tCarFlow.multiply(new BigDecimal(100)).divide(tVehicleFlow, 2, RoundingMode.HALF_UP);
			BigDecimal truckRatio = tTrunkFlow.multiply(new BigDecimal(100)).divide(tVehicleFlow, 2, RoundingMode.HALF_UP);
			tVehicleFlow = tVehicleFlow.divide(new BigDecimal(10000), 2, RoundingMode.HALF_UP);
			tCarFlow = tCarFlow.divide(new BigDecimal(10000), 2, RoundingMode.HALF_UP);
			tTrunkFlow = tTrunkFlow.divide(new BigDecimal(10000), 2, RoundingMode.HALF_UP);
			rtn.put("vehicleFlow", tVehicleFlow);
			rtn.put("carFlow", tCarFlow);
			rtn.put("trunkFlow", tTrunkFlow);
			rtn.put("carRatio", carRatio + "%");
			rtn.put("trunkRatio", truckRatio + "%");

			if("asc".equals(order))
			{
				Collections.reverse(odFlow);
			}

			rtn.put("list", odFlow);
		}
		return JsonResult.ok(rtn);
	}

	@GetMapping("/getCongestSource")
	public JsonResult<JSONObject> getCongestSource(String eventId, @RequestParam(required = false) String gantryCode, @RequestParam(required = false)String windowMinutes)
	{
		JSONObject rtn = new JSONObject();
		TreeMap<String, Object> param = new TreeMap<>();
		param.put("eventId", eventId);
		if(StrUtil.isNotEmpty(gantryCode)) {
			param.put("gantryCode", gantryCode);
		}
		if(StrUtil.isNotEmpty(windowMinutes)) {
			param.put("windowMinutes", windowMinutes);
		}
		rtn = brainFlowRankService.getCongestSource(param);
		return JsonResult.ok(rtn);
	}

	@GetMapping("/getCongestFlowDetail")
	public JsonResult<List<JSONObject>> getCongestFlowDetail(CongestFlowQueryDto dto)
	{
		TreeMap<String, Object> param = new TreeMap<>();
		for (Field field : dto.getClass().getDeclaredFields()) {
			String name = field.getName();
            try {
				field.setAccessible(true);
				Object o = field.get(dto);
				if(o != null)
				{
					param.put(name, o.toString());
				}
			} catch (IllegalAccessException e) {
				log.error("获取参数异常", e);
            }
        }
		List<JSONObject> congestFlow = brainFlowRankService.getCongestFlow(param, false, permissionService.getPermissionInfo());

		return JsonResult.ok(congestFlow);
	}

	@GetMapping("/exportOdFlowDetail")
	public void exportOdFlowDetail(String type, String order, String startDate, String endDate, HttpServletResponse response)
	{
		TreeMap<String, Object> param = new TreeMap<>();
		param.put("type", type);
		param.put("startDate", startDate);
		param.put("endDate", endDate);
		List<JSONObject> odFlow = brainFlowRankService.getOdFlow(param, false);
		List<List<String>> rtnList = new ArrayList<>();
		if(CollectionUtil.isNotEmpty(odFlow))
		{
			if("asc".equals(order))
			{
				Collections.reverse(odFlow);
			}
			AtomicInteger i = new AtomicInteger(1);
			rtnList = odFlow.stream().map(js -> {
				List<String> rtn = new ArrayList<>();
				rtn.add(i.get() + "");
				i.incrementAndGet();

				rtn.add(js.getString("name"));
				rtn.add(js.getString("vehicleFlowRatio"));
				rtn.add(js.getString("vehicleFlowStr"));
				rtn.add(js.getString("trunkFlowStr") + "(占比" + js.getString("trunkFlowRatio") + ")");
				rtn.add(js.getString("carFlowStr") + "(占比" + js.getString("carFlowRatio") + ")");
				rtn.add(js.getString("vehicleRouteDistance"));
				rtn.add(js.getString("vehicleTravelTime"));
				return rtn;
			}).collect(Collectors.toList());
		}
		try {
			response.setCharacterEncoding("UTF-8");
			response.setHeader("content-Type", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
			response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(getOdTitle(type) + ExcelTypeEnum.XLSX.getValue(), "UTF-8"));
			EasyExcel.write(response.getOutputStream())
					.sheet(getOdTitle(type))
					.head(getOdHead())
					.registerWriteHandler(new Custemhandler())
					.doWrite(rtnList);
		}
		catch (Exception e) {
			response.resetBuffer();
			response.setContentType("application/json");
			response.setCharacterEncoding("utf-8");
			Map<String, String> map = new HashMap<>(2);
			map.put("status", "failure");
			map.put("message", "下载文件失败" + e.getMessage());
			try {
				response.getWriter().println(JSON.toJSONString(map));
			} catch (IOException e1) {
				log.error("导出文件失败", e1);
			}
		}
	}

	@GetMapping("/exportCongestFlowDetail")
	public void exportCongestFlowDetail(CongestFlowQueryDto dto, HttpServletResponse response)
	{
		JsonResult<List<JSONObject>> res = this.getCongestFlowDetail(dto);
		List<JSONObject> data = res.getData();
		if(CollectionUtil.isNotEmpty(data))
		{
			String title = getCongestTitle(dto.getType());
			List<List<String>> rtnList = data.stream().map(js -> {
				List<String> rtn = new ArrayList<>();
				rtn.add(js.getString("orgName"));
				if("0".equals(dto.getType())) {
					rtn.add(js.getString("sectionLongName"));
				}else if("1".equals(dto.getType())) {
					rtn.add(js.getString("tollName"));
				}
				rtn.add(js.getString("direction"));
				rtn.add(js.getString("startTime"));
				rtn.add(js.getString("endTime"));
				rtn.add(js.getString("congestDuration"));
				rtn.add(js.getString("level"));
				String isAccurate = js.getString("isAccurate");
				if(StrUtil.isNotBlank(isAccurate))
				{
					isAccurate = "1".equals(isAccurate) ? "是" : "否";
				}
				rtn.add(isAccurate);
				rtn.add(js.getString("reason"));
				rtn.add(js.getString("remark"));
				return rtn;
			}).collect(Collectors.toList());
			try {
				response.setCharacterEncoding("UTF-8");
				response.setHeader("content-Type", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
				response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(title + ExcelTypeEnum.XLSX.getValue(), "UTF-8"));
				EasyExcel.write(response.getOutputStream())
						.sheet(title)
						.head(getCongestHead(dto.getType()))
						.registerWriteHandler(new Custemhandler())
						.doWrite(rtnList);
			}
			catch (Exception e) {
				response.resetBuffer();
				response.setContentType("application/json");
				response.setCharacterEncoding("utf-8");
				Map<String, String> map = new HashMap<>(2);
				map.put("status", "failure");
				map.put("message", "下载文件失败" + e.getMessage());
				try {
					response.getWriter().println(JSON.toJSONString(map));
				} catch (IOException e1) {
					log.error("导出文件失败", e1);
				}
			}
		}

	}

	@GetMapping("/export")
	@ApiOperation("数据_流量列表导出")
	public void exportList(@Validated QueryListDto dto, HttpServletResponse response){
		List<ResultListDto> result = this.getList(dto).getData();
		List<List<String>> rtnList = new ArrayList<>();
		String flowName = dto.getFlowName();

		String on = dto.getOrgName();
		if(StrUtil.isNotEmpty(on)) {
			result = result.stream().filter(o -> o.getOrgName().contains(on)).collect(Collectors.toList());
		}
		String name = dto.getName();
		if(StrUtil.isNotEmpty(name))
		{
			if("1".equals(flowName) || "5".equals(flowName)) {
				result = result.stream().filter(o -> o.getSectionName().contains(name)).collect(Collectors.toList());

			}else if("2".equals(flowName))
			{
				result = result.stream().filter(o -> o.getBoundaryName().contains(name)).collect(Collectors.toList());
			}else if("3".equals(flowName))
			{
				result = result.stream().filter(o -> o.getTollName().contains(name)).collect(Collectors.toList());
			}
		}
		if(CollectionUtil.isNotEmpty(result)) {

			String sectionType = dto.getSectionType();
			String type = dto.getType();
			String flowType = dto.getFlowType();
			int i = 1;
			for (ResultListDto r : result) {
				// 路段
				String sectionName = r.getSectionName();
				// 管理中心
				String orgName = r.getOrgName();
				// 省界
				String boundaryName = r.getBoundaryName();
				// 断面
				String gantryName = r.getGantryName();
				// 收费站
				String tollName = r.getTollName();

				String flow = r.getFlow();
				String carFlow = r.getCarFlow();
				String truckFlow = r.getTruckFlow();

				List<String> temp = new ArrayList<>();
				temp.add(i + "");

				if("1".equals(flowName) || "5".equals(flowName))
				{
					temp.add(sectionName);
				}else if("2".equals(flowName))
				{
					temp.add(boundaryName);
				}else if("3".equals(flowName))
				{
					temp.add(tollName);
				}

				if("1".equals(flowName) && "1".equals(flowType))
				{
					temp.add(gantryName);
				}else {
					temp.add(sectionName);
				}

				if("1".equals(flowName) && "3".equals(sectionType))
				{
					temp.remove(2);
					temp.remove(1);
				}

				if("1".equals(flowName) && "2".equals(flowType) && !"3".equals(sectionType))
				{
					temp.remove(2);
				}

				if("5".equals(flowName)) {
					temp.remove(2);

					if("3".equals(sectionType))
					{
						temp.remove(1);
					}
				}
				temp.add(orgName);
				temp.add(flow);
				if("0".equals(type) && !"5".equals(flowName))
				{
					temp.add(carFlow);
					temp.add(truckFlow);
					String rate = "";
					if(StrUtil.isNotEmpty(truckFlow) && StrUtil.isNotEmpty(flow))
					{
						BigDecimal f = new BigDecimal(flow);
						if(f.compareTo(BigDecimal.ZERO) != 0)
						{
							BigDecimal tr = new BigDecimal(truckFlow);
							BigDecimal divide = tr.multiply(new BigDecimal("100")).divide(f, 2, RoundingMode.HALF_UP);
							rate = divide + "%";
						}
					}
					temp.add(rate);
				}
				i++;
				rtnList.add(temp);
			}
		}
		try {
 			response.setCharacterEncoding("UTF-8");
			response.setHeader("content-Type", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
			response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(getMonitorRateTitle(dto.getFlowName()) + ExcelTypeEnum.XLSX.getValue(), "UTF-8"));
			EasyExcel.write(response.getOutputStream())
					.sheet(getMonitorRateTitle(dto.getFlowName()))
					.head(getMonitorRateHead(dto))
					.registerWriteHandler(new Custemhandler())
					.doWrite(rtnList);
		}
		catch (Exception e) {
			response.resetBuffer();
			response.setContentType("application/json");
			response.setCharacterEncoding("utf-8");
			Map<String, String> map = new HashMap<>(2);
			map.put("status", "failure");
			map.put("message", "下载文件失败" + e.getMessage());
			try {
				response.getWriter().println(JSON.toJSONString(map));
			} catch (IOException e1) {
				log.error("导出监控流量文件失败", e1);
			}
		}
	}

	@GetMapping("/getSectionDetail")
	@ApiOperation("数据_路段详情")
	public JsonResult<JSONObject> getSectionDetail(@Validated QueryListDto dto) {
		// 路段信息
		JSONObject sectionBase = cache.getJsonByHashCache(ElectromechanicalConstant.SECTION_CACHE, dto.getSectionCode());

		JSONObject pointJson = cache.getJsonByHashCache(ElectromechanicalConstant.CACHE_SECTION_PATH, dto.getSectionCode());
		JSONArray points = new JSONArray();
		if(null != pointJson && !pointJson.isEmpty()) {
			points = pointJson.getJSONArray("paths");
		}
		// 路段管辖范围
		JSONObject sectionRanges = brainFlowRankService.getSectionRange(cache.getJsonByHashCache(ElectromechanicalConstant.SECTION_ASSETS_CACHE, dto.getSectionCode()));
		// 断面流量
		List<ResultListDto> sectionDetail = brainFlowRankService.getSectionDetail(dto);

		/*
		 * 今天收费查昨日
		 */
//		if(TimeType0.equals(dto.getTimeType()))
//		{
//			String queryDateStr = DateUtil.formatDate(DateUtil.parse(dto.getTime(), "yyyyMMdd"));
//			String nowDateStr = DateUtil.formatDate(DateUtil.date());
//			if(nowDateStr.equals(queryDateStr))
//			{
//				queryDateStr = DateUtil.formatDate(DateUtil.offsetDay(DateUtil.date(), -1));
//				dto.setTime(queryDateStr);
//			}
//		}

		JsonResult<List<ResultListDto>> realFee = brainFlowRankService.getRealFee(dto);
		List<ResultListDto> feeList = realFee.getData();
		ResultListDto feeInfo = new ResultListDto();
		if(CollectionUtil.isNotEmpty(feeList))
		{
			feeInfo = feeList.get(0);
		}

		JSONObject rtn = new JSONObject();
		rtn.put("baseInfo", sectionBase);
		rtn.put("points", points);
		rtn.put("sectionRange", sectionRanges);
		rtn.put("sectionRate", sectionDetail);
		rtn.put("fee", feeInfo);
		return JsonResult.ok(rtn);
	}


	@Deprecated
	@GetMapping("/getRatio")
	@ApiOperation("数据_流量占比（已废弃）")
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

	@Deprecated
	@GetMapping("/getChange")
	@ApiOperation("数据_变化趋势（已废弃）")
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

	@GetMapping("/getHourTollList")
	@ApiOperation("收费站分时流量表")
	public JsonResult getHourTollList(String tollCode, @RequestParam(required = false)String dataTime)
	{
		TreeMap<String, String> header = getSignHeader();
		TreeMap<String, Object> param = new TreeMap<>();
		if(StrUtil.isNotEmpty(tollCode))
		{
			param.put("tollCode", tollCode);
		}else {
			return JsonResult.error("未传入收费站编码");
		}

		if(StrUtil.isNotEmpty(dataTime))
		{
			param.put("time", dataTime);
		}
		// 加入签名
		CameraSignUtils.sign(header, param);
		JSONObject hourTollList = brainFlowRankClient.getHourTollList(header, param);
		Integer code = hourTollList.getInteger("code");
//		JSONObject rtn = new JSONObject();
		Map<String, JSONObject> rtn = new LinkedHashMap<>(24);
		if(200 == code)
		{
			JSONArray obj = hourTollList.getJSONArray("obj");
			for (int i = 0; i < obj.size(); i++) {
				JSONObject json = obj.getJSONObject(i);
				String hour = String.format("%02d", json.getInteger("hour"));
				Integer flow = json.getInteger("flow");
				Integer carFlow = json.getInteger("carFlow");
				Integer truckFlow = json.getInteger("truckFlow");
				JSONObject temp = new JSONObject();
				temp.put("flow", flow);
				temp.put("carFlow", carFlow);
				temp.put("truckFlow", truckFlow);

				rtn.put(hour, temp);
			}


		}
		return JsonResult.ok(rtn);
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

	private String getMonitorRateTitle(String type) {
		if("1".equals(type))
		{
			return "路段流量排名";
		}
		else if("2".equals(type))
		{
			return "省界流量排名";
		}
		else if("3".equals(type))
		{
			return "收费站流量排名";
		}
		else if("5".equals(type))
		{
			return "路段通行费排名";
		}
		return "";
	}

	private List<List<String>> getMonitorRateHead(QueryListDto dto) {
		List<List<String>> list = new ArrayList<>();
		String flowName = dto.getFlowName();
		String sectionType = dto.getSectionType();
		String type = dto.getType();
		String flowType = dto.getFlowType();

		List<String> head0 = new ArrayList<>();
		head0.add("排名");

		List<String> head1 = new ArrayList<>();
		if("1".equals(flowName) || "5".equals(flowName))
		{
			head1.add("路段");
		}else if("2".equals(flowName))
		{
			head1.add("省界");
		}else if("3".equals(flowName))
		{
			head1.add("收费站");
		}

		List<String> head2 = new ArrayList<>();
		if("1".equals(flowName) && "1".equals(flowType))
		{
			head2.add("断面");
		}else {
			head2.add("路段");
		}

		List<String> head3 = new ArrayList<>();
		head3.add("管理中心");

		List<String> head4 = new ArrayList<>();
		if("5".equals(flowName))
		{
			head4.add("收费额(万元)");
		}else {
			head4.add("车流量");
		}

		list.add(head0);

		list.add(head1);

		list.add(head2);

		if("1".equals(flowName) && "3".equals(sectionType))
		{
			list.remove(head1);
			list.remove(head2);
		}

		if("1".equals(flowName) && "2".equals(flowType))
		{
			list.remove(head2);
		}

		if("5".equals(flowName)) {
			list.remove(head2);

			if("3".equals(sectionType))
			{
				list.remove(head1);
			}
		}



		list.add(head3);
		list.add(head4);

		if("0".equals(type) && !"5".equals(flowName))
		{
			List<String> head5 = new ArrayList<>();
			head5.add("客车流量");

			List<String> head6 = new ArrayList<>();
			head6.add("货车流量");

			List<String> head7 = new ArrayList<>();
			head7.add("货车占比");

			list.add(head5);
			list.add(head6);
			list.add(head7);
		}
		return list;
	}

	private String getOdTitle(String type) {
		if("1".equals(type))
		{
			return "入省段流量路线";
		}
		else if("2".equals(type))
		{
			return "出省流量路线";
		}
		else if("0".equals(type))
		{
			return "省内流量路线";
		}
		return "";
	}

	private String getCongestTitle(String type) {
		if("1".equals(type))
		{
			return "收费站拥堵明细";
		}
		else if("0".equals(type))
		{
			return "道路拥堵明细";
		}
		return "";
	}

	private List<List<String>> getOdHead() {
		List<List<String>> list = new ArrayList<>();

		List<String> head0 = new ArrayList<>();
		head0.add("排名");
		List<String> head1 = new ArrayList<>();
		head1.add("路线起点—路线终点");
		List<String> head2 = new ArrayList<>();
		head2.add("出行占比");
		List<String> head3 = new ArrayList<>();
		head3.add("总流量(万次)");
		List<String> head4 = new ArrayList<>();
		head4.add("货车流量(万次)");
		List<String> head5 = new ArrayList<>();
		head5.add("客车流量(万次)");
		List<String> head6 = new ArrayList<>();
		head6.add("车平均出行距离(km)");
		List<String> head7 = new ArrayList<>();
		head7.add("车平均出行时长(h)");

		list.add(head0);
		list.add(head1);
		list.add(head2);
		list.add(head3);
		list.add(head4);
		list.add(head5);
		list.add(head6);
		list.add(head7);

		return list;
	}

	private List<List<String>> getCongestHead(String type) {
		List<List<String>> list = new ArrayList<>();

		List<String> head0 = new ArrayList<>();
		head0.add("管养单位");
		List<String> head1 = new ArrayList<>();
		if("0".equals(type)) {
			head1.add("路段");
		}else{
			head1.add("收费站");
		}
		List<String> head2 = new ArrayList<>();
		if("0".equals(type))
		{
			head2.add("方向");
		}else{
			head2.add("出入口");
		}
		List<String> head4 = new ArrayList<>();
		head4.add("拥堵开始时间");
		List<String> head5 = new ArrayList<>();
		head5.add("拥堵结束时间");
		List<String> head6 = new ArrayList<>();
		head6.add("累计拥堵时长(分钟)");
		List<String> head7 = new ArrayList<>();
		head7.add("拥堵等级");
		List<String> head3 = new ArrayList<>();
		head3.add("信息准确");
		List<String> head8 = new ArrayList<>();
		head8.add("原因分类");
		List<String> head9 = new ArrayList<>();
		head9.add("填报内容");

		list.add(head0);
		list.add(head1);
		list.add(head2);
		list.add(head4);
		list.add(head5);
		list.add(head6);
		list.add(head7);
		list.add(head3);
		list.add(head8);
		list.add(head9);

		return list;
	}

}
