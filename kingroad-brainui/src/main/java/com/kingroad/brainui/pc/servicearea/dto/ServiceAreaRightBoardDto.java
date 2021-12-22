package com.kingroad.brainui.pc.servicearea.dto;

import io.swagger.annotations.ApiModel;
import lombok.Data;

/**
 * 服务区右侧显示板数据
 * @author yf
 * @date 2021/12/15
 */
@Data
@ApiModel(description = "右侧显示板数据汇总")
public class ServiceAreaRightBoardDto {

    /**
     * 收银
     */
    private ServiceAreaTotalRevenueDto serviceAreaTotalRevenue;

    /**
     * 满意度及投诉
     */
    private ServiceAreaTotalEvaluateDto serviceAreaTotalEvaluate;

    /**
     * 能源
     */
    private ServiceAreaTotalEnergyDto serviceAreaTotalEnergy;
}
