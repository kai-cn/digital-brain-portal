package com.kingroad.brainui.pc.bigscreen.service;

import com.kingroad.brainui.pc.bigscreen.dto.ChargeRankingDto;
import com.kingroad.brainui.pc.bigscreen.dto.FeeProfileDto;
import com.kingroad.brainui.pc.bigscreen.dto.FlowAndFeeDto;
import com.kingroad.brainui.pc.bigscreen.dto.LaneFlowRankDto;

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
