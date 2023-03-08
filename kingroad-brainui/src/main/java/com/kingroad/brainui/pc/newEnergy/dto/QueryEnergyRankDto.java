package com.kingroad.brainui.pc.newEnergy.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "新能源车流排名请求参数")
public class QueryEnergyRankDto {

    @ApiModelProperty(value = "日期格式:yyyy-MM", required = true)
    private String time;

    @ApiModelProperty("车流类型 [0：总流量，1：客车流量，2：货车流量]")
    private String flowType;

    @ApiModelProperty("排序方式 [正序:desc  倒序:asc]")
    private String orderBy;

    @ApiModelProperty("排名类型 [路段:1  收费站:2  服务区:3]")
    private String type;
}
