package com.kingroad.brainui.pc.servicearea.service;

import com.kingroad.brainui.pc.cacheEntity.servicearea.ServiceAreaFlowRankDetail;
import com.kingroad.brainui.pc.servicearea.dto.*;
import com.kingroad.brainui.web.brief.dto.FlowListService;

import java.util.List;

/**
 * @author yf
 * @date 2021/12/15
 */
public interface ServiceAreaService {

    /**
     * 获取服务区预警列表
     * @return 服务区预警集合
     */
    ServiceAreaTotalWarnDto getServiceAreaWarnList();

    /**
     * 获取服务区营收列表
     * @return 服务区营收列表
     */
    List<ServiceAreaRevenueDto> getServiceAreaRevenueList();

    /**
     * 获取服务区满意度及投诉
     * @return 服务务区满意度及投诉
     */
    List<ServiceAreaEvaluateDto> getServiceAreaEvaluateList();

    /**
     * 获取两客一危
     * @return 两客一危列表
     */
    ServiceAreaTotalVehicleDto getServiceAreaVehicleList();

    /**
     * 获取服务区昨日总营收
     * @return 昨日总营收
     */
    ServiceAreaTotalRevenueDto getServiceAreaTotalRevenue();

    /**
     * 获取服务区满意度及投诉
     * @return 满意度及投诉
     */
    ServiceAreaTotalEvaluateDto getServiceAreaTotalEvaluate();

    /**
     * 获取服务区能源
     * @return 服务区能源
     */
    ServiceAreaTotalEnergyDto getServiceAreaTotalEnergy();

    /**
     * 主页显示 服务区能源列表 满意度及投诉列表 昨日营收列表 预警列表
     * @return 服务区
     */
    ServiceAreaMainBoardVo mainBoard();

    /**
     * 右侧信息板数据
     * @return 信息板数据
     */
    ServiceAreaRightBoardDto rightBoard();

    /**
     * 左侧下拉服务区
     * @return 预警以及两客一危的数量
     */
    ServiceAreaStatisticsDto getServiceAreaStatistics();

    /**
     * 服务区排行
     * @return 服务区排行
     */
    List<ServiceAreaRandDto> getServiceAreaRandList(String type);
}
