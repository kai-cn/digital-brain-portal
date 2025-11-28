package com.kingroad.brainui.pc.bigscreen.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.pc.bigscreen.dto.CacheSjMaintain;
import com.kingroad.brainui.pc.bigscreen.dto.MaintainBridgeInfo;
import com.kingroad.brainui.pc.bigscreen.dto.MaintainTunnel;
import com.kingroad.brainui.pc.bigscreen.service.IMaintainCloudService;
import com.kingroad.brainui.pc.cacheentity.basics.*;
import com.kingroad.brainui.pc.cacheentity.basics.inside.*;
import com.kingroad.brainui.pc.cacheentity.business.CacheElectromechanicalDetail;
import com.kingroad.brainui.pc.electromechanical.dto.ElectromechanicalPointDto;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import com.kingroad.brainui.utils.ReflectBeanUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

/**
 * MaintainServiceImpl
 * service实现类
 *
 * @author lew
 * @date 2022-06-27 11:16
 */
@Slf4j
@Service
public class MaintainCloudServiceImpl implements IMaintainCloudService {

    @Resource
    private CacheUtil cacheUtil;

    private final String diseaseMainTypeKey = "隧道、路基路面、交安、桥涵、其他";

    @Override
    public MileageDto getMileageCache(String orgCode) {
        MileageDto rtn = RedisCacheConvertUtils.getCacheWithSuffix(() ->
                RedisCacheConvertUtils.getCache(MileageDto.class), "_" + orgCode);
        if (rtn.getTotalMileage() != null && rtn.getCompLastYear() != null) {
            long totalMileage = Long.parseLong(rtn.getTotalMileage());
            rtn.setCompLastYear(totalMileage - rtn.getCompLastYear());
        }
        return rtn;
    }

    @Override
    public BridgeCache getBridgeCache(List<String> sectionCodeList) {
        BridgeCache rtn = null;
        if(CollectionUtil.isNotEmpty(sectionCodeList))
        {
            List<BridgeCache> collect = sectionCodeList.stream()
                    .map(s -> RedisCacheConvertUtils.getCacheByKey(s, BridgeCache.class))
                    // 过滤未取到的缓存
                    .filter(d -> (null != d.getTotalNums()) && (null != d.getCompLastYear()) && (null !=d.getBridgeType()))
                    .collect(Collectors.toList());
            rtn = sumBridge(collect);
        }

        return rtn;
    }

    @Override
    public TunnelInfoCache getTunnelCache(List<String> sectionCodeList) {
        TunnelInfoCache rtn = null;
        if(CollectionUtil.isNotEmpty(sectionCodeList))
        {
            List<TunnelInfoCache> collect = sectionCodeList.stream()
                    .map(s -> RedisCacheConvertUtils.getCacheByKey(s, TunnelInfoCache.class))
                    // 过滤未取到的缓存
                    .filter(d -> (null != d.getTotalNums()) && (null != d.getCompLastYear()) && (null !=d.getTunnelType()))
                    .collect(Collectors.toList());
            rtn = sumTunnelInfo(collect);
        }
        return rtn;
    }

    @Override
    public List<OrderStatisticsCache> getOrderStatistics(String orgCode, String dateType) {

        String dt = "statisticsBy" + dateType;
        List<OrderStatisticsCache> caches = RedisCacheConvertUtils.getCacheWithSuffix(() ->
                RedisCacheConvertUtils.getCacheListByKey(dt, OrderStatisticsCache.class), "_" + orgCode);

        caches.sort((t1,t2) -> {
            String format;
            if("Year".equals(dateType)){
                format = "yyyy";
            }else if("Month".equals(dateType)){
                format = "yyyy-MM";
            }else if("Week".equals(dateType)){
                format = "yyyy/MM/dd";
            }else{
                format = "MM/dd";
            }
            DateTime date1 = DateUtil.parse(t1.getDateTime(), format);
            DateTime date2 = DateUtil.parse(t2.getDateTime(), format);
            return date1.compareTo(date2);
        });

        if("Week".equals(dateType)){
            for (OrderStatisticsCache cache : caches) {
                String dateTime = cache.getDateTime();
                DateTime parse = DateUtil.parse(dateTime, "yyyy/MM/dd");
                dateTime = DateUtil.format(parse, "MM/dd");
                cache.setDateTime(dateTime);
            }
        }

        return caches;
    }

    @Override
    public MaintainConstructionCache getConstructCache(List<String> sectionCodeList) {
        MaintainConstructionCache result = new MaintainConstructionCache();

        List<MaintainConstructionCache> list = new ArrayList<>();
        Map<String, MaintainConstructionCache> cacheToMap = RedisCacheConvertUtils.getCacheToMap(MaintainConstructionCache.class);
        sectionCodeList.forEach(sectionCode -> cacheToMap.forEach((k, v) -> {
            if(k.equals(sectionCode)){
                MaintainConstructionCache dto = cacheToMap.get(k);
                list.add(dto);
            }
        }));

        if(CollectionUtil.isNotEmpty(list)){
            Integer totalNums = list.stream().map(MaintainConstructionCache::getTotalNums).reduce(0, Integer::sum);

            List<MaintenanceTypeDetail> typeList = new ArrayList<>();
            list.forEach(e -> {
                List<MaintenanceTypeDetail> maintenanceType = e.getMaintenanceType();
                typeList.addAll(maintenanceType);
            });
            Map<String, List<MaintenanceTypeDetail>> collectMap = typeList.stream().collect(Collectors.groupingBy(MaintenanceTypeDetail::getTypeName));

            List<MaintenanceTypeDetail> mtdList = new ArrayList<>();
            collectMap.forEach((k,v) -> {
                MaintenanceTypeDetail mtd = new MaintenanceTypeDetail();
                mtd.setTypeName(k);
                Integer reduce = v.stream().map(MaintenanceTypeDetail::getNums).reduce(0, Integer::sum);
                mtd.setNums(reduce);
                mtdList.add(mtd);
            });

            result.setTotalNums(totalNums);
            result.setMaintenanceType(mtdList);
        }

        return result;
    }

