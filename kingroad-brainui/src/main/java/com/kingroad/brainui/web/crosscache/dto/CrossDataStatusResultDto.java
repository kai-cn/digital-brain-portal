package com.kingroad.brainui.web.crosscache.dto;

import java.math.BigDecimal;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
@ApiModel(description = "车辆卡口位置状态及超速信息")
public class CrossDataStatusResultDto extends CrossDataResultDto {

	@ApiModelProperty("位置类型[0:起点, 1:路上, 2:终点]")
	private String locationType;
	
	@ApiModelProperty("路线编码")
	private String roadCode;
	
	@ApiModelProperty("方向[0：上行，1：下行]")
	private String direction;
	
	@ApiModelProperty("所在桩号")
	private String pileNo;
	
	@ApiModelProperty("是否超速[0:否, 1:是]")
	private String isSpeeding;
	
	@ApiModelProperty("距离(Km)")
	private BigDecimal distance;
	
	@ApiModelProperty("平均速度")
	private BigDecimal aveSpeed;
	
	@ApiModelProperty("天气")
	private String rtWeather;
	
	@ApiModelProperty("建议行驶速度")
	private BigDecimal suggestSpeed;
	
	@ApiModelProperty("经过卡口时间")
	private String captureTime;
	
	@ApiModelProperty("时间判断[1:今日, 2:次日]")
	private String dayEnum;
}
