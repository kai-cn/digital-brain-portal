package com.kingroad.brainui.pc.newEnergy.service;

import com.kingroad.brainui.pc.newEnergy.dto.*;

import java.util.List;

/**
 * INewEnergyService Description
 *
 * @author xlb
 * @date 2023-03-06 09:10
 */
public interface INewEnergyService {

    /**
     * 获取新能源车流量及占比
     * @param queryDto
     * @return
     */
    FlowTrendDto getFlowTrend(QueryEnergyFlowDto queryDto);

    /**
     * 获取新能源车流年度对比
     * @return
     */
    AnnualComparisonDto getAnnualComparison();

    /**
     * 获取新能源车区域排名
     * @param queryDto
     * @return
     */
    List<RegionalRankingDto> getRegionalRanking(QueryEnergyRankDto queryDto);
}