    @Override
    public MaintainCache getMaintainCache(String orgCode) {

        MaintainCache cache = RedisCacheConvertUtils.getCacheWithSuffix(() ->
                RedisCacheConvertUtils.getCache(MaintainCache.class), "_" + orgCode);

        if(null != cache)
        {
            List<MaintainSiteTypeDto> failureDetail = cache.getFailureDetail();

            Map<String, List<MaintainSiteTypeDto>> typeMap = failureDetail.stream().filter(e -> e.getTypeCode()!=null).collect(Collectors.groupingBy(MaintainSiteTypeDto::getTypeCode));

            List<MaintainSiteDetailDto> collect = typeMap.keySet().stream().sorted().map(m -> {
                List<MaintainSiteTypeDto> list = typeMap.get(m);
                // 用于处理相同数量排名相同
                AtomicInteger i = new AtomicInteger(1);
                AtomicInteger lastRank = new AtomicInteger(1);
                AtomicInteger lastNums = new AtomicInteger(-1);
                list = list.stream()
                        .sorted(Comparator.comparing(l -> Integer.parseInt(l.getFailures()), Comparator.reverseOrder()))
                        .peek(l -> {
                            String failures = l.getFailures();
                            int temp = 0;
                            if(StrUtil.isNotEmpty(failures))
                            {
                                temp = Integer.parseInt(failures);
                            }

                            if(lastNums.get() == -1)
                            {
                                lastNums.set(temp);
                            }
                            if(lastNums.get() == temp)
                            {
                                l.setRank(lastRank.get());
                            }
                            else
                            {
                                l.setRank(i.get());
                                lastRank.set(i.get());
                                lastNums.set(temp);
                            }
                            i.incrementAndGet();
                        })
                        .collect(Collectors.toList());
                MaintainSiteTypeDto dto = list.get(0);
                MaintainSiteDetailDto r = new MaintainSiteDetailDto();
                r.setTypeCode(m);
                r.setTypeName(dto.getTypeName());
                r.setDetailList(list);
                return r;
            }).collect(Collectors.toList());
            cache.setTypeList(collect);
            cache.setFailureDetail(null);
        }
        return cache;
    }

    /**
     * 机电养护数据获取
     *
     * @param orgCode 用户所属单位编码
     * @return 缓存实体
     */
    @Override
    public JdyhStatisDataCache getJdyhStatisDataCache(String orgCode) {
        JdyhStatisDataCache cache = RedisCacheConvertUtils.getCacheWithSuffix(() ->
                RedisCacheConvertUtils.getCache(JdyhStatisDataCache.class), "_" + orgCode);
        if (CollectionUtils.isNotEmpty(cache.getYearlyDevice())) {
            List<YearlyDeviceDto> yearlyDeviceList = cache.getYearlyDevice();
            yearlyDeviceList.forEach(yearlyDevice -> {
                String year = yearlyDevice.getYear();
                switch (year) {
                    case "0~2":
                        yearlyDevice.setYear("2年内");
                        break;
                    case "2~5":
                        yearlyDevice.setYear("2-5年");
                        break;
                    case "5~10":
                        yearlyDevice.setYear("5-10年");
                        break;
                    case "10":
                        yearlyDevice.setYear("10年以上");
                        break;
                    default:
                        yearlyDevice.setYear("");
                }
            });
            cache.setYearlyDevice(yearlyDeviceList);
        }
        return cache;
    }

    /**
     * 专项管理数据获取
     *
     * @param orgCode 用户所属单位编码
     * @return 缓存实体
     */
    @Override
    public List<SpecialProjectDto> getSpecialProjectInfoCache(String orgCode) {
        return RedisCacheConvertUtils.getCacheWithSuffix(() ->
                RedisCacheConvertUtils.getJsonByListCache(SpecialProjectDto.class), "_" + orgCode);
    }

    /**
     * 日常管理数据获取
     *
     * @param orgCode 用户所属单位编码
     * @return 缓存实体
     */
    @Override
    public MonthlyPatrolAndHitchCache getMonthlyPatrolAndHitchCache(String orgCode) {
        MonthlyPatrolAndHitchCache cache = RedisCacheConvertUtils.getCacheWithSuffix(() ->
                RedisCacheConvertUtils.getCache(MonthlyPatrolAndHitchCache.class), "_" + orgCode);
        int nowMonth = LocalDateTime.now().getMonth().getValue();
        cache.getHitch().forEach(hitchDto -> {
            if (Integer.parseInt(hitchDto.getMonth()) > nowMonth) {
                hitchDto.setComplete(null);
                hitchDto.setReport(null);
                hitchDto.setRate(null);
            }
        });
        cache.getPatrol().forEach(patrolDto -> {
            if (Integer.parseInt(patrolDto.getMonth()) > nowMonth) {
                patrolDto.setComplete(null);
                patrolDto.setTotal(null);
                patrolDto.setRate(null);
            }
        });
        return cache;
    }

