package com.kingroad.brainui.web.option.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("救援详情")
public class DetailInfoDto {

	@ApiModelProperty("救援队伍名称")
	private String teamName;
	
	@ApiModelProperty("救援人员信息")
	private String dispatchmembernames;
	
	@ApiModelProperty("受理时间")
	private String accepttime;
	
	@ApiModelProperty("救援状态")
	private String statusname;
}
