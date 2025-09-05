package com.kingroad.brainui.pc.tollage.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "实时拥堵信息实体类")
public class NowCongestDto {

    @ApiModelProperty("拥堵数量")
    private String ydNumber;

    @ApiModelProperty("拥堵时长(单位为分钟)")
    private String ydDuration;
}
