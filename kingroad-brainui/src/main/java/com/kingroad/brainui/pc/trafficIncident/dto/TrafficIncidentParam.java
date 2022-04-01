package com.kingroad.brainui.pc.trafficIncident.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

/**
 * @author yf
 * @date 2022/3/30
 **/
@Data
@ApiModel("查询参数")
public class TrafficIncidentParam {

    @NotEmpty
    @ApiModelProperty("报警事件ID")
    private String alarmId;

    @NotEmpty
    @ApiModelProperty("报警类型")
    private String type;
}
