package com.kingroad.brainui.web.brief.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/10/27 11:43
 */
@Data
@ApiModel(description = "省界")
public class FlowListBoundary {

    @ApiModelProperty("路段名称")
    private String sectionName;

    @ApiModelProperty("机构名称")
    private String orgName;

    @ApiModelProperty("省界名称")
    private String boundaryName;

    @ApiModelProperty("经度")
    private String lon;

    @ApiModelProperty("流量")
    private String flow;

    @ApiModelProperty("纬度")
    private String lat;

}
