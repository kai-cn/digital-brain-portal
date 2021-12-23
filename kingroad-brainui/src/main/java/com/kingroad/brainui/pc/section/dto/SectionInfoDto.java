package com.kingroad.brainui.pc.section.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/12/15 09:15
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "路段基础信息包装类")
public class SectionInfoDto {

    @ApiModelProperty("路段编码")
    private String sectionCode = "";

    @ApiModelProperty("路段名称")
    private String sectionName = "";

    @ApiModelProperty("管理中心编码")
    private String orgCode = "";

    @ApiModelProperty("管理中心名称")
    private String orgName = "";

    @ApiModelProperty("当日流量")
    private String num = "";

    @ApiModelProperty("排名")
    private String rank = "";

    @ApiModelProperty("等级[1,2,3,4]流量[500,1000,2000]事故[1,3,5]收费[5w,50w,100w]")
    private String level = "";

    @ApiModelProperty("更新时间")
    private String updateTime = "";
}
