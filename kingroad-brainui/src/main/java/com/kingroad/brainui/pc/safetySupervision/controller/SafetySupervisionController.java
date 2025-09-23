package com.kingroad.brainui.pc.safetySupervision.controller;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.pc.cacheentity.basics.ManageCenterOrgCache;
import com.kingroad.brainui.pc.cacheentity.business.*;
import com.kingroad.brainui.pc.cacheentity.business.inside.*;
import com.kingroad.brainui.pc.cacheentity.toll.CacheManageYesterdayObtainFeeSection;
import com.kingroad.brainui.pc.cacheentity.toll.CacheSectionYesterdayObtainFee;
import com.kingroad.brainui.pc.cacheentity.toll.NewCacheTollFee;
import com.kingroad.brainui.pc.electromechanical.dto.ElectromechanicalDto;
import com.kingroad.brainui.pc.electromechanical.dto.ElectromechanicalPointDto;
import com.kingroad.brainui.pc.maintain.dto.ElectromechanicalDetailDto;
import com.kingroad.brainui.pc.maintain.dto.MaintainDto;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.pc.safetySupervision.dto.CountDto;
import com.kingroad.brainui.pc.safetySupervision.dto.SafetySupervisionDto;
import com.kingroad.brainui.pc.safetySupervision.dto.TargetFeeDto;
import com.kingroad.brainui.pc.tollage.dto.TollFeeDto;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import com.kingroad.brainui.utils.JSONObjectImpl;
import com.kingroad.brainui.utils.ReflectBeanUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.MapUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Slf4j
@Api(tags = "pc底部数据")
@RestController
@RequestMapping("pc")
public class SafetySupervisionController {

	@Autowired
	private CacheUtil cacheUtil;

	@Autowired
	private PermissionService permissionService;

	@GetMapping("/count")
	@ApiOperation("pc底部数据统计/大屏左侧安监车辆救援/大屏右侧土建养护数据")
	public JsonResult<CountDto> getCount() {

		// 用户权限
		PermissionDto permissionInfo = permissionService.getPermissionInfo();
		String orgCode = permissionInfo.getOrgCode();
		String orgLevel = permissionInfo.getOrgLevel();
		List<String> sectionCodeList = Arrays.asList(permissionInfo.getSectionCode().split(","));

		CountDto countDto = new CountDto();
		SafetySupervisionDto result = getSafetySupervisionDto(orgCode, orgLevel);
		MaintainDto result2 = getMaintainDto(orgCode, orgLevel);
		ElectromechanicalDto result3 = getElectromechanicalDto(orgCode, orgLevel);
		//新收费业务
		NewCacheTollFee newCacheTollFee = getNewCacheTollFee(orgCode, orgLevel, sectionCodeList);

		countDto.setSafetySupervisionDto(result);
		countDto.setMaintainDto(result2);
		countDto.setElectromechanicalDto(result3);
		countDto.setTollFeeDto(new TollFeeDto());
		countDto.setNewCacheTollFee(newCacheTollFee);

		return JsonResult.ok(countDto);
	}

