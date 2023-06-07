package com.kingroad.exposeInterface.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("车道封闭收费站")
public class LaneCloseTollDto {

    @ApiModelProperty("收费站编码")
    private String tollCode;

    @ApiModelProperty("收费站名称")
    private String tollName;

    @ApiModelProperty("车道code")
    private String laneCode;

    @ApiModelProperty("车道类型")
    private String laneType;

    @ApiModelProperty("车道状态 (0:正常 1:封闭)")
    private String laneState;

}
