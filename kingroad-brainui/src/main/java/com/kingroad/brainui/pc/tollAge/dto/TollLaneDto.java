package com.kingroad.brainui.pc.tollAge.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "车道状态")
public class TollLaneDto {

    @ApiModelProperty("车道状态")
    private String laneStatus;

    @ApiModelProperty("车道显示编码")
    private String showLaneCode;

    @ApiModelProperty("车道类型（中文）")
    private String laneType;

    @ApiModelProperty("车道类型（数字）：1：ETC车道；2：混合车道；3：MTC车道")
    private String Type;

    @ApiModelProperty("车道车流量")
    private String laneFlow;
}
