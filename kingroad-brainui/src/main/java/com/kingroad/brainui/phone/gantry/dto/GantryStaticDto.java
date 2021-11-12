package com.kingroad.brainui.phone.gantry.dto;

import java.util.List;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@Data
@ApiModel(description = "门架统计信息")
public class GantryStaticDto {

	@ApiModelProperty("门架信息")
	private List<GantryDto> gantrys;

	@ApiModelProperty("总故障数")
	private int sumNum;
	
	@ApiModelProperty("门架故障数量")
	private int fulatNum;
	
	@ApiModelProperty("门架流水异常数量")
	private int flowExceptionNum;
	
	@ApiModelProperty("抓拍数量")
	private int cameraNum;
	
	@ApiModelProperty("etc门架数量")
	private int etcGantryNum;
}
