package com.kingroad.brainui.pc.tunnel.dto.inside;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("风机详情")
public class FanDetail {

    @ApiModelProperty("风机名称")
    private String name;

    @ApiModelProperty("0：关,1：开")
    private String value;
}
