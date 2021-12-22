package com.kingroad.brainui.pc.section.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/12/15 09:15
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "路段昨日第一包装类")
public class SectionFirstDto {

    @ApiModelProperty("总量")
    private String total = "";

    @ApiModelProperty("第一的NUM")
    private String firstNum = "";

    @ApiModelProperty("第一编码")
    private String sectionCode = "";

    @ApiModelProperty("第一名称")
    private String sectionName = "";

}
