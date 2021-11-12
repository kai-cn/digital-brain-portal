package com.kingroad.brainui.phone.help.dto;

import java.util.List;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "当前救援中信息数据dto")
public class HitchIngDto {

	@ApiModelProperty("救援进行中的救援数量")
	private int num;
	@ApiModelProperty("救援进行中的救援信息")
	private List<HitchDto> hitchs;
}