    /**
     * 资金管理数据获取
     *
     * @param orgCode 用户所属单位编码
     * @return 缓存实体
     */
    @Override
    public FundInvestCache getFundInvestCache(String orgCode) {
        FundInvestCache cache = RedisCacheConvertUtils.getCacheWithSuffix(() ->
                RedisCacheConvertUtils.getCache(FundInvestCache.class), "_" + orgCode);
        int nowMonth = LocalDateTime.now().getMonth().getValue();
        cache.getDailyFund().forEach(dailyFundDto -> {
            if (dailyFundDto.getActual().compareTo(BigDecimal.ZERO) == 0) {
                dailyFundDto.setActual(null);
            }
            if (dailyFundDto.getPlan().compareTo(BigDecimal.ZERO) == 0) {
                dailyFundDto.setPlan(null);
            }
            if (Integer.parseInt(dailyFundDto.getMonth()) > nowMonth) {
                dailyFundDto.setActual(null);
                dailyFundDto.setPlan(null);
            }
        });
        cache.getSpecialFund().forEach(specialFundDto -> {
            if (specialFundDto.getActual().compareTo(BigDecimal.ZERO) == 0) {
                specialFundDto.setActual(null);
            }
            if (specialFundDto.getPlan().compareTo(BigDecimal.ZERO) == 0) {
                specialFundDto.setPlan(null);
            }
            if (Integer.parseInt(specialFundDto.getMonth()) > nowMonth) {
                specialFundDto.setPlan(null);
                specialFundDto.setActual(null);
            }
        });
        return cache;
    }

    /**
     * 能耗管理数据获取
     *
     * @param orgCode 用户所属单位编码
     * @return 缓存实体
     */
    @Override
    public List<EnergyDto> getEnergyConsumptionCache(String orgCode) {
        List<EnergyDto> cacheList = RedisCacheConvertUtils.getCacheWithSuffix(() ->
                RedisCacheConvertUtils.getJsonByListCache(EnergyDto.class), "_" + orgCode);
        int nowMonth = LocalDateTime.now().getMonth().getValue();
        cacheList.forEach(energyDto -> {
            if (energyDto.getMonth() > nowMonth) {
                energyDto.setTotal(null);
                energyDto.setGreenEnergy(null);
                energyDto.setRate(null);
            }
        });
        return cacheList;
    }

    /**
     * 智慧施工作业信息数据获取
     *
     * @param orgCode 用户所属单位编码
     * @return 缓存实体
     */
    @Override
    public List<ConsDataDto> getConstructionLocationCache(String orgCode) {
        return RedisCacheConvertUtils.getCacheWithSuffix(() ->
                RedisCacheConvertUtils.getJsonByListCache(ConsDataDto.class), "_" + orgCode);
    }

    /**
     * 故障定位及运维组分布信息数据获取
     *
     * @param orgCode 用户所属单位编码
     * @return 缓存实体
     */
    @Override
    public HitchAndGroupDetailInfoCache getHitchAndGroupDetailInfoCache(String orgCode) {
        return RedisCacheConvertUtils.getCacheWithSuffix(() ->
                RedisCacheConvertUtils.getCache(HitchAndGroupDetailInfoCache.class), "_" + orgCode);
    }

    @Override
    public List<ElectromechanicalPointDto> getFaultDto(String orgLevel, List<String> sectionCodeList) {
        Map<String, List<CacheElectromechanicalDetail>> cacheListToMap = RedisCacheConvertUtils.getCacheListToMap(CacheElectromechanicalDetail.class);
        List<ElectromechanicalPointDto> pointList = new ArrayList<>();
        for (String key : cacheListToMap.keySet()) {
            List<ElectromechanicalPointDto> list = ReflectBeanUtil.copyList(cacheListToMap.get(key), ElectromechanicalPointDto.class);
            pointList.addAll(list);
        }
        // 权限过滤
        if(ElectromechanicalConstantPC.PERMISSION_GY.equals(orgLevel) || ElectromechanicalConstantPC.PERMISSION_GLZX.equals(orgLevel)){
            pointList.removeIf(x -> {
                boolean flag = true;
                for (String s : sectionCodeList) {
                    if (s.equals(x.getSectionCodeLw())) {
                        flag = false;
                        break;
                    }
                }
                return flag;
            });
        }

        return pointList;
    }

    /**
     * 日常巡查信息数据汇总
     *
     * @param sectionCodeList 路段列表
     * @return 缓存实体
     */
    @Override
    public MaintainPatrolCache getMaintainPatrolCache(List<String> sectionCodeList) {
        MaintainPatrolCache result = new MaintainPatrolCache();

        List<MaintainPatrolCache> list = new ArrayList<>();
        Map<String, MaintainPatrolCache> cacheToMap = RedisCacheConvertUtils.getCacheToMap(MaintainPatrolCache.class);
        sectionCodeList.forEach(sectionCode -> cacheToMap.forEach((k, v) -> {
            if(k.equals(sectionCode)){
                MaintainPatrolCache dto = cacheToMap.get(k);
                list.add(dto);
            }
        }));

        if (CollectionUtil.isNotEmpty(list)){
            Integer totalNums = list.stream().map(MaintainPatrolCache::getTotalNums).reduce(0, Integer::sum);

            List<DiseaseTypeDto> typeList = new ArrayList<>();
            list.forEach(e -> {
                List<DiseaseTypeDto> diseaseType = e.getDiseaseType();
                typeList.addAll(diseaseType);
            });

            Map<String, List<DiseaseTypeDto>> collectMap = typeList.stream().collect(Collectors.groupingBy(DiseaseTypeDto::getTypeName));

            List<DiseaseTypeDto> dtdList = new ArrayList<>();
            collectMap.forEach((k,v) -> {
                DiseaseTypeDto dtd = new DiseaseTypeDto();
                dtd.setTypeName(k);
                Integer initNums = v.stream().map(DiseaseTypeDto::getInitNums).reduce(0, Integer::sum);
                Integer finishNums = v.stream().map(DiseaseTypeDto::getFinishNums).reduce(0, Integer::sum);
                dtd.setInitNums(initNums);
                dtd.setFinishNums(finishNums);
                dtdList.add(dtd);
            });

            result.setTotalNums(totalNums);
            result.setDiseaseType(dtdList);

        }

        if (CollectionUtil.isEmpty(result.getDiseaseType())) {
            result.setDiseaseType(Collections.emptyList());
        }

        return result;
    }

