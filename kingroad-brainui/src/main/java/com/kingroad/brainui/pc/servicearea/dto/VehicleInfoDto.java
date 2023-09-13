package com.kingroad.brainui.pc.servicearea.dto;


import cn.hutool.core.util.StrUtil;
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

    @ApiModelProperty("服务区名称")
    private String serviceName;

    @ApiModelProperty("驶入时间")
    private String incomeTime;

    @ApiModelProperty("滞留时间")
    private Long residenceTime;

    @ApiModelProperty("车辆类型：1：班车客运  2：包车客运 3:危险品货运")
    private Integer type;
}
