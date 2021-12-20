package com.kingroad.brainui.pc.servicearea.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * 服务区预两客一危体类
 * @author yf
 * @date 2021/12/18
 */
@Data
@ApiModel(description = "服务区两客一危")
public class ServiceAreaTotalVehicleDto {

    @ApiModelProperty("两客一危状态集合")
    private List<ServiceAreaVehicleDto> serviceAreaVehicleDtoList;

    @ApiModelProperty("两客一危数量")
    private Integer vehicleCount;

    @ApiModelProperty("两客一危总对数")
    private Integer vehicleTotalCount;
}
