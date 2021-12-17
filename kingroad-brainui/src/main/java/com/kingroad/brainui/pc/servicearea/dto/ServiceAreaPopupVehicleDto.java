package com.kingroad.brainui.pc.servicearea.dto;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author yf
 * @date 2021/12/16
 */
@Data
@ApiModel(description = "弹窗两客一危")
public class ServiceAreaPopupVehicleDto {

    @ApiModelProperty("包车客运")
    private Integer charteredTransportCount;

    @ApiModelProperty("班车客运")
    private Integer scheduledTransportCount;

    @ApiModelProperty("危险品货运")
    private Integer hazardousGoodsFreightCount;

    @ApiModelProperty("总数量")
    private Integer total;

    @ApiModelProperty("车辆信息")
    private List<VehicleInfoDto> vehicleInfoDto;
}
