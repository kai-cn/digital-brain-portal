package com.kingroad.brainui.web.crosscache.dto;

import java.math.BigDecimal;
import java.util.List;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "行驶车辆位置信息")
public class CrossCarDataResultDto {

	@ApiModelProperty("车牌号")
	private String code;
	
	@ApiModelProperty("车牌颜色")
	private String carColor;
	
	@ApiModelProperty("车牌颜色代号")
	private String carColorCode;
	
	@ApiModelProperty("行驶过的卡口位置及状态集")
	private List<CrossDataStatusResultDto> locationList;
	
	@ApiModelProperty("路线信息集合")
	private List<LineInfoDto> lineList;
	
	@ApiModelProperty("高速入口")
	private String inTollName;
	
	@ApiModelProperty("进入高速入口时间")
	private String inTollTime;
	
	@ApiModelProperty("车辆类型")
	private String vtype;
	
	@ApiModelProperty("当前位置")
	private String locationName;
	
	@ApiModelProperty("最长持续驾驶")
	private BigDecimal maxDriveTime;
	
	@ApiModelProperty("行驶里程")
	private BigDecimal totalMileage;
	
	
	@ApiModelProperty("起点经度")
	private String longitude;

	@ApiModelProperty("起点纬度")
	private String latitude;
}
