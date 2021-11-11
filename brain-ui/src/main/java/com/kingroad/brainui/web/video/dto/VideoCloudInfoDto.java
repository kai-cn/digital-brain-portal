package com.kingroad.brainui.web.video.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "云视频设备[设施]查询结果")
public class VideoCloudInfoDto {
	
	@ApiModelProperty("设备[设施]ID")
	private String deviceId;
	
	@ApiModelProperty("设备[设施]名称")
	private String name;
	
	@ApiModelProperty("设备[设施]经度")
	private String longitude;

	@ApiModelProperty("设备[设施]纬度")
	private String latitude;

	@ApiModelProperty("视频类型")
	private String type;

	@ApiModelProperty("所属机构名称")
	private String orgName;

	@ApiModelProperty("长度分类[1:特长隧道>3000米,2:长隧道>=1000米,3:中隧道>250米,4:短隧道<=250米]")
	private String lenType;
}
