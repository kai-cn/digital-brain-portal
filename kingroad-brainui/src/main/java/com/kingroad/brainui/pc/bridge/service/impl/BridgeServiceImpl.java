package com.kingroad.brainui.pc.bridge.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.pc.bridge.dto.*;
import com.kingroad.brainui.pc.bridge.service.IBridgeService;
import com.kingroad.brainui.pc.cacheEntity.basics.CacheBridgeInfo;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 * BridgeServiceImpl Description
 *
 * @author 59986
 * @date 2022-08-29 10:27
 */
@Service
public class BridgeServiceImpl implements IBridgeService {

    @Resource
    private PermissionService permissionService;
    @Resource
    private CacheUtil cacheUtil;

    @Override
    public CacheWeighTrafficFlow getTrafficFlow(String bridgeCode) {
        CacheWeighTrafficFlow cacheWeighTrafficFlow =
                RedisCacheConvertUtils.getCacheWithSuffix(() -> RedisCacheConvertUtils.getCache(CacheWeighTrafficFlow.class),
                        ":" + bridgeCode);
        return cacheWeighTrafficFlow;
    }

    @Override
    public CacheWeighDataRatio getDataRatio(String bridgeCode) {
        CacheWeighDataRatio ratio =
                RedisCacheConvertUtils.getCacheWithSuffix(() -> RedisCacheConvertUtils.getCache(CacheWeighDataRatio.class),
                        ":" + bridgeCode);
        if(null != ratio)
        {
            List<AxleTableDto> axleNumTable = ratio.getAxleNumTable();
            if(CollectionUtil.isNotEmpty(axleNumTable))
            {
                axleNumTable.sort(Comparator.comparingInt(AxleTableDto::getAxleNum));
                List<String> axleNumList = new ArrayList<>();
                List<Integer> totalNumList = new ArrayList<>();
                List<Integer> overloadNumList = new ArrayList<>();
                List<String> overloadRadioList = new ArrayList<>();
                List<String> maxLoadRateList = new ArrayList<>();
                List<Integer> loadRate50UpList = new ArrayList<>();
                for (AxleTableDto axleTableDto : axleNumTable) {
                    axleNumList.add(axleTableDto.getAxleNum() + "轴");
                    totalNumList.add(axleTableDto.getTotalNum());
                    overloadNumList.add(axleTableDto.getOverloadNum());
                    overloadRadioList.add(axleTableDto.getOverloadRadio().replace("%", ""));
                    maxLoadRateList.add(axleTableDto.getMaxLoadRate().replace("%", ""));
                    loadRate50UpList.add(axleTableDto.getLoadRate50Up());
                }
                List<Object> yList = new ArrayList<>();
                yList.add(totalNumList);
                yList.add(overloadNumList);
                yList.add(overloadRadioList);
                yList.add(maxLoadRateList);
                yList.add(loadRate50UpList);

                JSONObject lineObj = new JSONObject();
                lineObj.put("xAxis", axleNumList);
                lineObj.put("yAxis", yList);

                ratio.setLineJson(lineObj);
            }
        }
        return ratio;
    }

    @Override
    public List<CacheWeighDataList> getDataList(String bridgeCode) {
        List<CacheWeighDataList> list =
                RedisCacheConvertUtils.getCacheWithSuffix(() -> RedisCacheConvertUtils.getJsonByListCache(CacheWeighDataList.class),
                        ":" + bridgeCode);
        for (CacheWeighDataList data : list) {
            BigDecimal bigDecimal = new BigDecimal(data.getLoadRate()).setScale(2, BigDecimal.ROUND_HALF_UP).multiply(new BigDecimal("100").setScale(0, BigDecimal.ROUND_DOWN));
            data.setLoadRate(bigDecimal.stripTrailingZeros().toString()+"%");
        }
        list.removeIf(e -> "0".equals(e.getOverWeight()));
        return list;
    }

