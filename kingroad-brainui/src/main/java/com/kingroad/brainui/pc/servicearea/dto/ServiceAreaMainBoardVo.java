package com.kingroad.brainui.pc.servicearea.dto;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author yf
 * @date 2021/12/21
 */
@Data
@ApiModel("服务区")
public class ServiceAreaMainBoardVo {

    @ApiModelProperty("服务区数据")
    private List<ServiceAreaMainBoardDto> serviceAreaMainBoardDtoList;

    @ApiModelProperty("预警数量")
    private Integer warnCount;

    @ApiModelProperty("总对数")
    private Integer totalCount;

    @ApiModelProperty("两客一危")
    private Integer vehicleCount;
}