    /**
     * 病害数据获取
     *
     * @param sectionCodeList 路段列表
     * @return 缓存实体
     */
    @Override
    public List<DiseaseCache> getDiseaseCache(List<String> sectionCodeList) {
        Map<String, List<DiseaseCache>> cacheMap = RedisCacheConvertUtils.getCacheListToMap(DiseaseCache.class);
        List<DiseaseCache> result = new ArrayList<>();
        sectionCodeList.forEach(sectionCode -> cacheMap.forEach((k, v) -> {
            if(k.equals(sectionCode)){
                List<DiseaseCache> list = cacheMap.get(k);
                result.addAll(list);
            }
        }));
        return result;
    }

    @Override
    public List<JSONObject> getSmoJobs(String sections) {
        List<JSONObject> rtn  = new ArrayList<>();
        if(StrUtil.isNotEmpty(sections))
        {
            JSONObject json = cacheUtil.getJsonByHash(ElectromechanicalConstantPC.CACHE_SMO_JOB_INFO);
            if(null!= json && !json.isEmpty())
            {
                json.keySet().forEach(k -> {
                    JSONObject temp = json.getJSONObject(k);
                    if(sections.contains(temp.getString("sectionCode")))
                    {
                        rtn.add(temp);
                    }
                });
            }
        }
        return rtn;
    }

    @Override
    public JSONObject getSmoJobInfo(String id) {
        JSONObject rtn = new JSONObject();
        // 作业点详情
        JSONObject jobInfo = cacheUtil.getJsonByHashCache(ElectromechanicalConstantPC.CACHE_SMO_JOB_INFO, id);
        if(null == jobInfo)
        {
            rtn.put("jobInfo", new JSONObject());
            rtn.put("ruleInfo", new JSONObject());
        }else {
            rtn.put("jobInfo", jobInfo);
            String ruleId = jobInfo.getString("ruleId");
            // 规则
            JSONObject ruleInfo = cacheUtil.getJsonByHashCache(ElectromechanicalConstantPC.CACHE_SMO_JOB_RULE, ruleId);
            rtn.put("ruleInfo", ruleInfo);
            if(null == ruleInfo)
            {
                rtn.put("ruleInfo", new JSONObject());
            }
        }
        // 违规数据
        JSONArray warnInfos = cacheUtil.getJsonArrByHashCache(ElectromechanicalConstantPC.CACHE_SMO_JOB_WARN, id);
        rtn.put("warnInfos", warnInfos);
        if(null == warnInfos)
        {
            rtn.put("warnInfos", new JSONArray());
        }
        return rtn;
    }

    @Override
    public List<JSONObject> getSmoJob(String sections) {
        List<JSONObject> smoJobs = getSmoJobs(sections);
        List<JSONObject> rtn = new ArrayList<>();
        String formatStr = "{} k{}+{}~k{}+{}";
        smoJobs.forEach(j -> {
            JSONObject json = new JSONObject();
            if (null != j && !j.isEmpty())
            {
                json.put("id", j.getString("id"));
                json.put("name", j.getString("name"));
                json.put("type", j.getString("type"));
                json.put("createTime", j.getString("createTime"));

                String startPileNo = j.getString("startPileNo");
                String stK = "";
                String stM = "";
                if(StrUtil.isNotEmpty(startPileNo))
                {
                    String[] split = startPileNo.split("\\.");
                    if(split.length == 2)
                    {
                        stK = split[0];
                        stM = split[1];
                    }
                }

                String endPileNo = j.getString("endPileNo");
                String edK = "";
                String edM = "";
                if(StrUtil.isNotEmpty(endPileNo))
                {
                    String[] split = endPileNo.split("\\.");
                    if(split.length == 2)
                    {
                        edK = split[0];
                        edM = split[1];
                    }
                }
                String roadStr = StrUtil.format(formatStr, j.getString("roadName"), stK, stM, edK, edM);
                json.put("roadStr", roadStr);
            }
            rtn.add(json);
        });
        return rtn;
    }

    @Override
    public JSONObject getSmoJobMap(String sections) {
        List<JSONObject> smoJobs = getSmoJobs(sections);
        JSONObject rtn = new JSONObject();
        List<JSONObject> list = new ArrayList<>();
        int finishI = 0;
        int unStartI = 0;
        int startI = 0;
        DateTime date = DateUtil.offsetDay(DateUtil.beginOfDay(DateUtil.date()), -3);
        if (CollectionUtil.isNotEmpty(smoJobs)) {
            for (JSONObject temp : smoJobs) {
                Date startTime = temp.getDate("startTime");
                String status = temp.getString("status");
                if (date.isBefore(startTime)) {
                    JSONObject json = new JSONObject();
                    json.put("id", temp.getString("id"));
                    json.put("name", temp.getString("name"));
                    json.put("type", temp.getString("type"));
                    json.put("status", temp.getString("status"));
                    json.put("longitude", temp.getBigDecimal("jobStartLng"));
                    json.put("latitude", temp.getBigDecimal("jobStartLat"));

                    if("0".equals(status))
                    {
                        unStartI++;
                        list.add(json);
                    }
                    else if("1".equals(status))
                    {
                        startI++;
                        list.add(json);
                    }
                    else if("2".equals(status))
                    {
                        finishI++;
                        list.add(json);
                    }
                }
            }
        }
        rtn.put("finish", finishI);
        rtn.put("start", startI);
        rtn.put("unStart", unStartI);
        rtn.put("list", list);
        return rtn;
    }

