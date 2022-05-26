package com.kingroad.brainui.pc.bigScreen.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

@Data
@ApiModel(description = "调度云救援工单请求参数")
public class RescueOrderDto {

    @ApiModelProperty(value = "年月日  1:年,2:月,3:日", required = true)
    @NotNull
    private Integer timeType;

    @ApiModelProperty(value = "驻点类型  1:一级驻点,2:二级驻点,3:三级驻点", required = true)
    @NotEmpty
    private String codeType;
}
