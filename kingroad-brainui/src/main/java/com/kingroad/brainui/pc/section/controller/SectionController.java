package com.kingroad.brainui.pc.section.controller;

import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.pc.cacheentity.basics.SectionCache;
import com.kingroad.brainui.pc.cacheentity.section.*;
import com.kingroad.brainui.pc.cacheentity.section.inside.BoundaryCityInsideDto;
import com.kingroad.brainui.pc.cacheentity.section.inside.FirstInsideDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.pc.section.dto.SectionInfoDto;
import com.kingroad.brainui.pc.section.dto.SectionResultDto;
import com.kingroad.brainui.pc.section.dto.SectionRightDto;
import com.kingroad.brainui.pc.section.dto.SectionTypeDto;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/12/15 09:15
 */
@Slf4j
@Api(tags = "路段信息")
@RestController
@RequestMapping("pc/section")
public class SectionController {
    @Autowired
    private CacheUtil cache;
    @Autowired
    private PermissionService permissionService;

    @Value("${section.flow.one}")
    Integer flowOne;

    @Value("${section.flow.tow}")
    Integer flowTow;

    @Value("${section.flow.three}")
    Integer flowThree;

    @Value("${section.accident.one}")
    Integer accidentOne;

    @Value("${section.accident.tow}")
    Integer accidentTow;

    @Value("${section.accident.three}")
    Integer accidentThree;

    @Value("${section.fees.one}")
    Integer feesOne;

    @Value("${section.fees.tow}")
    Integer feesTow;

    @Value("${section.fees.three}")
    Integer feesThree;

    @Deprecated
    @GetMapping("/infoList")
    @ApiOperation("路段_当日流量（画点数据未定）（已废弃）")
    public JsonResult<SectionResultDto> infoList(@Validated SectionTypeDto dto) {
        SectionResultDto result;
        String type = dto.getType();
        switch (type) {
            case "1":// 当日流量
                result = todayFlowList();
                break;
            case "2":// 当日事故
                result = todayAccidentList();
                break;
            case "3":// 昨日收费
                result = yesterdayFeesList();
                break;
            default:// 当日流量
                result = todayFlowList();
        }
        return JsonResult.ok(result);
    }

    public SectionResultDto todayFlowList() {
        SectionResultDto result = new SectionResultDto();
        List<SectionInfoDto> list = new ArrayList<>();
        Map<String, SectionCache> sectionMap = RedisCacheConvertUtils.getCacheToMap(SectionCache.class);
        Map<String, SectionTodayFlowCache> cacheToMap = RedisCacheConvertUtils.getCacheToMap(SectionTodayFlowCache.class);
        for (String key:cacheToMap.keySet()) {
            SectionInfoDto sectionInfoDto = new SectionInfoDto();
            SectionTodayFlowCache cacheDto = cacheToMap.get(key);
            String num = cacheDto.getNum();
            Integer integer = Integer.valueOf(num);
            sectionInfoDto.setNum(num);
            String level = integer<=flowOne?"1":integer<=flowTow?"2":integer<flowThree?"3":"4";
            sectionInfoDto.setLevel(level);
            sectionInfoDto.setRank(cacheDto.getRank());
            sectionInfoDto.setUpdateTime(cacheDto.getUpdateTime());
            sectionInfoDto.setSectionCode(key);
            for (String sectionKey:sectionMap.keySet()) {
                if (key.equals(sectionKey)){
                    SectionCache sectionCache = sectionMap.get(sectionKey);
                    sectionInfoDto.setSectionName(sectionCache.getSectionName());
                    sectionInfoDto.setOrgCode(sectionCache.getOrgCode());
                    sectionInfoDto.setOrgName(sectionCache.getOrgName());
                }
            }
            list.add(sectionInfoDto);
        }
        if (list.isEmpty()){
            result.setSectionInfoList(list);
            return result;
        }
        List<SectionInfoDto> collect = list.stream().sorted(Comparator.comparing(x -> Integer.valueOf(x.getRank()))).collect(Collectors.toList());
        result.setSectionInfoList(collect);
        result.setUpdateTime(list.get(0).getUpdateTime());
        return result;
    }

