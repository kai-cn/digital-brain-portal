package com.kingroad.brainui.pc.servicearea.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 服务区排行
 * @author yujun
 * @date 2023/09/12
 */
@Data
@ApiModel(description = "ServiceAreaRandDto")
public class ServiceAreaRandDto {

    @ApiModelProperty("名称")
    private String name;

    @ApiModelProperty("数值")
    private BigDecimal value;

}
