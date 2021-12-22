package com.kingroad.brainui.web.crosscache.dto;

import java.util.List;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@Data
@ApiModel("服务区详细信息")
public class ServiceAreaCrossDetailInfoDto {

	@ApiModelProperty("列表_上下行服务区数据信息")
	List<ServiceAreaInfoDto> serviceAreaInfos;
	
	@ApiModelProperty("列表_服务区监控信息列表")
	List<MonitorAreaInfoDto> monitorAreas;
}