	@GetMapping("/getTargetFeeList")
	@ApiOperation("获取集团/路网/管理中心目标金额列表")
	public JsonResult<List<TargetFeeDto>> getTargetFeeList() {
		// 获取机构列表
		Map<String, PermissionDto> orgMap = RedisCacheConvertUtils.getCacheToMap(PermissionDto.class);
		//获取管理中心排序
		Map<String, ManageCenterOrgCache> centerOrgMap = RedisCacheConvertUtils.getCacheToMap(ManageCenterOrgCache.class);

		Map<String, Integer> centerSortMap = centerOrgMap.values().stream().collect(Collectors.toMap(ManageCenterOrgCache::getOrgCode, c -> Integer.valueOf(c.getOrgSort())));

		return JsonResult.ok(orgMap.values().stream().map(map -> {
			TargetFeeDto dto = new TargetFeeDto();
			dto.setOrgCode(map.getOrgCode());
			dto.setOrgName(map.getOrgName());
			dto.setOrgLevel(map.getOrgLevel());

			JSONObject json = cacheUtil.getJsonByHash(ElectromechanicalConstantPC.CACHE_FEE + "_" + map.getOrgCode());
			dto.setCurrentFee(Optional.ofNullable(json.getString("asYesterdayObtain")).orElse("0"));
			dto.setTargetFee(Optional.ofNullable(json.getString("insureFee")).orElse("0"));
			return dto;
		}).sorted((o1, o2) -> {
			int levelCompare = getPriority(o1.getOrgLevel()) - getPriority(o2.getOrgLevel());
			if (levelCompare != 0) return levelCompare;

			// GLZX按自己的规则处理
			if (ElectromechanicalConstantPC.PERMISSION_GLZX.equals(o1.getOrgLevel())) {
				return centerSortMap.get(o1.getOrgCode()) - centerSortMap.get(o2.getOrgCode());
			}

			return 0;
		}).collect(Collectors.toList()));
	}

	//安监救援统计
	private SafetySupervisionDto getSafetySupervisionDto(String orgCode, String orgLevel){
		SafetySupervisionDto result = new SafetySupervisionDto();
		CacheSafetySupervision cache = new CacheSafetySupervision();
		try {
			cache = RedisCacheConvertUtils.getCacheWithSuffix(() -> RedisCacheConvertUtils.getCache(CacheSafetySupervision.class), "_"+orgCode);
			/*if(ElectromechanicalConstantPC.PERMISSION_LW.equals(orgLevel) || ElectromechanicalConstantPC.PERMISSION_JT.equals(orgLevel)){
				cache = RedisCacheConvertUtils.getCache(CacheSafetySupervision.class);
			}else{
				cache = RedisCacheConvertUtils.getCacheWithSuffix(() -> RedisCacheConvertUtils.getCache(CacheSafetySupervision.class), "_"+orgCode);
			}*/
		} catch (Exception e) {
			log.error("getSafetySupervisionDto():", e.getMessage());
		}
		if(BeanUtil.isEmpty(cache)){
			result = new SafetySupervisionDto("","","","","");
			return result;
		}
		ReflectBeanUtil.copy(cache, result);
		return result;
	}

