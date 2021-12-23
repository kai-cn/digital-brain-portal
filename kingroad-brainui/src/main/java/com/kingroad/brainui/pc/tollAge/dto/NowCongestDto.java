package com.kingroad.brainui.pc.tollAge.dto;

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

    @ApiModelProperty("拥堵等级：1:轻微；2：一般；3：严重；4：特别严重；5：重大")
    private String ydType;
}
