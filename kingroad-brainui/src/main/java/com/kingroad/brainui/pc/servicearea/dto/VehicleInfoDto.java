package com.kingroad.brainui.pc.servicearea.dto;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author yf
 * @date 2021/12/16
 */
@Data
@ApiModel("弹窗两客一危 车辆信息")
public class VehicleInfoDto {

    @ApiModelProperty("车牌")
    private String licencePlate;

    @ApiModelProperty("驶入时间")
    private String incomeTime;

    @ApiModelProperty("滞留时间")
    private Long residenceTime;
}
