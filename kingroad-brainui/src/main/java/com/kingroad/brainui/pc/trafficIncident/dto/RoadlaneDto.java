package com.kingroad.brainui.pc.trafficIncident.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author yf
 * @date 2022/4/1
 **/
@Data
public class RoadlaneDto {

    @ApiModelProperty("车道数")
    private String laneNum;

    @ApiModelProperty("是否有匝道，1：有；0：无")
    private String ramp;

    @ApiModelProperty("是否有应急车道，1：有；0：无")
    private String emergencyLane;

    @ApiModelProperty("阻塞第几条车道")
    private List<BlockDto> block;



}
