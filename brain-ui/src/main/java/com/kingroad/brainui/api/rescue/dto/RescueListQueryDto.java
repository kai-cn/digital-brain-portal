package com.kingroad.brainui.api.rescue.dto;

import javax.validation.constraints.NotEmpty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 工单列表查询参数
 * 
 * @author waltfe
 * @create 2021年4月6日
 */
@Data
@ApiModel("工单列表查询参数")
public class RescueListQueryDto {
	
	@NotEmpty
	@ApiModelProperty("unionid")
	private String unionid;
	
	@ApiModelProperty("页码")
	private String page;

	@ApiModelProperty("每页显示数量")
	private String size;

}
