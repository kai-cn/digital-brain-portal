package com.kingroad.brainui.pc.bigscreen.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.pc.bigscreen.service.IMaintainCloudService;
import com.kingroad.brainui.pc.cacheentity.basics.*;
import com.kingroad.brainui.pc.cacheentity.basics.inside.*;
import com.kingroad.brainui.pc.cacheentity.business.CacheElectromechanicalDetail;
import com.kingroad.brainui.pc.electromechanical.dto.ElectromechanicalPointDto;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import com.kingroad.brainui.utils.ReflectBeanUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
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
            yearlyDeviceList.stream().forEach(yearlyDevice -> {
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
        List<SpecialProjectDto> cacheList = RedisCacheConvertUtils.getCacheWithSuffix(() ->
                RedisCacheConvertUtils.getJsonByListCache(SpecialProjectDto.class), "_" + orgCode);
        return cacheList;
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
        cache.getHitch().stream().forEach(hitchDto -> {
            if (Integer.parseInt(hitchDto.getMonth()) > nowMonth) {
                hitchDto.setComplete(null);
                hitchDto.setReport(null);
                hitchDto.setRate(null);
            }
        });
        cache.getPatrol().stream().forEach(patrolDto -> {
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
        cache.getDailyFund().stream().forEach(dailyFundDto -> {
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
        cache.getSpecialFund().stream().forEach(specialFundDto -> {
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
        cacheList.stream().forEach(energyDto -> {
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
        List<ConsDataDto> cacheList = RedisCacheConvertUtils.getCacheWithSuffix(() ->
                RedisCacheConvertUtils.getJsonByListCache(ConsDataDto.class), "_" + orgCode);
        return cacheList;
    }

    /**
     * 故障定位及运维组分布信息数据获取
     *
     * @param orgCode 用户所属单位编码
     * @return 缓存实体
     */
    @Override
    public HitchAndGroupDetailInfoCache getHitchAndGroupDetailInfoCache(String orgCode) {
        HitchAndGroupDetailInfoCache cache = RedisCacheConvertUtils.getCacheWithSuffix(() ->
                RedisCacheConvertUtils.getCache(HitchAndGroupDetailInfoCache.class), "_" + orgCode);
        return cache;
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
        sectionCodeList.forEach(sectionCode -> {
            cacheToMap.forEach((k,v) -> {
                if(k.equals(sectionCode)){
                    MaintainPatrolCache dto = cacheToMap.get(k);
                    list.add(dto);
                }
            });
        });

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
        sectionCodeList.forEach(sectionCode -> {
            cacheMap.forEach((k,v) -> {
                if(k.equals(sectionCode)){
                    List<DiseaseCache> list = cacheMap.get(k);
                    result.addAll(list);
                }
            });
        });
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
    public JSONObject getMaintains() {
        JSONObject json = cacheUtil.getJsonByHash(ElectromechanicalConstantPC.CACHE_MAINTAIN_RCYHGL);
//        if(null == json || json.isEmpty())
//        {
//            /*
//             * 创建虚拟数据
//             */
//            json = new JSONObject();
//            JSONObject jt = new JSONObject();
//
//            JSONArray jtDis = new JSONArray();
//            JSONObject jtDis1 = new JSONObject();
//            jtDis1.put("month", "1");
//            jtDis1.put("finNum", "12");
//            jtDis1.put("num", "22");
//            jtDis1.put("rate", "54.55");
//            jtDis.add(jtDis1);
//
//            JSONObject jtDis2 = new JSONObject();
//            jtDis2.put("month", "2");
//            jtDis2.put("finNum", "15");
//            jtDis2.put("num", "18");
//            jtDis2.put("rate", "83.33");
//            jtDis.add(jtDis2);
//
//            jt.put("diseaseRate", jtDis);
//            jt.put("diseaseFRate", "67.5");
//
//            JSONArray patDis = new JSONArray();
//            JSONObject patDis1 = new JSONObject();
//            patDis1.put("month", "1");
//            patDis1.put("rate", "78.51");
//            patDis.add(patDis1);
//
//            JSONObject patDis2 = new JSONObject();
//            patDis2.put("month", "2");
//            patDis2.put("rate", "83.67");
//            patDis.add(patDis2);
//
//            jt.put("patrolRate", patDis);
//
//            json.put("JT", jt);
//
//            JSONObject glzx = new JSONObject();
//
//            JSONArray glDis = new JSONArray();
//            JSONObject glDis1 = new JSONObject();
//            glDis1.put("month", "南昌南管理中心");
//            glDis1.put("finNum", "12");
//            glDis1.put("num", "22");
//            glDis1.put("rate", "54.55");
//            glDis.add(glDis1);
//
//            JSONObject glDis2 = new JSONObject();
//            glDis2.put("month", "赣州管理中心");
//            glDis2.put("finNum", "15");
//            glDis2.put("num", "18");
//            glDis2.put("rate", "83.33");
//            glDis.add(glDis2);
//
//            glzx.put("diseaseRate", glDis);
//
//            JSONArray glPat = new JSONArray();
//            JSONObject glPat1 = new JSONObject();
//            glPat1.put("month", "赣州管理中心");
//            glPat1.put("rate", "78.51");
//            glPat.add(glPat1);
//
//            JSONObject glPat2 = new JSONObject();
//            glPat2.put("month", "南昌南管理中心");
//            glPat2.put("rate", "83.67");
//            glPat.add(glPat2);
//
//            glzx.put("patrolRate", glPat);
//
//            json.put("GLZX", glzx);
//
//        }
//        else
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
            }
        }

        return json;
    }

    @Override
    public JSONObject getHighwayInfos() {
        JSONObject json = cacheUtil.getJsonByHash(ElectromechanicalConstantPC.CACHE_MAINTAIN_GLJSZK);
//        if(null == json || json.isEmpty())
//        {
//            /*
//             * 创建虚拟数据
//             */
//            json = new JSONObject();
//            JSONArray glzx = new JSONArray();
//            JSONObject glzx1 = new JSONObject();
//            glzx1.put("orgName", "集团");
//            glzx1.put("rate", "85.32");
//            glzx.add(glzx1);
//
//            JSONObject glzx2 = new JSONObject();
//            glzx2.put("orgName", "赣州管理中心");
//            glzx2.put("rate", "95.12");
//            glzx.add(glzx2);
//
//            JSONObject glzx3 = new JSONObject();
//            glzx3.put("orgName", "南昌南管理中心");
//            glzx3.put("rate", "81.32");
//            glzx.add(glzx3);
//
//            json.put("GLZX", glzx);
//        }
        return json;
    }

    @Override
    public JSONObject getPlanExecuteInfos() {
        JSONObject json = cacheUtil.getJsonByHash(ElectromechanicalConstantPC.CACHE_MAINTAIN_JHZXQK);
        if(null == json || json.isEmpty())
        {
            /*
             * 创建虚拟数据
             */
            json = new JSONObject();
            JSONObject jt = new JSONObject();
            JSONObject road = new JSONObject();
            road.put("rcyh", "112");
            road.put("yhjc", "213");
            road.put("yhgc", "321");
            road.put("all", "646");
            jt.put("road", road);

            JSONObject house = new JSONObject();
            house.put("rcyh", "223");
            house.put("yhjc", "189");
            house.put("yhgc", "456");
            house.put("all", "868");
            jt.put("house", house);

            json.put("JT", jt);

            JSONArray glzx = new JSONArray();
            JSONObject jt1 = new JSONObject();
            jt1.put("orgName", "集团");
            jt1.put("num", "833");
            jt1.put("finNum", "687");
            jt1.put("rate", "82.47");
            glzx.add(jt1);
            JSONObject jt2 = new JSONObject();
            jt2.put("orgName", "赣州管理中心");
            jt2.put("num", "315");
            jt2.put("finNum", "252");
            jt2.put("rate", "80");
            glzx.add(jt2);
            JSONObject jt3 = new JSONObject();
            jt3.put("orgName", "南昌南管理中心");
            jt3.put("num", "518");
            jt3.put("finNum", "435");
            jt3.put("rate", "83.98");
            glzx.add(jt3);

            json.put("GLZX", glzx);
        }
        return json;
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
        JSONObject json = cacheUtil.getJsonByHashCache(ElectromechanicalConstantPC.CACHE_MAINTAIN_ZNXJC, id);
        return json;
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
        for (BridgeCache cach : caches) {
            long compLastYear = cach.getCompLastYear();
            long totalNums = Long.parseLong(cach.getTotalNums());
            List<TypeDto> bridgeType = cach.getBridgeType();
            Map<String, String> collect = bridgeType.stream().collect(Collectors.toMap(TypeDto::getTypeName, TypeDto::getNums));

            sumCompLastYear += compLastYear;
            sumTotalNums += totalNums;
            sumMap(total, collect);
        }
        List<TypeDto> collect = total.entrySet().stream().map(e -> {
            TypeDto typeDto = new TypeDto();
            typeDto.setTypeName(e.getKey());
            typeDto.setNums(e.getValue());
            return typeDto;
        }).collect(Collectors.toList());
        rtn.setBridgeType(collect);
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
        for (TunnelInfoCache cach : caches) {
            long compLastYear = cach.getCompLastYear();
            long totalNums = Long.parseLong(cach.getTotalNums());
            List<TypeDto> bridgeType = cach.getTunnelType();
            Map<String, String> collect = bridgeType.stream().collect(Collectors.toMap(TypeDto::getTypeName, TypeDto::getNums));

            sumCompLastYear += compLastYear;
            sumTotalNums += totalNums;
            sumMap(total, collect);
        }
        List<TypeDto> collect = total.entrySet().stream().map(e -> {
            TypeDto typeDto = new TypeDto();
            typeDto.setTypeName(e.getKey());
            typeDto.setNums(e.getValue());
            return typeDto;
        }).collect(Collectors.toList());
        rtn.setTunnelType(collect);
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
}
