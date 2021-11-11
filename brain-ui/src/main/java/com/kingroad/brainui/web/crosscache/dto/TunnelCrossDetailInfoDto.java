package com.kingroad.brainui.web.crosscache.dto;

import java.util.List;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("隧道详细信息")
public class TunnelCrossDetailInfoDto {
	@ApiModelProperty("评定等级")
	private String level;
	
	@ApiModelProperty("隧道长度类型")
	private String lenType;
	
	@ApiModelProperty("隧道长度")
	private String len;
	
	@ApiModelProperty("中心桩号")
	private String pileNo;
	
	@ApiModelProperty("列表_隧道监控信息列表")
	List<TunnelMonitorAreaInfoDto> monitorAreas;
	
	@ApiModelProperty("co检测仪")
	private CoDetectorDto coDetectorDto;
	
	@ApiModelProperty("vi检测仪")
	private ViDetectorDto viDetectorDto;
	
	@ApiModelProperty("消防水池")
	private FirePoolDto firePoolDto;
	
	@ApiModelProperty("火灾报警器")
	private FireDetectorDto fireDetectorDto;
	
	@ApiModelProperty("救援电话数量")
	private String phoneNum;
}
