package com.kingroad.brainui.pc.servicearea.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author yf
 * @date 2021/12/16
 */
@Data
@ApiModel("两客一危")
public class ServiceAreaVehicleDto extends BaseDto{

    @ApiModelProperty("状态 0: 未停放两客一危  1：停放两客一危")
    private Integer status;
}
