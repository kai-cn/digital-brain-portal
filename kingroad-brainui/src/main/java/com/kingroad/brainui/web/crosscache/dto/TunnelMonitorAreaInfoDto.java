package com.kingroad.brainui.web.crosscache.dto;

import java.util.List;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import com.kingroad.brainui.web.video.dto.CameraResultDto;
@Data
@ApiModel(description = "隧道监控信息")
public class TunnelMonitorAreaInfoDto {

	@ApiModelProperty("名称")
	private String name;
	
	@ApiModelProperty("排序")
	private int sort;
	
	@ApiModelProperty("摄像头信息列表")
	private List<CameraResultDto> cameras;
}