	//养护统计
	private MaintainDto getMaintainDto(String orgCode, String orgLevel){
		MaintainDto result2 = new MaintainDto();
		CacheMaintain cache2;
		JSONObject mainTi = cacheUtil.getJsonByHash(ElectromechanicalConstantPC.CACHE_MAINTAIN_YHZS + "_" + orgCode);
		JSONObject mainPr = cacheUtil.getJsonByHash(ElectromechanicalConstantPC.CACHE_MAINTAIN_PR + "_" + orgCode);
		try {
			cache2 = RedisCacheConvertUtils.getCacheWithSuffix(() -> RedisCacheConvertUtils.getCache(CacheMaintain.class),"_" + orgCode);
			/*if(ElectromechanicalConstantPC.PERMISSION_LW.equals(orgLevel) || ElectromechanicalConstantPC.PERMISSION_JT.equals(orgLevel)){
				cache2 = RedisCacheConvertUtils.getCache(CacheMaintain.class);
			}else{
				cache2 = RedisCacheConvertUtils.getCacheWithSuffix(() -> RedisCacheConvertUtils.getCache(CacheMaintain.class),"_"+orgCode);
			}*/
		} catch (Exception e) {
			List<MainOrgCoverages> orgList = new ArrayList<>();
			MainOrgCoverages moc = new MainOrgCoverages("","","");
			for (int i = orgList.size(); i < 11; i++) {
				orgList.add(moc);
			}
			cache2 = new CacheMaintain(new MainStatisticsDto(),orgList,new MainRoadDto(),new MainClassDto(),new MainClassDto());
			log.error("getMaintainDto():", e.getMessage());
		}

		List<MainOrgCoverages> list = new ArrayList<>();
		MainOrgCoverages moc = new MainOrgCoverages("","","");
		for (int i = list.size(); i < 11; i++) {
			list.add(moc);
		}

		List<MainOrgCoverages> orgCoverages = cache2.getOrgCoverages();
		if(orgCoverages.size()==0){
			orgCoverages = list;
		}
		MainStatisticsDto statistics = cache2.getStatistics();
		if(null == statistics)
		{
			statistics = new MainStatisticsDto();
		}
		statistics.setDiscoverDisease(countDisease(orgCode, orgLevel) + "");
		result2.setStatistics(statistics);
		result2.setOrgCoverages(orgCoverages);

		/*
		 * 养护公路实时巡查率
		 */
		if(null != mainPr)
		{
			statistics.setPatrolCoverage(mainPr.getString("patrolCoverage") + "%");
			JSONArray jsonArray = mainPr.getJSONArray("orgCoverages");
			orgCoverages = IntStream.range(0, jsonArray.size()).mapToObj(i -> {
				JSONObject jsonTemp = jsonArray.getJSONObject(i);
				MainOrgCoverages temp = new MainOrgCoverages();
				temp.setPatrolCoverage(jsonTemp.getString("inspectionRate") + "%");
				temp.setOrgCode(jsonTemp.getString("orgCode"));
				temp.setOrgName(jsonTemp.getString("deptName"));
				return temp;
			}).collect(Collectors.toList());
			result2.setOrgCoverages(orgCoverages);
		}


		/*
		 * 养护公路技术状况
		 */
		MainRoadDto road = mainTi.getJSONObject("road").toJavaObject(MainRoadDto.class);
		if(null != road)
		{
			road.setPqi(handlerData(road.getPqi()));
			road.setRqi(handlerData(road.getRqi()));
			road.setPwi(handlerData(road.getPwi()));
			road.setPssi(handlerData(road.getPssi()));
			road.setPbi(handlerData(road.getPbi()));
			road.setRdi(handlerData(road.getRdi()));
			road.setPci(handlerData(road.getPci()));
			road.setSri(handlerData(road.getSri()));
		}
		result2.setRoad(road);
		JSONArray bridge = mainTi.getJSONArray("bridge");
		MainClassDto briDto = handlerJson(bridge);
		result2.setBridge(briDto);
		JSONArray tunnel = mainTi.getJSONArray("tunnel");
		MainClassDto tunDto = handlerJson(tunnel);
		result2.setTunnel(tunDto);
		return result2;
	}

	private MainClassDto handlerJson(JSONArray bridge) {
		MainClassDto briDto = new MainClassDto();
		if(!bridge.isEmpty())
		{
			Integer total = 0;
			for (int i = 0; i < bridge.size(); i++) {
				JSONObject json = bridge.getJSONObject(i);
				String name = json.getString("name");
				Integer value = json.getInteger("value");
				total += value;
				if("一类".equals(name))
				{
					briDto.setA(value+"");
				}else if("二类".equals(name))
				{
					briDto.setB(value+"");
				}else if("三类".equals(name))
				{
					briDto.setC(value+"");
				}else if("四类".equals(name))
				{
					briDto.setD(value+"");
				}else if("五类".equals(name))
				{
					briDto.setG(value+"");
				}else if("未检测".equals(name))
				{
					briDto.setE(value+"");
				}
			}
			briDto.setF(total+"");
		}
		return briDto;
	}

	private String handlerData(String str)
	{
		if(StrUtil.isNotEmpty(str))
		{
			BigDecimal big = (new BigDecimal(str)).setScale(2, RoundingMode.HALF_UP);
			return big.toPlainString();
		}else {
			return "0";
		}
	}

