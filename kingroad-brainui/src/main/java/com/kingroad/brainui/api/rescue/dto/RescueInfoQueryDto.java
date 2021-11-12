package com.kingroad.brainui.api.rescue.dto;

import javax.validation.constraints.NotEmpty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 工单信息查询参数
 * 
 * @author waltfe
 * @create 2021年4月6日
 */
@Data
@ApiModel("工单信息查询参数")
public class RescueInfoQueryDto {
	
	
	@NotEmpty
	@ApiModelProperty("unionid")
	private String unionid;
	
	@NotEmpty
	@ApiModelProperty("工单ID")
	private String rescueid;
	
	@NotEmpty
	@ApiModelProperty("被救援车 ID")
	private String berescuedid;

}
