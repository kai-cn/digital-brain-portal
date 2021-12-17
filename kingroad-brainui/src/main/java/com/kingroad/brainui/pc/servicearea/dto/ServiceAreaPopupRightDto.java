package com.kingroad.brainui.pc.servicearea.dto;

import com.kingroad.brainui.pc.cacheEntity.servicearea.ServiceAreaEnergy;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author yf
 * @date 2021/12/16
 */
@Data
@ApiModel(description = "弹窗右侧面板")
public class ServiceAreaPopupRightDto {

    @ApiModelProperty("车流量及排名")
    private ServiceAreaPopupTrafficFlowDto serviceAreaPopupTrafficFlowDto;

    @ApiModelProperty("两客一危")
    private ServiceAreaPopupVehicleDto serviceAreaPopupVehicleDto;

    @ApiModelProperty("能源")
    private ServiceAreaEnergy serviceAreaEnergy;
}
