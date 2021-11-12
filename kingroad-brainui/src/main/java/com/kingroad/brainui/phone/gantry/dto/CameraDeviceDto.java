package com.kingroad.brainui.phone.gantry.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@Data
@ApiModel(description = "抓拍设备")
public class CameraDeviceDto {

	@ApiModelProperty("名称")
	private String name;
	
	@ApiModelProperty("状态")
	private int status;
	
	@ApiModelProperty("故障开始时间")
	private String faultTimeStart;
	
	@ApiModelProperty("故障时长")
	private String duration;
	
	@ApiModelProperty("故障名称")
	private String faultName;
}
