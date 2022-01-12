package com.kingroad.brainui.pc.maintain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "巡查路线")
public class PatrolRouteDto {

    @ApiModelProperty("路线代码")
    private String roadCode;

    @ApiModelProperty("巡查状态  0:未巡查,1:已巡查")
    private String isPatrol;
}
