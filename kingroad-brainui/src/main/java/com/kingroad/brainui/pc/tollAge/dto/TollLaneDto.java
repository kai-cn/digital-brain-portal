package com.kingroad.brainui.pc.tollAge.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "车道状态")
public class TollLaneDto {

    @ApiModelProperty("车道状态")
    private String LANE_STATUS;

    @ApiModelProperty("车道显示编码")
    private String SHOW_LANE_CODE;

    @ApiModelProperty("车道类型（中文）")
    private String LANE_TYPE;

    @ApiModelProperty("车道车流量")
    private String LANE_FLOW;
}
