package com.kingroad.brainui.pc.bigScreen.service;

import com.kingroad.brainui.pc.cacheEntity.basics.*;
import com.kingroad.brainui.pc.cacheEntity.basics.inside.ConsDataDto;
import com.kingroad.brainui.pc.cacheEntity.basics.inside.EnergyDto;
import com.kingroad.brainui.pc.cacheEntity.basics.inside.SpecialProjectDto;
import com.kingroad.brainui.pc.electromechanical.dto.ElectromechanicalPointDto;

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

}
