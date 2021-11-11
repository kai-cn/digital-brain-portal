package com.kingroad.brainui.web.flow.dto;

import javax.validation.constraints.NotEmpty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@Data
@ApiModel(description = "流量排行弹框查询信息")
public class FlowTypeRankQueryDto {
	
	@NotEmpty
	@ApiModelProperty("流量类型[1:收费站, 2:断面, 3:服务区]")
	private String flowType;
	
	@ApiModelProperty(value = "获取排行前个数")
	private Integer n = 20;
	
	@ApiModelProperty(value = "搜索名称")
	private String name;
	
	@ApiModelProperty("排序方式:[asc : 升序, desc : 降序], 默认:升序")
	private String orderBy;
}
