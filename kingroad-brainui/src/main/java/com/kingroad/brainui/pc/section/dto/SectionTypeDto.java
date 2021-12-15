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
@ApiModel(description = "路段详情接收参数")
public class SectionTypeDto {

    @ApiModelProperty("1:当日流量,2:当日事故,3:昨日收费")
    private String type;

}
