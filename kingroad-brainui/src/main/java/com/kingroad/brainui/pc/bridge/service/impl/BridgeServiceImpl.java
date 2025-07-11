package com.kingroad.brainui.pc.bridge.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.pc.bigscreen.client.IWeightApi;
import com.kingroad.brainui.pc.bigscreen.dto.MaintainBridgeInfo;
import com.kingroad.brainui.pc.bridge.dto.*;
import com.kingroad.brainui.pc.bridge.service.IBridgeService;
import com.kingroad.brainui.pc.cacheentity.basics.CacheBridgeInfo;
import com.kingroad.brainui.pc.cacheentity.basics.CacheWeighPoint;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import com.kingroad.brainui.tool.cache.util.RedisUtil;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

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

    @Resource
    private RedisUtil redisUtil;

    @Resource
    private IWeightApi weightApi;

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
            BigDecimal bigDecimal = new BigDecimal(data.getLoadRate()).multiply(new BigDecimal("100").setScale(2, BigDecimal.ROUND_HALF_UP));
            data.setLoadRate(bigDecimal.setScale(2, BigDecimal.ROUND_HALF_UP).toPlainString() + "%");
        }
        list.removeIf(e -> "0".equals(e.getOverWeight()));
        for (CacheWeighDataList dto : list) {
            if("车牌".equals(dto.getPlateNo())){
                dto.setPlateNo("未识别车牌");
            }
        }
        return list;
    }

    @Override
    public List<RealtimeMonitoringDto> getRealtimeMonitoring() {
        // 取金溪湖
        List<CacheWeighDataList> tempList = this.getDataList("G6021360124L1580");
        for (CacheWeighDataList dto : tempList) {
            if("车牌".equals(dto.getPlateNo())){
                dto.setPlateNo("未识别车牌");
            }
        }

        List<RealtimeMonitoringDto> rtnList = new ArrayList<>();
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        List<String> sectionCodes = Arrays.asList(permissionInfo.getSectionCode().split(","));

        List<CacheBridgeInfo> bridgeInfoList = new ArrayList<>();
        Map<String, CacheBridgeInfo> cacheToMap = RedisCacheConvertUtils.getCacheToMap(CacheBridgeInfo.class);
        cacheToMap.forEach((k,v) -> {
            CacheBridgeInfo cacheBridgeInfo = cacheToMap.get(k);
            cacheBridgeInfo.setKeyCode(k);
            if(sectionCodes.contains(cacheBridgeInfo.getSectionCode())){
                bridgeInfoList.add(cacheBridgeInfo);
            }
        });

        //时间倒序取前十
        tempList.sort((e1,e2) -> DateUtil.parse(e2.getCheckTime()).compareTo(DateUtil.parse(e1.getCheckTime())));
        List<CacheWeighDataList> tempList2 = tempList.stream().limit(10).collect(Collectors.toList());

        tempList2.forEach(e -> {
            Optional<CacheBridgeInfo> bridgeInfo = bridgeInfoList.stream().filter(x -> "G6021360124L1580".equals(x.getBridgeCode())).findFirst();
            RealtimeMonitoringDto dto = new RealtimeMonitoringDto();
            if(bridgeInfo.isPresent()){
                dto.setKeyCode(bridgeInfo.get().getKeyCode());
                dto.setBridgeName(bridgeInfo.get().getBridgeName());
                dto.setBridgeCode(bridgeInfo.get().getBridgeCode());
                dto.setOverLoad(e.getOverWeight());
                dto.setTime(e.getCheckTime());
                dto.setLatitude(bridgeInfo.get().getLatitude());
                dto.setLongitude(bridgeInfo.get().getLongitude());
                dto.setSpanType(bridgeInfo.get().getSpanType());
                dto.setPlateNo(e.getPlateNo());
            }
            rtnList.add(dto);
        });
        return rtnList;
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
            if(sectionCodes.contains(cacheBridgeInfo.getSectionCode())){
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

        List<MaintainBridgeInfo> bridgeInfoList = new ArrayList<>();
        Map<String, MaintainBridgeInfo> cacheToMap = RedisCacheConvertUtils.getCacheToMap(MaintainBridgeInfo.class);
        cacheToMap.forEach((k,v) -> {
            MaintainBridgeInfo cacheBridgeInfo = cacheToMap.get(k);
            cacheBridgeInfo.setKeyCode(k);
            if(sectionCodes.contains(cacheBridgeInfo.getSectionCode())){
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

    @Override
    public List<CacheWeighPoint> getWeighPointList() {
        List<CacheWeighPoint> rtnList = new ArrayList<>();
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgLevel = permissionInfo.getOrgLevel();
        String orgCode = permissionInfo.getOrgCode();

        Map<String, CacheWeighPoint> cacheToMap = RedisCacheConvertUtils.getCacheToMap(CacheWeighPoint.class);
        cacheToMap.forEach((k,v) -> {
            CacheWeighPoint point = cacheToMap.get(k);
            point.setKeyCode(k);
            String pointType = point.getPointType();
            if(CacheWeighPoint.BRIDGE.equals(pointType)){
                CacheBridgeInfo cacheByKey = RedisCacheConvertUtils.getCacheByKey(point.getSfbm(), CacheBridgeInfo.class);
                point.setOrgCode(cacheByKey.getOrgCode());
                point.setOrgName(cacheByKey.getOrgName());
            }

            if(orgLevel.equals(ElectromechanicalConstantPC.PERMISSION_GLZX))
            {
                if(orgCode.equals(point.getOrgCode()))
                {
                    rtnList.add(point);
                }
            }else {
                rtnList.add(point);
            }
        });
        return rtnList;
    }

    @Override
    public List<RealtimeMonitoringDto> getRealtimeMonitoringNew() {
        List<RealtimeMonitoringDto> rtnList = new ArrayList<>();

        Map<String, CacheWeighPoint> cacheWeighPointMap = RedisCacheConvertUtils.getCacheToMap(CacheWeighPoint.class);
        Set<String> codes = cacheWeighPointMap.keySet();

        for (String code : codes) {
            List<CacheWeighDataList> list = this.getDataList(code);
            for (CacheWeighDataList weigh : list) {
                RealtimeMonitoringDto dto = new RealtimeMonitoringDto();
                dto.setBridgeCode(code);
                dto.setPlateNo(weigh.getPlateNo());
                dto.setBridgeName(weigh.getLocation());
                dto.setTime(weigh.getCheckTime());
                CacheWeighPoint cacheWeighPoint = cacheWeighPointMap.get(code);
                if(CacheWeighPoint.BRIDGE.equals(cacheWeighPoint.getPointType())){
                    CacheBridgeInfo cacheByKey = RedisCacheConvertUtils.getCacheByKey(cacheWeighPoint.getSfbm(), CacheBridgeInfo.class);
                    dto.setOrgName(cacheByKey.getOrgName());
                    rtnList.add(dto);
                }
            }
        }
        for (RealtimeMonitoringDto dto : rtnList) {
            if("车牌".equals(dto.getPlateNo())){
                dto.setPlateNo("未识别车牌");
            }
        }

        //时间倒序取前十
        rtnList.sort((e1,e2) -> DateUtil.parse(e2.getTime()).compareTo(DateUtil.parse(e1.getTime())));
        return rtnList.stream().limit(10).collect(Collectors.toList());
    }

    @Override
    public JSONObject getDataList(String bridgeCode, String type) {
        JSONObject rtn = new JSONObject();
        String dateStart = DateUtil.formatDateTime(DateUtil.beginOfDay(DateUtil.date()));
        String dateEnd = DateUtil.formatDateTime(DateUtil.endOfDay(DateUtil.date()));

        int page = 1;
        int pageSize = 1000;
        JSONObject json = this.getBorderWeightWithImages(bridgeCode, type, dateStart, dateEnd, page, pageSize);
        if(null != json)
        {
            Integer total = json.getInteger("totalRows");
            JSONArray array = json.getJSONArray("result");
            while(total > pageSize * page)
            {
                json = this.getBorderWeightWithImages(bridgeCode, type, dateStart, dateEnd, ++page, pageSize);
                array.addAll(json.getJSONArray("result"));
                total = json.getInteger("totalRows");
            }

            BigDecimal hun = new BigDecimal(100);
            List<JSONObject> list = IntStream.range(0, array.size()).mapToObj(array::getJSONObject).collect(Collectors.toList());
            Map<String, List<JSONObject>> axiNumTempMap = list.stream().collect(Collectors.groupingBy(j -> j.getString("axleNum")));
            LinkedHashMap<String, List<JSONObject>> overWeightMap = list.stream().collect(Collectors.groupingBy(j -> j.getString("isOverweight"), LinkedHashMap::new, Collectors.toList()));
            List<String> collect = axiNumTempMap.keySet().stream().sorted().collect(Collectors.toList());
            LinkedHashMap<String, List<JSONObject>> axiNumMap = new LinkedHashMap<>();
            for (String s : collect) {
                axiNumMap.put(s, axiNumTempMap.get(s));
            }

            /*
             * 过载重量，即list中vehicleWeight合计
             */
            BigDecimal vehicleWeightTotal = list.stream()
                                                .filter(j -> null != j.getString("vehicleWeight"))
                                                .map(j -> new BigDecimal(j.getString("vehicleWeight")))
                                                .reduce(BigDecimal.ZERO, BigDecimal::add);
            rtn.put("totalWeight", vehicleWeightTotal);

            // 轴数统计
            CacheWeighDataRatio ratio = new CacheWeighDataRatio();
            ratio.setAxleNumRatio(axiNumMap.entrySet().stream().map(e -> {
                NameValueDto dto = new NameValueDto();
                dto.setName(e.getKey());
                dto.setValue(e.getValue().size());
                return dto;
            }).collect(Collectors.toList()));

            BigDecimal overWeightNum = BigDecimal.ZERO;
            ratio.setOverloadFlow(overWeightMap.entrySet().stream().map(e -> {
                NameValueDto dto = new NameValueDto();
                if("0".equals(e.getKey()))
                {
                    dto.setName("未超重");
                }
                else{
                    dto.setName("已超重");
                }
                dto.setValue(e.getValue().size());
                return dto;
            }).collect(Collectors.toList()));

            /*
             * 图表展示实体类处理
             */
            List<AxleTableDto> axleNumTable = new ArrayList<>();
            List<String> axleNumList = new ArrayList<>();
            List<Integer> totalNumList = new ArrayList<>();
            List<Integer> overloadNumList = new ArrayList<>();
            List<String> overloadRadioList = new ArrayList<>();
            List<String> maxLoadRateList = new ArrayList<>();
            List<Integer> loadRate50UpList = new ArrayList<>();
            int overloadNum = 0;
            for (Map.Entry<String, List<JSONObject>> entry : axiNumMap.entrySet()) {
                AxleTableDto dto = new AxleTableDto();
                String key = entry.getKey();
                List<JSONObject> tempList = entry.getValue();
                dto.setTotalNum(tempList.size());
                List<JSONObject> overWeightList = tempList.stream().filter(j -> "1".equals(j.getString("isOverweight"))).collect(Collectors.toList());
                int isOverWeight = overWeightList.size();
                Optional<JSONObject> max = overWeightList.stream().max(Comparator.comparing(i -> i.getBigDecimal("loadRate")));
                dto.setAxleNum(Integer.parseInt(key));
                dto.setTotalNum(tempList.size());
                dto.setOverloadNum(isOverWeight);
                overloadNum += isOverWeight;
                if(max.isPresent())
                {
                    dto.setMaxLoadRate(max.get().getBigDecimal("loadRate").multiply(hun).setScale(2, RoundingMode.HALF_UP).toPlainString() + "%");
                }else {
                    dto.setMaxLoadRate("0%");
                }
                BigDecimal fifBig =  new BigDecimal("0.5");
                long loadRate50Up = overWeightList.stream()
                                        .filter(j -> "1".equals(j.getString("isOverweight")))
                                        .filter(j -> j.getBigDecimal("loadRate").compareTo(fifBig) > 0)
                                        .count();
                dto.setLoadRate50Up((int)loadRate50Up);

                BigDecimal totalBig = BigDecimal.ZERO;
                for (int i = 0; i < overWeightList.size(); i++) {
                    totalBig = totalBig.add(overWeightList.get(i).getBigDecimal("loadRate"));
                }
                dto.setAverageLoadRate(totalBig.multiply(hun).divide(new BigDecimal(tempList.size()), 2, RoundingMode.HALF_UP).toPlainString() + "%");
                axleNumTable.add(dto);

                dto.setOverloadRadio(new BigDecimal(dto.getOverloadNum()).multiply(hun).divide(new BigDecimal(tempList.size()), 2, RoundingMode.HALF_UP).toPlainString() + "%");

                axleNumList.add(dto.getAxleNum() + "轴");
                totalNumList.add(dto.getTotalNum());
                overloadNumList.add(dto.getOverloadNum());
                overloadRadioList.add(dto.getOverloadRadio().replace("%", ""));
                maxLoadRateList.add(dto.getMaxLoadRate().replace("%", ""));
                loadRate50UpList.add(dto.getLoadRate50Up());
            }
            ratio.setAxleNumTable(axleNumTable);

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
            rtn.put("dataRatio", JSONObject.parseObject(JSONObject.toJSONString(ratio)));

            /*
             * 基础数量统计
             */
            JSONObject trafficFlow = new JSONObject();
            trafficFlow.put("carFlow", list.size());
            trafficFlow.put("overloadFlow", overloadNum);
            rtn.put("trafficFlow", trafficFlow);
            List<JSONObject> overWeightList = overWeightMap.get("1");
            if(CollectionUtil.isNotEmpty(overWeightList)) {
                for (int i = 0; i < overWeightList.size(); i++) {
                    JSONObject temp = overWeightList.get(i);
                    temp.put("loadRate", temp.getBigDecimal("loadRate").multiply(hun).setScale(2, RoundingMode.HALF_UP).toPlainString() + "%");
                    overWeightNum = overWeightNum.add(temp.getBigDecimal("overWeight"));
                }
                rtn.put("dataList", overWeightList);
            }
            trafficFlow.put("overloadWeight", overWeightNum);
        }
        return rtn;
    }

    @Override
    public JSONObject getBorderWeightWithImages(String bridgeCode, String type, String checkTime, String checkTimeEnd, Integer limit, Integer offset) {
        JSONObject json = null;
        String token = this.getToken();
        json = weightApi.getBorderWeightWithImages(token, bridgeCode, checkTime, checkTimeEnd, limit, offset);
        return json;
    }

    private String getToken() {
        Object tokenObject = redisUtil.get("WEIGHT_TOKEN");
        if (ObjectUtils.isEmpty(tokenObject)) {
            JSONObject apiToken = weightApi.getToken();
            if (apiToken != null && StringUtils.isNotEmpty(apiToken.getString("access_token"))) {
                String token = apiToken.getString("access_token");
                int expires = apiToken.getIntValue("expires_in") - 10;
                if (expires <= 0) {
                    expires = 290;
                }
                redisUtil.set("WEIGHT_TOKEN", token, expires);
                return token;
            }
            return "";
        } else {
            return tokenObject.toString();
        }
    }

}