    @Override
    public JSONObject getMaintains() {
        JSONObject json = cacheUtil.getJsonByHash(ElectromechanicalConstantPC.CACHE_MAINTAIN_RCYHGL);

        if(null != json && !json.isEmpty())
        {
            JSONObject jt = json.getJSONObject("JT");
            if(null != jt && !jt.isEmpty())
            {
                String diseaseFRate = "";
                JSONArray diseaseRate = jt.getJSONArray("diseaseRate");
                if(null != diseaseRate && !diseaseRate.isEmpty())
                {
                    JSONObject temp = diseaseRate.getJSONObject(0);
                    diseaseFRate = temp.getString("allRate");
                }
                jt.put("diseaseFRate", diseaseFRate);
                JSONArray patrolRate = jt.getJSONArray("patrolRate");
                if(null != patrolRate && !patrolRate.isEmpty())
                {
                    for (int i = 0; i < patrolRate.size(); i++) {
                        JSONObject temp = patrolRate.getJSONObject(i);
                        if("0".equals(temp.getString("rate")))
                        {
                            temp.put("rate", "");
                        }
                    }
                }
            }
        }

        return json;
    }

    @Override
    public JSONObject getHighwayInfos() {
        return cacheUtil.getJsonByHash(ElectromechanicalConstantPC.CACHE_MAINTAIN_GLJSZK);
    }

    @Override
    public JSONObject getPlanExecuteInfos() {
        return cacheUtil.getJsonByHash(ElectromechanicalConstantPC.CACHE_MAINTAIN_JHZXQK);
    }

    @Override
    public List<JSONObject> getXjCars() {
        JSONObject json = cacheUtil.getJsonByHash(ElectromechanicalConstantPC.CACHE_MAINTAIN_ZNXJC);
        List<JSONObject> rtn = new ArrayList<>();
        if(null != json && !json.isEmpty()) {
            json.keySet().forEach(k -> rtn.add(json.getJSONObject(k)));
        }
        return rtn;
    }

    @Override
    public JSONObject getXjCar(String id) {
        return cacheUtil.getJsonByHashCache(ElectromechanicalConstantPC.CACHE_MAINTAIN_ZNXJC, id);
    }

    @Override
    public List<JSONObject> getDisasterCensuses(PermissionDto permissionInfo) {
        List<JSONObject> rtn  = new ArrayList<>();
        JSONObject json = cacheUtil.getJsonByHash(ElectromechanicalConstantPC.CACHE_DISASTER_SURVEY_NEW);
        if(null!= json && !json.isEmpty())
        {
            String orgLevel = permissionInfo.getOrgLevel();
            String orgCode = permissionInfo.getOrgCode();
            json.keySet().forEach(k -> {
                JSONObject temp = json.getJSONObject(k);
                if (ElectromechanicalConstantPC.PERMISSION_GLZX.equals(orgLevel)) {
                    if(orgCode.equals(temp.getString("orgCode")))
                    {
                        rtn.add(temp);
                    }
                }else {
                    rtn.add(temp);
                }
            });
        }

        return rtn;
    }

    @Override
    public JSONObject getDisasterCensusesStatistics() {
        JSONObject rtn = new JSONObject();
        List<JSONObject> staList  = new ArrayList<>();
        JSONObject json = cacheUtil.getJsonByHash(ElectromechanicalConstantPC.CACHE_DISASTER_SURVEY_NEW);
        if(null!= json && !json.isEmpty())
        {
            JSONObject orgJson = cacheUtil.getJsonByHash(ElectromechanicalConstant.MANAGE_CENTER_ORG_CACHE);
            List<JSONObject> totalList = json.keySet().stream().map(json::getJSONObject).collect(Collectors.toList());
            calculateStatistics(rtn, totalList);
            Map<String, List<JSONObject>> listMap = totalList.stream().collect(Collectors.groupingBy(j -> j.getString("orgCode")));
            orgJson.keySet().forEach(k -> {
                JSONObject org = orgJson.getJSONObject(k);
                List<JSONObject> list = listMap.get(k);
                JSONObject temp = new JSONObject();
                temp.put("orgName", org.getString("orgName"));
                temp.put("orgCode", k);
                calculateStatistics(temp, list);
                staList.add(temp);
            });
            rtn.put("list", staList);
        }
        return rtn;
    }

    @Override
    public JSONObject getDisasterCensus(String id) {
        return cacheUtil.getJsonByHashCache(ElectromechanicalConstantPC.CACHE_DISASTER_SURVEY_NEW, id);
    }

    @Override
    public MaintainConstructionCache getNewMaintainPatrolCache(String sectionStr) {
        List<JSONObject> patrolDisease = getPatrolDisease(sectionStr);
        Map<String, List<JSONObject>> staticMap =
                patrolDisease.stream()
                        .filter(o -> diseaseMainTypeKey.contains(o.getString("type")))
                        .collect(Collectors.groupingBy(o -> o.getString("type")));
        MaintainConstructionCache rtn = new MaintainConstructionCache();
        List<MaintenanceTypeDetail> list = new ArrayList<>();
        int total = 0;
        if(CollectionUtil.isNotEmpty(staticMap))
        {
            for (String type : staticMap.keySet()) {
                int size = 0;
                List<JSONObject> temp = staticMap.get(type);
                if(CollectionUtil.isNotEmpty(temp))
                {
                    size = temp.size();
                }
                MaintenanceTypeDetail bo = new MaintenanceTypeDetail();
                bo.setTypeName(type);
                bo.setNums(size);
                list.add(bo);
                total += size;
            }
        }
        rtn.setTotalNums(total);
        rtn.setMaintenanceType(list);
        return rtn;
    }