	//机电统计
	private ElectromechanicalDto getElectromechanicalDto(String orgCode, String orgLevel){
		ElectromechanicalDto result3 = new ElectromechanicalDto();
		CacheElectromechanical cache3;
		try {
			cache3 = RedisCacheConvertUtils.getCacheWithSuffix(() -> RedisCacheConvertUtils.getCache(CacheElectromechanical.class), "_"+orgCode);
			/*if(ElectromechanicalConstantPC.PERMISSION_LW.equals(orgLevel) || ElectromechanicalConstantPC.PERMISSION_JT.equals(orgLevel)){
				cache3 = RedisCacheConvertUtils.getCache(CacheElectromechanical.class);
			}else{
				cache3 = RedisCacheConvertUtils.getCacheWithSuffix(() -> RedisCacheConvertUtils.getCache(CacheElectromechanical.class), "_"+orgCode);
			}*/
		} catch (Exception e) {
			cache3 = new CacheElectromechanical(new EleStatisticsDto(),new EleBreakdownDetailDto());
			log.error("getElectromechanicalDto():", e.getMessage());
		}
		EleStatisticsDto statistics = cache3.getStatistics();
		//EleBreakdownDetailDto eleBreakdownDetailDto = breakdownDetail();
		EleBreakdownDetailDto eleBreakdownDetailDto = cache3.getBreakdownDetail();
		if(BeanUtil.isEmpty(statistics) || BeanUtil.isEmpty(eleBreakdownDetailDto)){
			statistics = new EleStatisticsDto("","","");
			eleBreakdownDetailDto = new EleBreakdownDetailDto("0","0","0");
		}
		result3.setStatistics(statistics);
		result3.setBreakdownDetail(eleBreakdownDetailDto);
		return result3;
	}

