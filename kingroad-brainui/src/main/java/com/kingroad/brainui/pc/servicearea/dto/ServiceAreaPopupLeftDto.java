package com.kingroad.brainui.pc.servicearea.dto;

import com.kingroad.brainui.pc.cacheentity.servicearea.ServiceAreaFlowInfo;
import com.kingroad.brainui.pc.cacheentity.servicearea.ServiceAreaFlowRankDetail;
import com.kingroad.brainui.pc.cacheentity.servicearea.ServiceAreaRevenue;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author yf
 * @date 2021/12/16
 */
@Data
@ApiModel(description = "弹窗左侧面板")
public class ServiceAreaPopupLeftDto {

    @ApiModelProperty("车流量及排名")
    private ServiceAreaPopupTrafficFlowDto serviceAreaPopupTrafficFlowDto;

    @ApiModelProperty("收银")
    private ServiceAreaRevenue serviceAreaRevenue;

    @ApiModelProperty("服务区车流量信息")
    private ServiceAreaFlowInfo serviceAreaFlowInfo;

    @ApiModelProperty("服务区车昨日流量信息")
    private ServiceAreaFlowRankDetail serviceAreaFlowRankDetail;
}
