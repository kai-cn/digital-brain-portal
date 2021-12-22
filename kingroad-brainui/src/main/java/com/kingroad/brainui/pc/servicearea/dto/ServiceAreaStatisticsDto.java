package com.kingroad.brainui.pc.servicearea.dto;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author yf
 * @date 2021/12/18
 */
@Data
@ApiModel("显示两客一危及预警数")
public class ServiceAreaStatisticsDto {

    @ApiModelProperty("两客一危")
    private ServiceAreaTotalVehicleDto serviceAreaTotalVehicleDto;

    @ApiModelProperty("预警")
    private ServiceAreaTotalWarnDto serviceAreaTotalWarnDto;

}