	//新收费业务统计
	private NewCacheTollFee getNewCacheTollFee(String orgCode, String orgLevel, List<String> sectionCodeList){
		NewCacheTollFee newCacheTollFee = new NewCacheTollFee();
		NewCacheTollFee cache5 = new NewCacheTollFee();
		try {
			JSONObject json = cacheUtil.getJsonByHash(ElectromechanicalConstantPC.CACHE_FEE+"_"+ orgCode);
			cache5 = json.toJavaObject(NewCacheTollFee.class);
			/*if(ElectromechanicalConstantPC.PERMISSION_LW.equals(orgLevel) || ElectromechanicalConstantPC.PERMISSION_JT.equals(orgLevel)){
				cache5 = RedisCacheConvertUtils.getCache(NewCacheTollFee.class);
			}else{
				JSONObject json = cacheUtil.getJsonByHash(ElectromechanicalConstantPC.CACHE_FEE+"_"+ orgCode);
				cache5 = json.toJavaObject(NewCacheTollFee.class);
			}*/
		} catch (Exception e) {
			log.error("getNewCacheTollFee():", e.getMessage());
		}
		newCacheTollFee.setAsYearObtain2021(Optional.ofNullable(cache5.getAsYearObtain2021()).orElse("0"));
		newCacheTollFee.setAsYesterdayObtain(Optional.ofNullable(cache5.getAsYesterdayObtain()).orElse("0"));
		newCacheTollFee.setCompletionTaskRate2021(Optional.ofNullable(cache5.getCompletionTaskRate2021()).orElse("0"));
		newCacheTollFee.setInsureFee(Optional.ofNullable(cache5.getInsureFee()).orElse("0"));
		newCacheTollFee.setLastYearPeriodFee(Optional.ofNullable(cache5.getLastYearPeriodFee()).orElse("0"));
		newCacheTollFee.setStriveFee(Optional.ofNullable(cache5.getStriveFee()).orElse("0"));
		newCacheTollFee.setYesterdayObtainFee(Optional.ofNullable(cache5.getYesterdayObtainFee()).orElse("0"));
		newCacheTollFee.setYoy(Optional.ofNullable(cache5.getYoy()).orElse("0"));
		newCacheTollFee.setCompletionTaskRate(Optional.ofNullable(cache5.getCompletionTaskRate()).orElse("0"));

		// JT/GY/GLZX昨日实得收费排名权限过滤
		if(ElectromechanicalConstantPC.PERMISSION_LW.equals(orgLevel) || ElectromechanicalConstantPC.PERMISSION_JT.equals(orgLevel)){
			List<CacheManageYesterdayObtainFeeSection> orgYesFee = new ArrayList<>();

			Map<String, CacheManageYesterdayObtainFeeSection> cacheToMap = RedisCacheConvertUtils.getCacheToMap(CacheManageYesterdayObtainFeeSection.class);
			Collection<CacheManageYesterdayObtainFeeSection> values = cacheToMap.values();

			Iterator<CacheManageYesterdayObtainFeeSection> iterator = values.iterator();

			//获取管理中心排序
			Map<String, ManageCenterOrgCache> orgMap = RedisCacheConvertUtils.getCacheToMap(ManageCenterOrgCache.class);

			while (iterator.hasNext()){
				CacheManageYesterdayObtainFeeSection next = iterator.next();
				ManageCenterOrgCache manageCenterOrgCache = orgMap.get(next.getManageCode());
				if (manageCenterOrgCache != null){
					next.setOrgSort(manageCenterOrgCache.getOrgSort());
				}else {
					next.setOrgSort("999");
				}
				orgYesFee.add(next);
			}
			orgYesFee.sort(Comparator.comparing(x -> Integer.valueOf(x.getOrgSort())));
			newCacheTollFee.setOrgYesFee(orgYesFee);
		}else{
			List<CacheSectionYesterdayObtainFee> sectionYesFee = new ArrayList<>();
			Map<String, CacheSectionYesterdayObtainFee> cacheToMap = RedisCacheConvertUtils.getCacheToMap(CacheSectionYesterdayObtainFee.class);

			cacheToMap.forEach((k,v) -> {
				CacheSectionYesterdayObtainFee cacheSectionYesterdayObtainFee = cacheToMap.get(k);
				cacheSectionYesterdayObtainFee.setYesterdayObtainFee(new BigDecimal(cacheSectionYesterdayObtainFee.getYesterdayObtainFee()).divide(new BigDecimal(10000),2,BigDecimal.ROUND_HALF_UP).toString());
				sectionYesFee.add(cacheSectionYesterdayObtainFee);
			});
			List<CacheManageYesterdayObtainFeeSection> orgYesFee = ReflectBeanUtil.copyList(sectionYesFee, CacheManageYesterdayObtainFeeSection.class);
			orgYesFee.removeIf(x -> {
				boolean flag = true;
				for (String s : sectionCodeList) {
					if(s.equals(x.getManageCode())){
						flag = false;
						break;
					}
				}
				return flag;
			});
			newCacheTollFee.setOrgYesFee(orgYesFee);

			//路段排序
			/*Map<String, ManageCenterOrgCache> orgMap = RedisCacheConvertUtils.getCacheToMap(ManageCenterOrgCache.class);

			while (iterator.hasNext()){
				CacheManageYesterdayObtainFee next = iterator.next();
				ManageCenterOrgCache manageCenterOrgCache = orgMap.get(next.getManageCode());
				if (manageCenterOrgCache != null){
					next.setOrgSort(manageCenterOrgCache.getOrgSort());
				}else {
					next.setOrgSort("999");
				}
				orgYesFee.add(next);
			}
			orgYesFee.sort(Comparator.comparing(x -> Integer.valueOf(x.getOrgSort())));
			newCacheTollFee.setOrgYesFee(orgYesFee);*/
		}
		return newCacheTollFee;
	}