    public SectionResultDto todayAccidentList() {
        SectionResultDto result = new SectionResultDto();

        List<SectionInfoDto> list = new ArrayList<>();
        Map<String, SectionCache> sectionMap = RedisCacheConvertUtils.getCacheToMap(SectionCache.class);
        Map<String, SectionTodayAccidentCache> cacheToMap = RedisCacheConvertUtils.getCacheToMap(SectionTodayAccidentCache.class);
        for (String key:cacheToMap.keySet()) {
            SectionInfoDto sectionInfoDto = new SectionInfoDto();
            SectionTodayAccidentCache cacheDto = cacheToMap.get(key);
            String num = cacheDto.getNum();
            Integer integer = Integer.valueOf(num);
            sectionInfoDto.setNum(num);
            String level = integer<=accidentOne?"1":integer<=accidentTow?"2":integer<accidentThree?"3":"4";
            sectionInfoDto.setLevel(level);
            sectionInfoDto.setRank(cacheDto.getRank());
            sectionInfoDto.setUpdateTime(cacheDto.getUpdateTime());
            sectionInfoDto.setSectionCode(key);
            for (String sectionKey:sectionMap.keySet()) {
                if (key.equals(sectionKey)){
                    SectionCache sectionCache = sectionMap.get(sectionKey);
                    sectionInfoDto.setSectionName(sectionCache.getSectionName());
                    sectionInfoDto.setOrgCode(sectionCache.getOrgCode());
                    sectionInfoDto.setOrgName(sectionCache.getOrgName());
                    list.add(sectionInfoDto);
                }
            }
        }
        if (list.isEmpty()){
            result.setSectionInfoList(list);
            return result;
        }
        List<SectionInfoDto> collect = list.stream().sorted(Comparator.comparing(x -> Integer.valueOf(x.getRank()))).collect(Collectors.toList());
        result.setSectionInfoList(collect);
        result.setUpdateTime(list.get(0).getUpdateTime());
        return result;
    }

    public SectionResultDto yesterdayFeesList() {
        SectionResultDto result = new SectionResultDto();

        List<SectionInfoDto> list = new ArrayList<>();
        Map<String, SectionCache> sectionMap = RedisCacheConvertUtils.getCacheToMap(SectionCache.class);
        Map<String, SectionYesterdayFeeCache> cacheToMap = RedisCacheConvertUtils.getCacheToMap(SectionYesterdayFeeCache.class);
        for (String key:cacheToMap.keySet()) {
            SectionInfoDto sectionInfoDto = new SectionInfoDto();
            SectionYesterdayFeeCache cacheDto = cacheToMap.get(key);
            String num = cacheDto.getNum();
            Integer integer = Integer.valueOf(num);
            sectionInfoDto.setNum(num);
            String level = integer<=feesOne?"1":integer<=feesTow?"2":integer<feesThree?"3":"4";
            sectionInfoDto.setLevel(level);
            sectionInfoDto.setRank(cacheDto.getRank());
            sectionInfoDto.setSectionCode(key);
            for (String sectionKey:sectionMap.keySet()) {
                if (key.equals(sectionKey)){
                    SectionCache sectionCache = sectionMap.get(sectionKey);
                    sectionInfoDto.setSectionName(sectionCache.getSectionName());
                    sectionInfoDto.setOrgCode(sectionCache.getOrgCode());
                    sectionInfoDto.setOrgName(sectionCache.getOrgName());
                }
            }
            list.add(sectionInfoDto);
        }
        List<SectionInfoDto> collect = list.stream().sorted(Comparator.comparing(x -> Integer.valueOf(x.getRank()))).collect(Collectors.toList());
        result.setSectionInfoList(collect);
        return result;
    }

    @GetMapping("/rightBoard")
    @ApiOperation("路段_右侧板块/大屏左-省界地市")
    public JsonResult<SectionRightDto> rightBoard() {
        SectionRightDto result = new SectionRightDto();

        //权限过滤
        String orgCode = permissionService.getPermissionInfo().getOrgCode();

        SectionYesterdayFirstFlowCache firstFlowCache = RedisCacheConvertUtils.getCache(SectionYesterdayFirstFlowCache.class);
        SectionYesterdayFirstCache firstCache = RedisCacheConvertUtils.getCache(SectionYesterdayFirstCache.class);
        //BoundaryCityFlowRankCache bcCache = RedisCacheConvertUtils.getCache(BoundaryCityFlowRankCache.class);
        BoundaryFlowRankCache bcCache = RedisCacheConvertUtils.getCacheWithSuffix(() -> RedisCacheConvertUtils.getCache(BoundaryFlowRankCache.class),"_"+orgCode);
        FirstInsideDto firstInsideDto = new FirstInsideDto();
        firstInsideDto.setFirstNum(firstFlowCache.getFirstNum());
        firstInsideDto.setTotal(firstFlowCache.getTotal());
        firstInsideDto.setSectionCode(firstFlowCache.getSectionCode());
        firstInsideDto.setSectionName(firstFlowCache.getSectionName());
        result.setFlow(firstInsideDto);
        result.setAccident(firstCache.getAccident());
        result.setFee(firstCache.getFee());
        List<BoundaryCityInsideDto> collect = bcCache.getBoundaryFlowList().stream().sorted(Comparator.comparing(x -> Integer.valueOf(x.getRank()))).collect(Collectors.toList());
        result.setBoundaryFlowList(collect);
        List<BoundaryCityInsideDto> collect2 = bcCache.getCityFlowList().stream().sorted(Comparator.comparing(x -> Integer.valueOf(x.getRank()))).collect(Collectors.toList());
        result.setCityFlowList(collect2);

        return JsonResult.ok(result);
    }
}
