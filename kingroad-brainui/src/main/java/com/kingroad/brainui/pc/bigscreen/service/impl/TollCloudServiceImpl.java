package com.kingroad.brainui.pc.bigscreen.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.constant.LaneTypeConstant;
import com.kingroad.brainui.pc.bigscreen.dto.ChargeRankingDto;
import com.kingroad.brainui.pc.bigscreen.dto.FeeProfileDto;
import com.kingroad.brainui.pc.bigscreen.dto.FlowAndFeeDto;
import com.kingroad.brainui.pc.bigscreen.dto.LaneFlowRankDto;
import com.kingroad.brainui.pc.bigscreen.service.TollCloudService;
import com.kingroad.brainui.pc.cacheentity.basics.TollStateCache;
import com.kingroad.brainui.pc.cacheentity.toll.CacheCurrentMonthActualCharge;
import com.kingroad.brainui.pc.cacheentity.toll.CacheCurrentYearActualCharge;
import com.kingroad.brainui.pc.cacheentity.toll.CacheManageYesterdayObtainFee;
import com.kingroad.brainui.pc.cacheentity.toll.CacheSectionYesterdayObtainFee;
import com.kingroad.brainui.pc.cacheentity.toll.gy.GYCacheTollFee;
import com.kingroad.brainui.pc.constant.ServiceAreaConstant;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.pc.tollage.dto.CurrentMonthChargeDto;
import com.kingroad.brainui.pc.tollage.dto.TollLaneDto;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author xlb
 */
@Slf4j
@Service
public class TollCloudServiceImpl implements TollCloudService {

    @Resource
    private PermissionService permissionService;
    @Resource
    private CacheUtil cacheUtil;

    @Override
    public FeeProfileDto getFeeProfile() {
        FeeProfileDto result = new FeeProfileDto();
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();

        //收费统计
        GYCacheTollFee cacheTollFee = RedisCacheConvertUtils.getCacheWithSuffix(() -> RedisCacheConvertUtils.getCache(GYCacheTollFee.class), "_" + orgCode);
        //本月/本年
        CacheCurrentMonthActualCharge cacheCurrentMonthActualCharge = RedisCacheConvertUtils.getCacheWithSuffix(() -> RedisCacheConvertUtils.getCache(CacheCurrentMonthActualCharge.class), "_" + permissionInfo.getOrgCode());
        CacheCurrentYearActualCharge cacheCurrentYearActualCharge = RedisCacheConvertUtils.getCacheWithSuffix(() -> RedisCacheConvertUtils.getCache(CacheCurrentYearActualCharge.class), "_" + permissionInfo.getOrgCode());

        List<CurrentMonthChargeDto> currentMonthChargeList = cacheCurrentMonthActualCharge.getCurrentMonthCharge();
        //每日单位为万元
        BigDecimal currentMonthCharge = currentMonthChargeList.stream().map(e -> new BigDecimal(e.getMoney())).reduce(BigDecimal.ZERO, BigDecimal::add);
        currentMonthCharge = currentMonthCharge.divide(new BigDecimal("10000"),2, RoundingMode.HALF_UP);
        //单位亿元
        BigDecimal currentYearCharge = new BigDecimal(cacheCurrentYearActualCharge.getCurrentYearCharge());
        //当月占比
        BigDecimal ratio = currentMonthCharge.multiply(new BigDecimal("100")).divide(currentYearCharge, 2, RoundingMode.HALF_UP);

        result.setCurMonthIncome(String.valueOf(currentMonthCharge));
        result.setCurMonthRatio(String.valueOf(ratio));
        result.setCurYearIncome(String.valueOf(currentYearCharge));
        result.setCompletionTaskRate(cacheTollFee.getCompletionTaskRate());
        result.setAsYesterdayObtain(cacheTollFee.getAsYesterdayObtain());
        return result;
    }

    @Override
    public ChargeRankingDto getChargeRanking() {
        ChargeRankingDto result = new ChargeRankingDto();
        //路段
        Map<String, CacheSectionYesterdayObtainFee> sectionCacheMap = RedisCacheConvertUtils.getCacheToMap(CacheSectionYesterdayObtainFee.class);
        Collection<CacheSectionYesterdayObtainFee> sectionValues = sectionCacheMap.values();
        List<CacheSectionYesterdayObtainFee> sectionFeeList = sectionValues.stream().sorted((e1, e2) -> {
            Integer rank1 = Integer.parseInt(e1.getRank());
            Integer rank2 = Integer.parseInt(e2.getRank());
            return rank1 - rank2;
        }).limit(5).collect(Collectors.toList());
        //管理中心
        Map<String, CacheManageYesterdayObtainFee> orgCacheMap = RedisCacheConvertUtils.getCacheToMap(CacheManageYesterdayObtainFee.class);
        Collection<CacheManageYesterdayObtainFee> orgValues = orgCacheMap.values();
        List<CacheManageYesterdayObtainFee> orgFeeList = orgValues.stream().sorted((e1, e2) -> {
            Integer rank1 = Integer.parseInt(e1.getRank());
            Integer rank2 = Integer.parseInt(e2.getRank());
            return rank1 - rank2;
        }).limit(5).collect(Collectors.toList());

        result.setSectionFeeList(sectionFeeList);
        result.setOrgFeeList(orgFeeList);
        return result;
    }

