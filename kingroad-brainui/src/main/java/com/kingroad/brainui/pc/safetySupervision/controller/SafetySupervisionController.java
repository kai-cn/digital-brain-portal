package com.kingroad.brainui.pc.safetySupervision.controller;

import com.kingroad.brainui.pc.cacheEntity.business.*;
import com.kingroad.brainui.pc.cacheEntity.business.inside.EleBreakdownDetailDto;
import com.kingroad.brainui.pc.cacheEntity.toll.CacheTollFee;
import com.kingroad.brainui.pc.cacheEntity.toll.NewCacheTollFee;
import com.kingroad.brainui.pc.electromechanical.dto.ElectromechanicalDto;
import com.kingroad.brainui.pc.electromechanical.dto.ElectromechanicalPointDto;
import com.kingroad.brainui.pc.maintain.dto.ElectromechanicalDetailDto;
import com.kingroad.brainui.pc.maintain.dto.MaintainDto;
import com.kingroad.brainui.pc.safetySupervision.dto.CountDto;
import com.kingroad.brainui.pc.safetySupervision.dto.SafetySupervisionDto;
import com.kingroad.brainui.pc.tollAge.dto.TollFeeDto;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import com.kingroad.brainui.utils.ReflectBeanUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
@Api(tags = "pc底部数据")
@RestController
@RequestMapping("pc")
public class SafetySupervisionController {

	@GetMapping("/count")
	@ApiOperation("pc底部数据统计/大屏左侧安监车辆救援/大屏右侧土建养护数据")
	public JsonResult<CountDto> getSafetySupervision() {
		CountDto countDto = new CountDto();
		SafetySupervisionDto result = new SafetySupervisionDto();
		MaintainDto result2 = new MaintainDto();
		ElectromechanicalDto result3 = new ElectromechanicalDto();
		TollFeeDto tollFeeDto = new TollFeeDto();
		NewCacheTollFee newCacheTollFee = new NewCacheTollFee();

		CacheSafetySupervision cache = RedisCacheConvertUtils.getCache(CacheSafetySupervision.class);
		CacheMaintain cache2 = RedisCacheConvertUtils.getCache(CacheMaintain.class);
		CacheElectromechanical cache3 = RedisCacheConvertUtils.getCache(CacheElectromechanical.class);
		CacheTollFee cache4 = RedisCacheConvertUtils.getCache(CacheTollFee.class);
		NewCacheTollFee cache5 = RedisCacheConvertUtils.getCache(NewCacheTollFee.class);

		ReflectBeanUtil.copy(cache, result);

		result2.setStatistics(cache2.getStatistics());
		result2.setRoad(cache2.getRoad());
		result2.setBridge(cache2.getBridge());
		result2.setTunnel(cache2.getTunnel());

		result3.setStatistics(cache3.getStatistics());
//		result3.setBreakdownDetail(cache3.getBreakdownDetail());
		result3.setBreakdownDetail(breakdownDetail());

		tollFeeDto.setYesterdayFee(Optional.ofNullable(cache4.getYesterdayFee().toString()).orElse("0"));
		tollFeeDto.setTollTop1(Optional.ofNullable(cache4.getTollTop1()).orElse(""));
		tollFeeDto.setTollTop1Fee(Optional.ofNullable(cache4.getTollTop1Fee().toString()).orElse("0"));
		tollFeeDto.setSectionTop1(Optional.ofNullable(cache4.getSectionTop1()).orElse(""));
		tollFeeDto.setSectionTop1Fee(Optional.ofNullable(cache4.getSectionTop1Fee().toString()).orElse("0"));
		tollFeeDto.setEtcFee(Optional.ofNullable(cache4.getEtcFee().toString()).orElse("0"));
		tollFeeDto.setOtherFee(Optional.ofNullable(cache4.getOtherFee().toString()).orElse("0"));
		tollFeeDto.setUpOrDown(Optional.ofNullable(cache4.getUpOrDown().toString()).orElse("0%"));

		newCacheTollFee.setAsYesterdayObtain(Optional.ofNullable(cache5.getAsYesterdayObtain()).orElse("17.2"));
		newCacheTollFee.setCompletionTaskRate(Optional.ofNullable(cache5.getCompletionTaskRate()).orElse("89"));
		newCacheTollFee.setInsureFee(Optional.ofNullable(cache5.getInsureFee()).orElse("175"));
		newCacheTollFee.setLastYearPeriodFee(Optional.ofNullable(cache5.getLastYearPeriodFee()).orElse("110999"));
		newCacheTollFee.setStriveFee(Optional.ofNullable(cache5.getStriveFee()).orElse("177"));
		newCacheTollFee.setYesterdayObtainFee(Optional.ofNullable(cache5.getYesterdayObtainFee()).orElse("17.2"));
		newCacheTollFee.setYoy(Optional.ofNullable(cache5.getYoy()).orElse("6.8"));

		countDto.setSafetySupervisionDto(result);
		countDto.setMaintainDto(result2);
		countDto.setElectromechanicalDto(result3);
		countDto.setTollFeeDto(tollFeeDto);
		countDto.setNewCacheTollFee(newCacheTollFee);

		return JsonResult.ok(countDto);
	}

	private EleBreakdownDetailDto breakdownDetail() {
		EleBreakdownDetailDto result = new EleBreakdownDetailDto();
		List<ElectromechanicalDetailDto> breakDown = breakDown();
		int slightCount = 0;
		int generalCount = 0;
		int seriousCount = 0;
		for (ElectromechanicalDetailDto dto : breakDown) {
			switch (dto.getType()) {
			case "2":
				slightCount++;
				break;
			case "3":
				generalCount++;
				break;
			case "4":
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
		Map<String, List<CacheElectromechanicalDetail>> cacheListToMap = RedisCacheConvertUtils
				.getCacheListToMap(CacheElectromechanicalDetail.class);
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
				dto.setType("2");// 轻微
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

}