    @Override
    public List<JSONObject> getPatrolDisease(String sectionStr) {
        List<JSONObject> rtn  = new ArrayList<>();
        JSONObject json = cacheUtil.getJsonByHash(ElectromechanicalConstantPC.CACHE_SJZT_PATROL_DISEASES);
        if(null!= json && !json.isEmpty())
        {
            json.keySet().forEach(k -> {
                JSONObject temp = json.getJSONObject(k);
                temp.put("id", k);
                if(sectionStr.contains(temp.getString("road_section_id")))
                {
                    String type = changeDiseaseType(temp.getString("disease_part_name"));
                    temp.put("type", type);
                    rtn.add(temp);
                }
            });
        }

        return rtn;
    }

    @Override
    public JSONObject getRoadConditions() {
        JSONObject json = cacheUtil.getJsonByHash(ElectromechanicalConstantPC.CACHE_SJZT_GLJSZK_ROAD);
        JSONObject jszkX = json.getJSONObject("JSZK_X");
        JSONObject ldnx = json.getJSONObject("LDNX");
        JSONObject jszkS = json.getJSONObject("JSZK_S");

        if(null != jszkX) {
            for (String s : jszkX.keySet()) {
                JSONArray array = changeStr(jszkX.getString(s));
                jszkX.put(s, array);
            }
        }

        if(null != ldnx) {
            for (String s : ldnx.keySet()) {
                JSONArray array = changeStr(ldnx.getString(s));
                ldnx.put(s, array);
            }
        }

        if(null != jszkS) {
            for (String s : jszkS.keySet()) {
                JSONArray array = changeStr(jszkS.getString(s));
                jszkS.put(s, array);
            }
        }

        return json;
    }

    @Override
    public JSONObject getBridgeInfos(List<String> sectionCodeList) {
        JSONObject rtn = new JSONObject();
        List<MaintainBridgeInfo> bridgeInfoList = new ArrayList<>();
        Map<String, MaintainBridgeInfo> cacheToMap = RedisCacheConvertUtils.getCacheToMap(MaintainBridgeInfo.class);
        AtomicReference<BigDecimal> totalMil = new AtomicReference<>(BigDecimal.ZERO);
        cacheToMap.forEach((k, v) -> {
            MaintainBridgeInfo cacheBridgeInfo = cacheToMap.get(k);
            cacheBridgeInfo.setKeyCode(k);
            cacheBridgeInfo.setBridgeType(v.getBridgeType());
            if (StringUtils.isNotBlank(cacheBridgeInfo.getBridgePicString())) {
                String[] split = cacheBridgeInfo.getBridgePicString().split(",");

                for(int i = 0; i < split.length; ++i) {
                    if ("null".equals(split[i].trim())) {
                        split[i] = split[i].replace("null", "").trim();
                    }
                }
                cacheBridgeInfo.setBridgePic(split);
            }

            if (sectionCodeList.contains(cacheBridgeInfo.getSectionCode())) {
                bridgeInfoList.add(cacheBridgeInfo);
                String bridgeLength = cacheBridgeInfo.getBridgeLength();
                if(StrUtil.isNotEmpty(bridgeLength))
                {
                    BigDecimal add = totalMil.get().add(new BigDecimal(bridgeLength));
                    totalMil.set(add);
                }
            }

        });
        rtn.put("list", bridgeInfoList);
        rtn.put("totalMil", totalMil.get().multiply(new BigDecimal("0.001")).setScale(3, RoundingMode.HALF_UP));
        return rtn;
    }

    @Override
    public MaintainBridgeInfo getBridgeInfo(String keyCode) {
        MaintainBridgeInfo cacheByKey = RedisCacheConvertUtils.getCacheByKey(keyCode, MaintainBridgeInfo.class);
        if(StringUtils.isNotBlank(cacheByKey.getBridgePicString())){
            String[] split = cacheByKey.getBridgePicString().split(",");
            for (int i = 0; i < split.length; i++) {
                if("null".equals(split[i].trim())){
                    split[i] = split[i].replace("null", "").trim();
                }
            }
            cacheByKey.setBridgePic(split);
        }
        return cacheByKey;
    }

    @Override
    public JSONObject getTunnels(List<String> sectionCodeList) {
        JSONObject rtn = new JSONObject();
        List<MaintainTunnel> tunnelList = new ArrayList<>();
        Map<String, MaintainTunnel> cacheToMap = RedisCacheConvertUtils.getCacheToMap(MaintainTunnel.class);
        AtomicReference<BigDecimal> totalMil = new AtomicReference<>(BigDecimal.ZERO);
        cacheToMap.forEach((k, v) -> {
            MaintainTunnel tunnel = cacheToMap.get(k);
            tunnel.setKeyCode(k);
            if (sectionCodeList.contains(tunnel.getSectionCode())) {
                tunnelList.add(tunnel);
                BigDecimal length = tunnel.getLen();
                if(null != length)
                {
                    BigDecimal add = totalMil.get().add(length);
                    totalMil.set(add);
                }
            }

        });
        rtn.put("list", tunnelList);
        rtn.put("totalMil", totalMil.get().multiply(new BigDecimal("0.001")).setScale(3, RoundingMode.HALF_UP));
        return rtn;
    }

