package com.kingroad.brainui.web.brief.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/10/27 11:43
 */
@Data
@ApiModel(description = "服务区")
public class FeeListService {

    @ApiModelProperty("路段编码")
    private String sectionCode;

    @ApiModelProperty("路段名称")
    private String sectionName;

    @ApiModelProperty("管理中心名称")
    private String manageName;

    @ApiModelProperty("实得通行费/万元")
    private String feelReal;

    @ApiModelProperty("排名")
    private String rank;

    @ApiModelProperty("路段编码")
    private String roadCode;

    @ApiModelProperty("路段名称")
    private String roadName;

}
