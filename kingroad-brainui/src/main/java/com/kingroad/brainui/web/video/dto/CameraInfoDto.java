package com.kingroad.brainui.web.video.dto;

import java.util.List;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "摄像头列表信息")
public class CameraInfoDto {

	@ApiModelProperty("所属监控点名称")
	private String name;
	
	@ApiModelProperty("列表_摄像头信息")
	private List<CameraResultDto> codes;
	
	@ApiModelProperty("排序")
	private int sort;
}
