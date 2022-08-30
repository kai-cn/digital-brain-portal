package com.kingroad.brainui.pc.bridge.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("称重检测")
public class WeighDto {

    @ApiModelProperty("称重检测数")
    private String weighNum;

    @ApiModelProperty("桥梁总数")
    private String totalNum;
}