    @Override
    public MaintainTunnel getTunnel(String keyCode) {
        return RedisCacheConvertUtils.getCacheByKey(keyCode, MaintainTunnel.class);
    }

    @Override
    public JSONArray getMilageGlzx() {
        JSONArray rtn = new JSONArray();
        JSONObject temp = cacheUtil.getJsonByHash(ElectromechanicalConstantPC.CACHE_SJZT_MAINTAIN_MILEAGE);
        if(null != temp) {
            for (String s : temp.keySet()) {
                JSONObject json = new JSONObject();
                String totalMileage = temp.getString(s);
                json.put("orgName", s);
                json.put("totalMileage", totalMileage);
                rtn.add(json);
            }
        }
        return rtn;
    }

    @Override
    public CacheSjMaintain getMaintainStatistics(String orgCode) {
        return RedisCacheConvertUtils.getCacheWithSuffix(() -> RedisCacheConvertUtils.getCache(CacheSjMaintain.class), "_" + orgCode);
    }

    @Override
    public JSONObject getPlan(String orgCode) {
        JSONObject rtn = new JSONObject();
        JSONArray list = new JSONArray();
        JSONObject json = cacheUtil.getJsonByHash("CACHE_SJZT_PROJECT_INVEST_" + orgCode);
        BigDecimal total = BigDecimal.ZERO;
        if(null != json) {
            for (String s : json.keySet()) {
                BigDecimal big = json.getBigDecimal(s).multiply(new BigDecimal("0.0001")).setScale(2, RoundingMode.HALF_UP);
                JSONObject temp = new JSONObject();
                temp.put("typeName", s);
                temp.put("amount", big);
                list.add(temp);
                total = total.add(big);
            }
        }
        rtn.put("orgType", list);
        rtn.put("total", total);
        return rtn;
    }

    @Override
    public Collection<?> getInfrastructureWarn(PermissionDto dto) {
        JSONObject jl = cacheUtil.getJsonByHash(ElectromechanicalConstantPC.CACHE_INFRASTRUCTURE_WARN_NEW);
        JSONObject monitor = cacheUtil.getJsonByHash(ElectromechanicalConstant.MONITOR_RESOURCE_CACHE);
        String orgLevel = dto.getOrgLevel();
        String orgName = dto.getOrgName();
        Collection<Object> values = jl.values();
        if(ElectromechanicalConstantPC.PERMISSION_GLZX.equals(orgLevel))
        {
            values = values.stream()
                    .map(o -> (JSONObject)o)
                    .filter(m -> orgName.equals(m.getString("situation")))
                    .collect(Collectors.toList());
        }
        if(!values.isEmpty()) {
            Map<String, String> monitorMap = new HashMap<>(monitor.size());
            for (String s : monitor.keySet()) {
                JSONObject temp = monitor.getJSONObject(s);
                String name = temp.getString("name");
                String cameraIndexCode = temp.getString("cameraIndexCode");
                monitorMap.put(name, cameraIndexCode);
            }
            values.forEach(o -> {
                JSONObject temp = (JSONObject) o;
                String localMonitor = temp.getString("localMonitor");
                if (null != localMonitor) {
                    List<String> cameraIndex = new ArrayList<>();
                    for (String s : localMonitor.split("\n")) {
                        String ci = monitorMap.get(s);
                        if (null != ci) {
                            cameraIndex.add(ci);
                        }
                    }
                    if (!cameraIndex.isEmpty()) {
                        temp.put("localMonitors", cameraIndex);
                    }
                }
            });
        }
        return values;
    }

    @Override
    public List<JSONObject> getDisasterSection(PermissionDto permissionInfo) {
        List<JSONObject> rtn  = new ArrayList<>();
        JSONObject json = cacheUtil.getJsonByHash(ElectromechanicalConstantPC.CACHE_DISASTER_SECTION);
        if(null!= json && !json.isEmpty())
        {
            String orgLevel = permissionInfo.getOrgLevel();
            String orgCode = permissionInfo.getOrgCode();
            String orgName = permissionInfo.getOrgName();
            json.keySet().forEach(k -> {
                JSONObject temp = json.getJSONObject(k);
                if (ElectromechanicalConstantPC.PERMISSION_GLZX.equals(orgLevel)) {
                    String orgCodeJ = temp.getString("org_code");
                    if(orgCode.contains(orgCodeJ))
                    {
                        rtn.add(temp);
                    }
                }else {
                    rtn.add(temp);
                }
            });
        }
        return rtn;
    }

    /**
     * 汇总路段数据
     *
     * @param caches 缓存实体集合
     * @return 缓存实体
     */
    private BridgeCache sumBridge(List<BridgeCache> caches)
    {
        BridgeCache rtn = new BridgeCache();
        long sumCompLastYear = 0L;
        long sumTotalNums = 0L;
        Map<String, String> total = new HashMap<>(10);
        Map<String, String> totalLevel = new HashMap<>(10);
        for (BridgeCache cach : caches) {
            long compLastYear = cach.getCompLastYear();
            long totalNums = Long.parseLong(cach.getTotalNums());
            List<TypeDto> bridgeType = cach.getBridgeType();
            Map<String, String> collect = bridgeType.stream().collect(Collectors.toMap(TypeDto::getTypeName, TypeDto::getNums));

            sumCompLastYear += compLastYear;
            sumTotalNums += totalNums;
            sumMap(total, collect);

            List<TypeDto> levelType = cach.getLevelType();
            if(CollectionUtils.isNotEmpty(levelType))
            {
                Map<String, String> levCollect = levelType.stream().collect(Collectors.toMap(TypeDto::getTypeName, TypeDto::getNums));
                sumMap(totalLevel, levCollect);
            }
        }
        List<TypeDto> collect = total.entrySet().stream().map(e -> {
            TypeDto typeDto = new TypeDto();
            typeDto.setTypeName(e.getKey());
            typeDto.setNums(e.getValue());
            return typeDto;
        }).collect(Collectors.toList());

        List<TypeDto> levCollect = totalLevel.entrySet().stream().map(e -> {
            TypeDto typeDto = new TypeDto();
            typeDto.setTypeName(e.getKey());
            typeDto.setNums(e.getValue());
            return typeDto;
        }).collect(Collectors.toList());

        rtn.setBridgeType(collect);
        rtn.setLevelType(levCollect);
        rtn.setCompLastYear(sumCompLastYear);
        rtn.setTotalNums(sumTotalNums + "");
        return rtn;
    }

