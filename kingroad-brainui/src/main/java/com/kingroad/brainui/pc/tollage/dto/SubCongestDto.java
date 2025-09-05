package com.kingroad.brainui.pc.tollage.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "分段拥堵信息实体类")
public class SubCongestDto {

    @ApiModelProperty("拥堵数量")
    private String ydNumber;

    @ApiModelProperty("拥堵时长(单位为分钟)")
    private String ydDuration;

    @ApiModelProperty("拥堵等级：5:轻微；4：一般；3：严重；2：特别严重；1：重大")
    private String ydType;
}
