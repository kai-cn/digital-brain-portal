package com.kingroad.brainui.web.realTimeTraffic.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@Data
@ApiModel(description = "实时路况信息")
public class TrafficRoadTollDto {

	@ApiModelProperty("所属大类型[3:高德拥堵类型, 5:交通类型, 6:拥堵收费站类型]")
	private String category;
	@ApiModelProperty("名称")
	private String name;
	@ApiModelProperty("时间")
	private String startTime;
	@ApiModelProperty("详情内容")
	private String eventDesc;
	@ApiModelProperty("交通类型: 交通缓存id / 拥堵类型: 拥堵缓存id / 拥堵收费站类型: 收费站国编")
	private String code;
	@ApiModelProperty("拥堵收费站类型[101:缓行, 102:拥堵]")
	private String type;
	@ApiModelProperty("纬度")
	private String latitude;
	@ApiModelProperty("经度")
	private String longitude;
	@ApiModelProperty("收费站名称")
	private String tollName;
	@ApiModelProperty("拥堵长度(单位: 米)")
	private Integer lenght;
	@ApiModelProperty("所属管理中心")
	private String orgName;
}