package com.kingroad.brainui.pc.tollage.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "拥堵统计")
public class CongestTotalDto {

    @ApiModelProperty("拥堵个数")
    private int congestCount;

    @ApiModelProperty("拥堵长度超过500米个数")
    private int congestLengthCount;

    @ApiModelProperty("拥堵总时长")
    private String congestTime;
}