    @Override
    public List<RealtimeMonitoringDto> getRealtimeMonitoring() {
        // 取金溪湖
        List<CacheWeighDataList> tempList = this.getDataList("G6021360124L1580");

        List<RealtimeMonitoringDto> rtnList = new ArrayList<>();
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        List<String> sectionCodes = Arrays.asList(permissionInfo.getSectionCode().split(","));

        List<CacheBridgeInfo> bridgeInfoList = new ArrayList<>();
        Map<String, CacheBridgeInfo> cacheToMap = RedisCacheConvertUtils.getCacheToMap(CacheBridgeInfo.class);
        cacheToMap.forEach((k,v) -> {
            CacheBridgeInfo cacheBridgeInfo = cacheToMap.get(k);
            cacheBridgeInfo.setKeyCode(k);
            if(StringUtils.isNotBlank(cacheBridgeInfo.getBridgeType()) && sectionCodes.contains(cacheBridgeInfo.getSectionCode())){
                bridgeInfoList.add(cacheBridgeInfo);
            }
        });
        List<String> collect = bridgeInfoList.stream().map(CacheBridgeInfo::getBridgeCode).collect(Collectors.toList());

        tempList.sort((e1,e2) -> DateUtil.parse(e2.getCheckTime()).compareTo(DateUtil.parse(e1.getCheckTime())));
        List<CacheWeighDataList> tempList2 = tempList.stream().limit(10).collect(Collectors.toList());

//        List<String> weighFlow = cacheUtil.getKeys(ElectromechanicalConstant.CACHE_WEIGH_FLOW + "*");
//        List<String> weighList = cacheUtil.getKeys(ElectromechanicalConstant.CACHE_WEIGH_LIST + "*");

//        for (String key : weighFlow) {
//            String replace = key.replace("CACHE_WEIGH_FLOW:", "");
//
//            RealtimeMonitoringDto realtimeMonitoringDto = new RealtimeMonitoringDto();
//            realtimeMonitoringDto.setBridgeCode(replace);
//            if(collect.contains(replace)){
//                CacheWeighTrafficFlow cacheWithSuffix = RedisCacheConvertUtils.getCacheWithSuffix(() -> RedisCacheConvertUtils.getCache(CacheWeighTrafficFlow.class),
//                        ":" + replace);
//                if(cacheWithSuffix != null){
//                    String overloadFlow = cacheWithSuffix.getOverloadFlow();
//                    realtimeMonitoringDto.setOverLoad(overloadFlow);
//                    if(weighList.contains(ElectromechanicalConstant.CACHE_WEIGH_LIST + ":" + replace)){
//                        // 称重列表
//                        List<CacheWeighDataList> list =
//                                RedisCacheConvertUtils.getCacheWithSuffix(() -> RedisCacheConvertUtils.getJsonByListCache(CacheWeighDataList.class),
//                                        ":" + replace);
//                        Optional<DateTime> max = list.stream().map(e -> DateUtil.parse(e.getCheckTime())).max(Date::compareTo);
//                        String time = DateUtil.formatDateTime(max.get());
//                        Optional<CacheWeighDataList> first = list.stream().filter(e -> e.getCheckTime().equals(time)).findFirst();
//                        realtimeMonitoringDto.setTime(time);
//                        realtimeMonitoringDto.setPlateNo(first.get().getPlateNo());
//
//                        Optional<CacheBridgeInfo> bridgeInfo = bridgeInfoList.stream().filter(e -> replace.equals(e.getBridgeCode())).findFirst();
//                        if(bridgeInfo.isPresent()){
//                            realtimeMonitoringDto.setBridgeName(bridgeInfo.get().getBridgeName());
//                            realtimeMonitoringDto.setLatitude(bridgeInfo.get().getLatitude());
//                            realtimeMonitoringDto.setLongitude(bridgeInfo.get().getLongitude());
//                            realtimeMonitoringDto.setSpanType(bridgeInfo.get().getSpanType());
//                            realtimeMonitoringDto.setKeyCode(bridgeInfo.get().getKeyCode());
//                            rtnList.add(realtimeMonitoringDto);
//                        }
//                    }
//                }
//            }
//        }
        //时间倒序
        tempList2.forEach(e -> {
            Optional<CacheBridgeInfo> bridgeInfo = bridgeInfoList.stream().filter(x -> "G6021360124L1580".equals(x.getBridgeCode())).findFirst();
            RealtimeMonitoringDto dto = new RealtimeMonitoringDto();
            dto.setKeyCode(bridgeInfo.get().getKeyCode());
            dto.setBridgeName(bridgeInfo.get().getBridgeName());
            dto.setBridgeCode(bridgeInfo.get().getBridgeCode());
//            dto.setOverLoad(bridgeInfo.get());
            dto.setTime(e.getCheckTime());
            dto.setLatitude(bridgeInfo.get().getLatitude());
            dto.setLongitude(bridgeInfo.get().getLongitude());
            dto.setSpanType(bridgeInfo.get().getSpanType());
            dto.setPlateNo(e.getPlateNo());
            rtnList.add(dto);
        });
        rtnList.sort((e1,e2) -> DateUtil.parse(e2.getTime()).compareTo(DateUtil.parse(e1.getTime())));
        List<RealtimeMonitoringDto> limit = rtnList.stream().limit(10).collect(Collectors.toList());
        return limit;
    }

