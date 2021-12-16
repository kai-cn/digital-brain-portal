package com.kingroad.brainui.pc.electromechanical.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "故障详细数量")
public class BreakdownDto {

    @ApiModelProperty("轻微故障数量")
    private String slightCount;

    @ApiModelProperty("一般故障数量")
    private String generalCount;

    @ApiModelProperty("严重故障数量")
    private String seriousCount;
}
