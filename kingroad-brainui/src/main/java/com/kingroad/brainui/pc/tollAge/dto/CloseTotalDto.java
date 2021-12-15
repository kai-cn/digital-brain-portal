package com.kingroad.brainui.pc.tollAge.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel
public class CloseTotalDto {

    @ApiModelProperty("封闭个数")
    private int closeCount;

    @ApiModelProperty("封闭总时长")
    private int closeTime;

}
