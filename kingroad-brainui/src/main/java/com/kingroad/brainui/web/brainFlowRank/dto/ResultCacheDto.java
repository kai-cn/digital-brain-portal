package com.kingroad.brainui.web.brainFlowRank.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/10/21 20:25
 */
@Data
@ApiModel(description = "缓存返回参数")
public class ResultCacheDto {

    @ApiModelProperty("机构名称")
    private String orgName;

    @ApiModelProperty("机构编码")
    private String orgCode;

    @ApiModelProperty("机构简称")
    private String orgShortName;

    @ApiModelProperty("路段编码")
    private String sectionCode;

    @ApiModelProperty("路段名称")
    private String sectionName;

    @ApiModelProperty("省界名称")
    private String gantryAliasName;

    @ApiModelProperty("省界门架名称")
    private String gantryName;

    @ApiModelProperty("省界门架编码")
    private String gantryCode;

    @ApiModelProperty("收费站业务唯一编码/服务区业务唯一编码")
    private String idCard;

    @ApiModelProperty("收费站编码")
    private String tollCode;

    @ApiModelProperty("收费站名称")
    private String tollName;

    @ApiModelProperty("服务区编码")
    private String serviceCode;

    @ApiModelProperty("服务区名称")
    private String serviceName;
    
    @ApiModelProperty("排序")
    private int orgSequence;
}
