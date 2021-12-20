package com.kingroad.brainui.pc.servicearea.dto;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * 服务区预警实体类
 * @author yf
 * @date 2021/12/18
 */
@Data
@ApiModel(description = "服务区预警")
public class ServiceAreaTotalWarnDto {

    @ApiModelProperty("服务区预警状态集合")
    private List<ServiceAreaWarnDto> serviceAreaWarnDto;

    @ApiModelProperty("预警数量")
    private Integer warnCount;

    @ApiModelProperty("预警总对数")
    private Integer warnTotalCount;
}
