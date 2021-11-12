package com.kingroad.brainui.phone.help.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "救援订单信息dto")
public class HitchOrderInfoDto {

	@ApiModelProperty("订单id")
	private String rescueid;
	@ApiModelProperty("被救援车id")
	private String berescuedid;
	@ApiModelProperty("事故地点")
	private String location;
	@ApiModelProperty("路段编码")
	private String roadCode;
	@ApiModelProperty("方向")
	private String direction;
}