    @Override
    public WeighDto getWeigh() {
        WeighDto result = new WeighDto();
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        List<String> sectionCodes = Arrays.asList(permissionInfo.getSectionCode().split(","));

        List<CacheBridgeInfo> bridgeInfoList = new ArrayList<>();
        Map<String, CacheBridgeInfo> cacheToMap = RedisCacheConvertUtils.getCacheToMap(CacheBridgeInfo.class);
        cacheToMap.forEach((k,v) -> {
            CacheBridgeInfo cacheBridgeInfo = cacheToMap.get(k);
            cacheBridgeInfo.setKeyCode(k);
            if(StringUtils.isNotBlank(cacheBridgeInfo.getBridgeType()) && sectionCodes.contains(cacheBridgeInfo.getSectionCode())){
                bridgeInfoList.add(cacheBridgeInfo);
            }
        });
        List<String> collect = bridgeInfoList.stream().map(CacheBridgeInfo::getBridgeCode).collect(Collectors.toList());

        List<String> weighFlow = cacheUtil.getKeys(ElectromechanicalConstant.CACHE_WEIGH_FLOW + "*");

        int i = 0;
        for (String key : weighFlow) {
            String replace = key.replace("CACHE_WEIGH_FLOW:", "");
            if(collect.contains(replace)){
                i++;
            }
        }
        result.setWeighNum(String.valueOf(i));
        result.setTotalNum(String.valueOf(bridgeInfoList.size()));
        return result;
    }

    @Override
    public BridgeCount getBridgeCount() {
        BridgeCount result = new BridgeCount();

        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        List<String> sectionCodes = Arrays.asList(permissionInfo.getSectionCode().split(","));

        List<CacheBridgeInfo> bridgeInfoList = new ArrayList<>();
        Map<String, CacheBridgeInfo> cacheToMap = RedisCacheConvertUtils.getCacheToMap(CacheBridgeInfo.class);
        cacheToMap.forEach((k,v) -> {
            CacheBridgeInfo cacheBridgeInfo = cacheToMap.get(k);
            cacheBridgeInfo.setKeyCode(k);
            if(StringUtils.isNotBlank(cacheBridgeInfo.getBridgeType()) && sectionCodes.contains(cacheBridgeInfo.getSectionCode())){
                bridgeInfoList.add(cacheBridgeInfo);
            }
        });

        long supSpan = bridgeInfoList.stream().filter(e -> "1".equals(e.getSpanType())).count();
        long longSpan = bridgeInfoList.stream().filter(e -> "2".equals(e.getSpanType())).count();
        long msSpan = bridgeInfoList.stream().filter(e -> "3".equals(e.getSpanType()) || "4".equals(e.getSpanType())).count();

        result.setTotal(bridgeInfoList.size());
        result.setSupNum((int)supSpan);
        result.setLongNum((int)longSpan);
        result.setMiddleSmallNum((int)msSpan);
        return result;
    }

    @Override
    public CacheBridgeTechnical getBridgeTechnical() {
        CacheBridgeTechnical result = new CacheBridgeTechnical();
        /*//根据路段筛选并统计数据
        AtomicReference<Integer> stable = new AtomicReference<>(0);
        AtomicReference<Integer> rise = new AtomicReference<>(0);
        AtomicReference<Integer> decline = new AtomicReference<>(0);

        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        List<String> sectionCodes = Arrays.asList(permissionInfo.getSectionCode().split(","));

        Map<String, CacheBridgeTechnical> cacheToMap = RedisCacheConvertUtils.getCacheToMap(CacheBridgeTechnical.class);
        cacheToMap.forEach((k,v) -> {
            if(sectionCodes.contains(k)){
                stable.updateAndGet(v1 -> v1 + v.getStable());
                rise.updateAndGet(v1 -> v1 + v.getRise());
                decline.updateAndGet(v1 -> v1 + v.getDecline());
            }
        });
        result.setStable(stable.get());
        result.setRise(rise.get());
        result.setDecline(decline.get());*/

        result = RedisCacheConvertUtils.getCache(CacheBridgeTechnical.class);
        return result;
    }

}
