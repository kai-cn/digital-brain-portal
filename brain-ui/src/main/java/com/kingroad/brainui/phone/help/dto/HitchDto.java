package com.kingroad.brainui.phone.help.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("移动端救援dto")
public class HitchDto {
	@ApiModelProperty("救援编码")
	private String code;
	@ApiModelProperty("救援类型")
	private String type;
	@ApiModelProperty("救援位置")
	private String location;
	@ApiModelProperty("救援发生时间")
	private String time;
	@ApiModelProperty("事故位置纬度")
	private String latitude;
	@ApiModelProperty("事故位置经度")
	private String longitude;
	@ApiModelProperty("救援当前状态")
	private String status;
}
