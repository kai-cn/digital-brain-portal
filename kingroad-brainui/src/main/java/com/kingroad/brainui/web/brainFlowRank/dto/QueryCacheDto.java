package com.kingroad.brainui.web.brainFlowRank.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotEmpty;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/10/21 15:56
 */
@Data
@ApiModel(description = "缓存请求参数")
public class QueryCacheDto {

    @ApiModelProperty("机构编码")
    private String orgCode;

    @NotEmpty
    @ApiModelProperty(value = "缓存名称[0:机构编码,1:路段,2:省界,3:收费站,4:服务区]", required = true)
    private String flowName;
}
