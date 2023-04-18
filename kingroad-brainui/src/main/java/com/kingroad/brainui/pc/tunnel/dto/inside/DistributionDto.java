package com.kingroad.brainui.pc.tunnel.dto.inside;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("配电设备")
public class DistributionDto {

    @ApiModelProperty("1路（0：关,1：开）")
    private String lineOne;

    @ApiModelProperty("2路（0：关,1：开）")
    private String lineTwo;

    @ApiModelProperty("3路（0：关,1：开）")
    private String lineThree;

    @ApiModelProperty("4路（0：关,1：开）")
    private String lineFour;

    @ApiModelProperty("0：无告警,1：有告警,2：无数据")
    private String state;
}