	private EleBreakdownDetailDto breakdownDetail() {
		EleBreakdownDetailDto result = new EleBreakdownDetailDto();
		List<ElectromechanicalDetailDto> breakDown = breakDown();
		int slightCount = 0;
		int generalCount = 0;
		int seriousCount = 0;
		for (ElectromechanicalDetailDto dto : breakDown) {
			switch (dto.getType()) {
			case "3":
				slightCount++;
				break;
			case "2":
				generalCount++;
				break;
			case "1":
				seriousCount++;
			}
		}
		result.setGeneralCount(generalCount + "");
		result.setSeriousCount(seriousCount + "");
		result.setSlightCount(slightCount + "");
		return result;
	}

	private List<ElectromechanicalDetailDto> breakDown() {
		List<ElectromechanicalDetailDto> result = new ArrayList<>();

		// 故障点
		Map<String, List<CacheElectromechanicalDetail>> cacheListToMap = RedisCacheConvertUtils.getCacheListToMap(CacheElectromechanicalDetail.class);
		List<ElectromechanicalPointDto> pointList = new ArrayList<>();
		for (String key : cacheListToMap.keySet()) {
			List<ElectromechanicalPointDto> list = ReflectBeanUtil.copyList(cacheListToMap.get(key),
					ElectromechanicalPointDto.class);
			pointList.addAll(list);
		}
		// 车辆
		Map<String, CacheElectromechanicalCar> cacheToMap = RedisCacheConvertUtils
				.getCacheToMap(CacheElectromechanicalCar.class);
		List<com.kingroad.brainui.pc.electromechanical.dto.PatrolCarDto> carList = cacheToMap.entrySet().stream()
				.map(entry -> {
					com.kingroad.brainui.pc.electromechanical.dto.PatrolCarDto dto = ReflectBeanUtil
							.copy(entry.getValue(), com.kingroad.brainui.pc.electromechanical.dto.PatrolCarDto.class);
					dto.setCarNo(entry.getKey());
					return dto;
				}).collect(Collectors.toList());
		carList.removeIf(carDto -> carDto.getCarNo().equals("赣A99999"));

		List<ElectromechanicalDetailDto> list1 = ReflectBeanUtil.copyList(pointList, ElectromechanicalDetailDto.class);
		for (ElectromechanicalDetailDto dto : list1) {
			if ("3".equals(dto.getLevel())) {
				dto.setType("2");// 轻微(机电level对应3,前端type对应2)
			} else if ("1".equals(dto.getLevel())) {
				dto.setType("3");// 一般
			} else {
				dto.setType("4");// 严重
			}
		}
		List<ElectromechanicalDetailDto> list2 = ReflectBeanUtil.copyList(carList, ElectromechanicalDetailDto.class);
		for (ElectromechanicalDetailDto dto : list2) {
			dto.setType("0");
		}
		result.addAll(list1);
		result.addAll(list2);
		return result;
	}

	private int countDisease(String orgCode, String orgLevel)
	{
		int i = 0;
		JSONObject cacheMaintainDisplayDisease = cacheUtil.getJsonByHash("CACHE_MAINTAIN_DISPLAY_DISEASE");
		if(cacheMaintainDisplayDisease != null)
		{
			if(orgLevel.equals(ElectromechanicalConstantPC.PERMISSION_GLZX))
			{
				for (Object value : cacheMaintainDisplayDisease.values()) {
					JSONObject json = new JSONObjectImpl((Map) value);
					if(json.getString("ZX_ORG_CODE").equals(orgCode))
					{
						i++;
					}
				}
			}else
			{
				i = cacheMaintainDisplayDisease.values().size();
			}

		}

		return i;
	}

	private int getPriority(String level) {
		switch (level) {
			case ElectromechanicalConstantPC.PERMISSION_JT: return 1;
			case ElectromechanicalConstantPC.PERMISSION_LW: return 2;
			case ElectromechanicalConstantPC.PERMISSION_GY: return 3;
			case ElectromechanicalConstantPC.PERMISSION_GLZX: return 4;
			default: return 5; // 其他情况放在最后
		}
	}

}
