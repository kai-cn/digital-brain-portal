package com.kingroad.brainui.pc.trafficIncident.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author yangfu
 * @date 2022/4/14 16:11
 **/
@Data
@ApiModel("车道信息")
public class LaneDto {

    @ApiModelProperty("车道类型 0：拥堵 1：畅通")
    private Integer type = 1;

    @ApiModelProperty("车道名称")
    private String name;
}
