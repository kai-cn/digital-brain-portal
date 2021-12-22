package com.kingroad.brainui.pc.maintain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "桥梁/隧道类别")
public class ClassDto {

    @ApiModelProperty("一类")
    private String A;

    @ApiModelProperty("二类")
    private String B;

    @ApiModelProperty("三类")
    private String C;

    @ApiModelProperty("四类")
    private String D;

    @ApiModelProperty("五类")
    private String E;

    @ApiModelProperty("未检测")
    private String F;
}