    /**
     * 汇总路段数据
     *
     * @param caches 缓存实体集合
     * @return 缓存实体
     */
    private TunnelInfoCache sumTunnelInfo(List<TunnelInfoCache> caches)
    {
        TunnelInfoCache rtn = new TunnelInfoCache();
        long sumCompLastYear = 0L;
        long sumTotalNums = 0L;
        Map<String, String> total = new HashMap<>(10);
        Map<String, String> totalLevel = new HashMap<>(10);
        for (TunnelInfoCache cach : caches) {
            long compLastYear = cach.getCompLastYear();
            long totalNums = Long.parseLong(cach.getTotalNums());
            List<TypeDto> bridgeType = cach.getTunnelType();
            Map<String, String> collect = bridgeType.stream().collect(Collectors.toMap(TypeDto::getTypeName, TypeDto::getNums));

            sumCompLastYear += compLastYear;
            sumTotalNums += totalNums;
            sumMap(total, collect);

            List<TypeDto> levelType = cach.getLevelType();
            if(CollectionUtils.isNotEmpty(levelType))
            {
                Map<String, String> levCollect = levelType.stream().collect(Collectors.toMap(TypeDto::getTypeName, TypeDto::getNums));
                sumMap(totalLevel, levCollect);
            }
        }
        List<TypeDto> collect = total.entrySet().stream().map(e -> {
            TypeDto typeDto = new TypeDto();
            typeDto.setTypeName(e.getKey());
            typeDto.setNums(e.getValue());
            return typeDto;
        }).collect(Collectors.toList());

        List<TypeDto> levCollect = totalLevel.entrySet().stream().map(e -> {
            TypeDto typeDto = new TypeDto();
            typeDto.setTypeName(e.getKey());
            typeDto.setNums(e.getValue());
            return typeDto;
        }).collect(Collectors.toList());

        rtn.setTunnelType(collect);
        rtn.setLevelType(levCollect);
        rtn.setCompLastYear(sumCompLastYear);
        rtn.setTotalNums(sumTotalNums + "");
        return rtn;
    }

    /**
     * 计算分类汇总
     * @param totalMap 合计map
     * @param singleMap 单路段map
     */
    private void sumMap(Map<String, String> totalMap, Map<String, String> singleMap)
    {
        for (Map.Entry<String, String> entry : singleMap.entrySet()) {
            String key = entry.getKey();
            long val = Long.parseLong(entry.getValue());

            if(totalMap.containsKey(key))
            {
                long ori = Long.parseLong(totalMap.get(key));
                val += ori;
            }
            totalMap.put(key, String.valueOf(val));
        }
    }

    /**
     * 替换类型
     * @param type str
     * @return str
     */
    private String changeDiseaseType(String type) {
        String diseaseBridgeKey = "桥梁、涵洞";
        String diseaseRoadKey = "路基、路面";
        String diseaseSafeKey = "交安设施";
        if(diseaseBridgeKey.contains(type))
        {
            type = "桥涵";
        }
        else if(diseaseRoadKey.contains(type))
        {
            type = "路基路面";
        }
        else if(diseaseSafeKey.contains(type))
        {
            type = "交安";
        }
        else if(!diseaseMainTypeKey.contains(type))
        {
            type = "其他";
        }
        return type;
    }

    /**
     * 道路技术状况特殊处理
     * @param jsonStr str
     * @return array
     */
    private JSONArray changeStr(String jsonStr) {
        JSONArray array = new JSONArray();
        if(StrUtil.isNotEmpty(jsonStr)) {
            String[] list = jsonStr.split("]],\\[\\[");
            for (String s : list) {
                String[] split = s.split("],\\[");
                JSONArray arrayTemp = new JSONArray();
                for (String t : split) {
                    t = t.replaceAll("\\[", "").replaceAll("]", "");
                    String[] zb = t.split(",");
                    JSONObject temp = new JSONObject();
                    temp.put("longitude", zb[0]);
                    temp.put("latitude", zb[1]);
                    arrayTemp.add(temp);
                }
                array.add(arrayTemp);
            }
        }
        return array;
    }

    /**
     * 安全隐患统计计算
     * @param rtn json
     * @param list list
     */
    private void calculateStatistics(JSONObject rtn, List<JSONObject> list)
    {
        long hasDealCount = 0;
        long total = 0;
        BigDecimal percentage = BigDecimal.ZERO;
        if(CollectionUtil.isNotEmpty(list))
        {
            total = list.size();
            hasDealCount = list.stream().filter(j -> "1".equals(j.getString("hasDeal"))).count();
            percentage = new BigDecimal(hasDealCount).multiply(new BigDecimal(100)).divide(new BigDecimal(total), 2, RoundingMode.HALF_UP);
        }
        rtn.put("hasDealCount", hasDealCount);
        rtn.put("total", total);
        rtn.put("percentage", percentage);
    }
}
