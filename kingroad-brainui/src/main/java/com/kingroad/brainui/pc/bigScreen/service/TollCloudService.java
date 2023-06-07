package com.kingroad.brainui.pc.bigScreen.service;

import com.kingroad.brainui.pc.bigScreen.dto.ChargeRankingDto;
import com.kingroad.brainui.pc.bigScreen.dto.FeeProfileDto;
import com.kingroad.brainui.pc.bigScreen.dto.FlowAndFeeDto;
import com.kingroad.brainui.pc.bigScreen.dto.LaneFlowRankDto;

import java.util.List;

public interface TollCloudService {

    /**
     * 收费概况
     * @return
     */
    FeeProfileDto getFeeProfile();

    /**
     * 收费排名
     * @return
     */
    ChargeRankingDto getChargeRanking();

    /**
     * 单车道流量排名
     * @return
     */
    List<LaneFlowRankDto> getLaneFlowRanking();

    /**
     * 地图左上车流量、收费
     * @return
     */
    FlowAndFeeDto getFlowAndFee();
}
