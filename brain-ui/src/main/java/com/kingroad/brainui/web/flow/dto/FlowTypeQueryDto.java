package com.kingroad.brainui.web.flow.dto;

import javax.validation.constraints.NotEmpty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "流量查询信息")
public class FlowTypeQueryDto {

    @NotEmpty
    @ApiModelProperty(value = "流量类型[1:收费站, 2:断面, 3:服务区]", required = true)
    private String flowType;

    @ApiModelProperty(value = "获取排行前个数")
    private Integer n = 5;
    
    @ApiModelProperty(value = "来源")
    private String source = "pc";
}
