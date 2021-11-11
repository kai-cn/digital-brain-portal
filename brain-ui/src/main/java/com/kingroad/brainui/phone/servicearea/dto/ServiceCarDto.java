package com.kingroad.brainui.phone.servicearea.dto;

import java.util.List;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@Data
@ApiModel(description = "服务区车辆信息dto")
public class ServiceCarDto {

	@ApiModelProperty("服务区名称")
	private String name;
	
	@ApiModelProperty("服务区停放车辆数")
	private int carCount;
	
	@ApiModelProperty("服务区停放车信息")
	private List<ServiceCarInfoDto> carInfos;
}
