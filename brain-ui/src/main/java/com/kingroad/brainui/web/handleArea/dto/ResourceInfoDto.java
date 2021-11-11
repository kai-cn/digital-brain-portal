package com.kingroad.brainui.web.handleArea.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "区域资源信息")
public class ResourceInfoDto {

	@ApiModelProperty("ID")
	private Integer id;
	
	@ApiModelProperty("资源code")
	private String indexCode;
	
	@ApiModelProperty("资源名称")
	private String name;
	
	@ApiModelProperty("父资源code")
	private String parentIndexCode;
	
	@ApiModelProperty("所属树code")
	private String treeCode;
}
