package com.kingroad.brainui.web.brainFlowRank.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/10/21 15:56
 */
@Data
@ApiModel(description = "流量前五请求参数")
public class QueryTopDto {

    @ApiModelProperty(value = "流量名称[1:路段,2:省界,3:收费站,4:服务区]", required = true)
    private String flowName;
}
