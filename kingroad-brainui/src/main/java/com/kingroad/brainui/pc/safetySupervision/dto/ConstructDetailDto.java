package com.kingroad.brainui.pc.safetySupervision.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "拟建/在建项目")
public class ConstructDetailDto {

    @ApiModelProperty("总数")
    private String total;

    @ApiModelProperty("改扩建")
    private String expansion;

    @ApiModelProperty("新建")
    private String newly;
}
