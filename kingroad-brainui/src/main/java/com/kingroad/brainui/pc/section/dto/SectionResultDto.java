package com.kingroad.brainui.pc.section.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/12/15 09:15
 */
@Data
@ApiModel(description = "路段基础信息包装类")
public class SectionResultDto {

    @ApiModelProperty("详情list")
    private List<SectionInfoDto> sectionInfoList;

    @ApiModelProperty("更新时间")
    private String updateTime = "";
}