    @Override
    public List<LaneFlowRankDto> getLaneFlowRanking() {
        List<LaneFlowRankDto> rtnList = new ArrayList<>();
        //获取用户权限
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        List<String> sectionCodeList = Arrays.asList(permissionInfo.getSectionCode().split(","));

        //收费站基础信息
        Map<String, TollStateCache> cacheToMap = RedisCacheConvertUtils.getCacheToMap(TollStateCache.class);
        //按路段过滤收费站
        List<TollStateCache> collect = cacheToMap.values().stream().filter(e -> sectionCodeList.contains(e.getSectionCode())).collect(Collectors.toList());

        for (TollStateCache cache : collect) {
            String tollCode = cache.getTollCode();
            //车道信息
            List<TollLaneDto> laneInfoList = RedisCacheConvertUtils.getCacheListByKey(tollCode, TollLaneDto.class);
            //车道车流
            JSONObject flowCache = cacheUtil.getJsonByHash("CACHE_TOLL_LANE_FLOW" + new SimpleDateFormat("yyyyMMdd").format(new Date()) + ":CACHE_TOLL_LANE_FLOW_" + tollCode);
            for (TollLaneDto tollLaneDto : laneInfoList) {
                String showLaneCode = tollLaneDto.getShowLaneCode();
                String laneFlow = flowCache.getString(showLaneCode);
                laneFlow = StrUtil.isEmpty(laneFlow) ? "0" : laneFlow;
                tollLaneDto.setLaneFlow(laneFlow);
                //出入口
                String inoutType = showLaneCode.startsWith("1") ? "出口" : "入口";
                //设置车道类型
                String laneTypeStr;
                switch (tollLaneDto.getLaneType()){
                    case LaneTypeConstant.ETC_LANE:
                        tollLaneDto.setType("1");
                        laneTypeStr = "ETC";
                        break;
                    case LaneTypeConstant.FIX_LANE:
                        tollLaneDto.setType("2");
                        laneTypeStr = "混合";
                        break;
                    case LaneTypeConstant.MTC_LANE:
                        tollLaneDto.setType("3");
                        laneTypeStr = "MTC";
                        break;
                    default:
                        tollLaneDto.setType("");
                        laneTypeStr = "";
                }
                String tollName = cache.getTollName();
                LaneFlowRankDto dto = new LaneFlowRankDto();
                dto.setTollCode(tollCode);
                dto.setTollName(tollName);
                dto.setLaneFlow(laneFlow);
                //收费站(出入口-车道类型车道编码)
                dto.setLaneInfo(tollName + "(" + inoutType + "-" + laneTypeStr + showLaneCode + ")");
                rtnList.add(dto);
            }
        }

        return rtnList.stream().sorted((e1, e2) -> {
            int i1 = Integer.parseInt(e1.getLaneFlow());
            int i2 = Integer.parseInt(e2.getLaneFlow());
            return i2 - i1;
        }).limit(5).collect(Collectors.toList());
    }

    @Override
    public FlowAndFeeDto getFlowAndFee() {
        FlowAndFeeDto result = new FlowAndFeeDto();
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();
        String[] split = permissionInfo.getSectionCode().split(",");
        BigDecimal inCarFlow = BigDecimal.ZERO;
        BigDecimal outCarFlow = BigDecimal.ZERO;
        String yearMonthDay = DateUtil.format(new Date(), ServiceAreaConstant.YYYY_MM_DD);

        for (String code : split) {
            JSONObject flowJson = cacheUtil.getJsonByHash(ElectromechanicalConstant.CACHE_CAR_FLOW + yearMonthDay + ":" + ElectromechanicalConstant.CACHE_CAR_FLOW + "_" + code + "_" + yearMonthDay);
            if(null != flowJson && !flowJson.isEmpty()){
                inCarFlow = inCarFlow.add(Optional.ofNullable(flowJson.getBigDecimal("in_car_flow")).orElse(BigDecimal.ZERO));
                outCarFlow = outCarFlow.add(Optional.ofNullable(flowJson.getBigDecimal("out_car_flow")).orElse(BigDecimal.ZERO));
            }
        }
        //今日车流(万辆)
        BigDecimal todayFlow = inCarFlow.add(outCarFlow).divide(new BigDecimal("10000"), 1, RoundingMode.HALF_UP);

        GYCacheTollFee cacheTollFee = RedisCacheConvertUtils.getCacheWithSuffix(() -> RedisCacheConvertUtils.getCache(GYCacheTollFee.class), "_" + orgCode);
        //昨日收费
        String yesterdayObtainFee = cacheTollFee.getYesterdayObtainFee();
        //去年同期收费
        String lastYearPeriodFee = cacheTollFee.getLastYearPeriodFee();

        result.setTodayFlow(todayFlow.toPlainString());
        result.setYesterdayCharge(yesterdayObtainFee);
        result.setLastYearConcurrentCharge(lastYearPeriodFee);
        return result;
    }


}
