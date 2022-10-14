package com.kingroad.brainui.pc.bigScreen.service;

import com.kingroad.brainui.pc.cacheEntity.basics.*;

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
}
