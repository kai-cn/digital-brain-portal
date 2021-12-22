package com.kingroad.brainui.pc.servicearea.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 服务区预警实体类
 * @author yf
 * @date 2021/12/15
 */
@Data
@ApiModel(description = "服务区实体类")
public class ServiceAreaWarnDto extends BaseDto {

    /**
     *  0:正常，1：封闭，2:拥堵预警，3:火灾预警
     */
    @ApiModelProperty("状态，-1: 异常数据或数据不存在 0:正常，1：封闭，2:拥堵预警，3:火灾预警")
    private Integer status;

}
