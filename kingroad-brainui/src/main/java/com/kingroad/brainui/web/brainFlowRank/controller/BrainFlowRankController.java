package com.kingroad.brainui.web.brainFlowRank.controller;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.pc.cacheEntity.servicearea.ServiceAreaFlowRankDetail;
import com.kingroad.brainui.pc.cacheEntity.servicearea.ServiceAreaInfo;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import com.kingroad.brainui.utils.AuthFilterUtil;
import com.kingroad.brainui.utils.DateUtils;
import com.kingroad.brainui.utils.ReflectBeanUtil;
import com.kingroad.brainui.web.brainFlowRank.client.BrainFlowRankClient;
import com.kingroad.brainui.web.brainFlowRank.dto.*;
import com.kingroad.brainui.web.brief.dto.*;
import com.kingroad.brainui.web.flow.client.TrafficFlowService;
import com.kingroad.brainui.web.video.util.CameraSignUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.time.DateFormatUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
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

	@Autowired
	private BrainFlowRankClient brainFlowRankClient;

	@Autowired
	private PermissionService permissionService;

	@Autowired
	AuthFilterUtil authFilterUtil;

	@Autowired
	private CacheUtil cache;

	static final String BULLETIN = "bulletin";
	static final String SECTIONFLOWLIST = "sectionFlowList";
	static final String BOUNDARYFLOWLIST = "boundaryFlowList";
	static final String TOLLFLOWLIST = "tollFlowList";
	static final String SERVICEFLOWLIST = "serviceFlowList";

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
//				result = new ArrayList<>();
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
		if ("".equals(dto.getOrgCode()) || dto.getOrgCode()==null){
			for (String key:strings) {
				ResultCacheDto resultCacheDto = json.getJSONObject(key).toJavaObject(ResultCacheDto.class);
				if (resultCacheDto.getServiceCode()!=null && !"".equals(resultCacheDto.getServiceCode()) && resultCacheDto!=null){
					result.add(resultCacheDto);
				}
			}
		}else {
			for (String key:strings) {
				String orgCode = json.getJSONObject(key).getString("orgCode");
				if (dto.getOrgCode().equals(orgCode)){
					ResultCacheDto resultCacheDto = json.getJSONObject(key).toJavaObject(ResultCacheDto.class);
					if (resultCacheDto.getServiceCode()!=null && !"".equals(resultCacheDto.getServiceCode()) && resultCacheDto!=null){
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
		if ("".equals(dto.getOrgCode()) || dto.getOrgCode()==null){
			for (String key:strings) {
				ResultCacheDto resultCacheDto = json.getJSONObject(key).toJavaObject(ResultCacheDto.class);
				if (resultCacheDto.getTollCode()!=null && !"".equals(resultCacheDto.getTollCode()) && resultCacheDto!=null){
					result.add(resultCacheDto);
				}
			}
		}else {
			for (String key:strings) {
				String orgCode = json.getJSONObject(key).getString("orgCode");
				if (dto.getOrgCode().equals(orgCode)){
					ResultCacheDto resultCacheDto = json.getJSONObject(key).toJavaObject(ResultCacheDto.class);
					if (resultCacheDto.getTollCode()!=null && !"".equals(resultCacheDto.getTollCode()) && resultCacheDto!=null){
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
				if (resultCacheDto.getGantryCode()!=null && !"".equals(resultCacheDto.getGantryCode()) && resultCacheDto!=null){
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
					if (resultCacheDto.getGantryCode()!=null && !"".equals(resultCacheDto.getGantryCode()) && resultCacheDto!=null){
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
				if (resultCacheDto.getSectionCode()!=null && !"".equals(resultCacheDto.getSectionCode()) && resultCacheDto!=null){
					result.add(resultCacheDto);
				}
			}
		}else {
			for (String key:strings) {
				String orgCode = json.getJSONObject(key).getString("orgCode");
				if (dto.getOrgCode().equals(orgCode)){
					ResultCacheDto resultCacheDto = json.getJSONObject(key).toJavaObject(ResultCacheDto.class);
					if (resultCacheDto.getSectionCode()!=null && !"".equals(resultCacheDto.getSectionCode()) && resultCacheDto!=null){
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
			feeListService.setFeelReal(new BigDecimal(feeListService.getFeelReal()).divide(new BigDecimal(10000),2,BigDecimal.ROUND_HALF_UP).toString());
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
				param.put("idCard", dto.getIdCard());
				param.put("serviceCode", dto.getServiceCode());
				result = sendPostGetList(param, "getServiceList", "服务区流量_列表",dto.getOrder().equals(ASC)?true:dto.getOrder().equals(DESC)?false:true,false);
				/*result = JsonResult.ok(new ArrayList<>());*/
				break;
			case FEE:
				QueryFeeDto queryFeeDto = new QueryFeeDto();
				queryFeeDto.setOrder(dto.getOrder());
				queryFeeDto.setTime(DateUtil.format(dto.getTime(), "yyyy-MM-dd"));
				queryFeeDto.setTimeType(dto.getTimeType());
				result = getRealFee(queryFeeDto);
				break;
			default:
				return JsonResult.error("参数错误");
		}
		return result;
	}

	/**
	 * 更多实得收费
	 * @param dto
	 * @return
	 */
	private JsonResult<List<ResultListDto>> getRealFee(@Validated QueryFeeDto dto){
		List<ResultListDto> rtnList = new ArrayList<>();
		PermissionDto permissionInfo = permissionService.getPermissionInfo();
		if(null == permissionInfo){
			return JsonResult.ok();
		}
		String orgCode = permissionInfo.getOrgCode();
		String orgLevel = permissionInfo.getOrgLevel();

		// 更多实得通行费
		TreeMap<String, String> header = getSignHeader();
		TreeMap<String, Object> paramMap = new TreeMap<>();
		paramMap.put("orgCode", orgCode);
		paramMap.put("orgLevel", orgLevel);
		String format = "";
		String timeType = dto.getTimeType();
		if("0".equals(timeType)){ //日月年
			format = "yyyy-MM-dd";
		}else if("1".equals(timeType)){ //年月
			format = "yyyy-MM";
		}else{
			format = "yyyy"; //年
		}
		DateTime parse = DateUtil.parse(dto.getTime(), format);
		paramMap.put("date", DateUtil.format(parse, format));
		// 加入签名
		CameraSignUtils.sign(header, paramMap);
		JSONObject feeObject = trafficFlowService.getFeeList(header, paramMap);

		if(JsonResult.STATUS_CODE_OK == feeObject.getInteger("code")){

			JSONArray array = feeObject.getJSONArray("list");
			for (int i = 0; i < array.size(); i++) {
				JSONObject jsonObject = array.getJSONObject(i);
				jsonObject.put("flow", jsonObject.getString("feelReal"));
				jsonObject.put("orgName", jsonObject.getString("manageName"));
				String sectionName = jsonObject.getString("sectionName");
				if(!sectionName.contains("段")){
					sectionName += "段";
				}
				jsonObject.put("sectionName", jsonObject.getString("roadCode") + jsonObject.getString("roadName") + sectionName);
			}
			rtnList = array.toJavaList(ResultListDto.class);
			if(CollectionUtil.isNotEmpty(rtnList)){
				for (ResultListDto fee : rtnList) {
					String feelReal = fee.getFlow();
					if(StrUtil.isNotEmpty(feelReal) && NumberUtil.isNumber(feelReal)){
						BigDecimal bigDecimal = new BigDecimal(feelReal);
						feelReal = bigDecimal.multiply(new BigDecimal(0.0001d))
								.setScale(2, RoundingMode.HALF_UP).toPlainString();
						fee.setFlow(feelReal);
					}
				}
			}
		}

		if("asc".equals(dto.getOrder())){
			rtnList.sort(((o1, o2) -> {
				BigDecimal b1 = new BigDecimal(o1.getFlow());
				BigDecimal b2 = new BigDecimal(o2.getFlow());
				return b1.compareTo(b2);
			}));
		}else{
			rtnList.sort(((o1, o2) -> {
				BigDecimal b1 = new BigDecimal(o1.getFlow());
				BigDecimal b2 = new BigDecimal(o2.getFlow());
				return b2.compareTo(b1);
			}));
		}
		return JsonResult.ok(rtnList);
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
