package com.kingroad.brainui.web.video.dto;

import java.util.List;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "告警摄像头列表数据")
public class AlarmCameras {
	
	@ApiModelProperty("拥堵路段Code(如果拥堵路段不存在则返回空)")
	private String code;
	
	@ApiModelProperty("摄像头列表")
	private List<VideoInfoDto> videoList;
	
	

}
