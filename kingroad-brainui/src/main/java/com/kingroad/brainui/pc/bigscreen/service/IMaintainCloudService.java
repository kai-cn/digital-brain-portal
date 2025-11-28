package com.kingroad.brainui.pc.bigscreen.service;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.pc.bigscreen.dto.CacheSjMaintain;
import com.kingroad.brainui.pc.bigscreen.dto.MaintainBridgeInfo;
import com.kingroad.brainui.pc.bigscreen.dto.MaintainTunnel;
import com.kingroad.brainui.pc.cacheentity.basics.*;
import com.kingroad.brainui.pc.cacheentity.basics.inside.ConsDataDto;
import com.kingroad.brainui.pc.cacheentity.basics.inside.EnergyDto;
import com.kingroad.brainui.pc.cacheentity.basics.inside.SpecialProjectDto;
import com.kingroad.brainui.pc.electromechanical.dto.ElectromechanicalPointDto;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;

import java.util.Collection;
import java.util.List;

/**
 * IMaintainService
 * 养护云Service
 *
 * @author lew
 * @date 2022-06-27 9:58
 */
public interface IMaintainCloudService {

    /**
     * 获取管辖里程缓存
     *
     * @param orgCode 管理中心编码
     * @return 管辖里程实体
     */
    MileageDto getMileageCache(String orgCode);

    /**
     * 根据路段权限查询桥梁缓存
     *
     * @param sectionCodeList 路段列表
     * @return 桥梁汇总信息
     */
    BridgeCache getBridgeCache(List<String> sectionCodeList);

    /**
     * 根据路段权限查询隧道缓存
     *
     * @param sectionCodeList 路段列表
     * @return 桥梁汇总信息
     */
    TunnelInfoCache getTunnelCache(List<String> sectionCodeList);

    /**
     * 查询工单统计
     *
     * @param orgCode 管理中心编码
     * @param dateType 日期类型 年、月、日
     * @return 工单统计缓存集合
     */
    List<OrderStatisticsCache> getOrderStatistics(String orgCode, String dateType);

    /**
     * 根据路段权限查询养护施工缓存
     *
     * @param sectionCodeList 路段列表
     * @return 施工汇总信息
     */
    MaintainConstructionCache getConstructCache(List<String> sectionCodeList);

    /**
     * 根据管理中心权限获取对应维修统计缓存
     *
     * @param orgCode 管理中心
     * @return 实体
     */
    MaintainCache getMaintainCache(String orgCode);

    /**
     * 查询机电养护缓存
     *
     * @param orgCode 用户所属单位编码
     * @return 机电养护信息
     */
    JdyhStatisDataCache getJdyhStatisDataCache(String orgCode);

    /**
     * 查询专项管理缓存
     *
     * @param orgCode 用户所属单位编码
     * @return 专项管理信息
     */
    List<SpecialProjectDto> getSpecialProjectInfoCache(String orgCode);

    /**
     * 查询日常管理缓存
     *
     * @param orgCode 用户所属单位编码
     * @return 日常管理信息
     */
    MonthlyPatrolAndHitchCache getMonthlyPatrolAndHitchCache(String orgCode);

    /**
     * 查询资金管理缓存
     *
     * @param orgCode 用户所属单位编码
     * @return 资金管理信息
     */
    FundInvestCache getFundInvestCache(String orgCode);

    /**
     * 查询能耗管理缓存
     *
     * @param orgCode 用户所属单位编码
     * @return 能耗管理信息
     */
    List<EnergyDto> getEnergyConsumptionCache(String orgCode);

    /**
     * 查询智慧施工作业信息缓存
     *
     * @param orgCode 用户所属单位编码
     * @return 智慧施工作业信息
     */
    List<ConsDataDto> getConstructionLocationCache(String orgCode);

    /**
     * 查询故障定位及运维组分布信息缓存
     *
     * @param orgCode 用户所属单位编码
     * @return 故障定位及运维组分布信息
     */
    HitchAndGroupDetailInfoCache getHitchAndGroupDetailInfoCache(String orgCode);

    /**
     * 机电故障点缓存查询
     * @param orgLevel orgLevel
     * @param sectionCodeList 路段
     * @return list
     */
    List<ElectromechanicalPointDto> getFaultDto(String orgLevel, List<String> sectionCodeList);

    /**
     * 日常巡查信息缓存汇总
     *
     * @param sectionCodeList 路段列表
     * @return 日常巡查信息
     */
    MaintainPatrolCache getMaintainPatrolCache(List<String> sectionCodeList);

    /**
     * 病害信息缓存
     *
     * @param sectionCodeList 路段列表
     * @return 病害信息数据
     */
    List<DiseaseCache> getDiseaseCache(List<String> sectionCodeList);

    /**
     * 根据权限获取作业点
     * @param sections 路段权限字符串
     * @return list
     */
    List<JSONObject> getSmoJobs(String sections);

    /**
     * 作业点详情
     * @param id id
     * @return json
     */
    JSONObject getSmoJobInfo(String id);

    /**
     * 作业安全管理
     * @param sections 路段权限字符串
     * @return json
     */
    List<JSONObject> getSmoJob(String sections);

    /**
     * pc养护作业点地图
     * @param sections
     * @return
     */
    JSONObject getSmoJobMap(String sections);

    /**
     * 日常养护管理——集团、管理中心（巡查覆盖率、病害维修率）
     * @return json
     */
    JSONObject getMaintains();

    /**
     * 公路技术状况
     * @return json
     */
    JSONObject getHighwayInfos();

    /**
     * 计划执行情况
     * @return json
     */
    JSONObject getPlanExecuteInfos();

    /**
     * 获取巡检车辆
     * @return list
     */
    List<JSONObject> getXjCars();

    /**
     * 获取巡检车辆详情
     * @param id id
     * @return json
     */
    JSONObject getXjCar(String id);

    /**
     * 安全普查地图
     * @param param 管理中心名称
     * @return list
     */
    List<JSONObject> getDisasterCensuses(PermissionDto permissionInfo);

    /**
     * 安全普查统计
     * @return json
     */
    JSONObject getDisasterCensusesStatistics();

    /**
     * 安全普查详情
     * @param id id
     * @return json
     */
    JSONObject getDisasterCensus(String id);

    /**
     * 日常巡查病害
     * @param sectionStr 路段
     * @return 统计数据
     */
    MaintainConstructionCache getNewMaintainPatrolCache(String sectionStr);

    /**
     * 病害地图
     * @param sectionStr 路段
     * @return list
     */
    List<JSONObject> getPatrolDisease(String sectionStr);

    /**
     * 获取道路技术状况
     * @return json
     */
    JSONObject getRoadConditions();

    JSONObject getBridgeInfos(List<String> sectionCodeList);

    MaintainBridgeInfo getBridgeInfo(String keyCode);

    JSONObject getTunnels(List<String> sectionCodeList);

    MaintainTunnel getTunnel(String keyCode);

    /**
     * 管辖里程
     * @return json
     */
    JSONArray getMilageGlzx();

    CacheSjMaintain getMaintainStatistics(String orgCode);

    JSONObject getPlan(String orgCode);

    /**
     * 监测预警
     * @return json
     */
    Collection<?> getInfrastructureWarn(PermissionDto dto);

    /**
     * 灾害路段及山洪淹没区风险路段地图
     * @param permissionInfo 管理中心名称
     * @return list
     */
    List<JSONObject> getDisasterSection(PermissionDto permissionInfo);
}
