package com.kingroad.brainui.web.crosscache.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 卡口详情数据
 * @author Qiuchen
 * @date 2021年3月25日
 */
@Data
@ApiModel(description = "卡口详情数据")
@EqualsAndHashCode(callSuper = false)
public class CrossDataResultDto extends CrossBaseResultDto {

	@ApiModelProperty("卡口类型[1:门架, 2:收费站, 3:服务区, 5:隧道]")
	private String type;

	@ApiModelProperty("卡口经度")
	private String longitude;

	@ApiModelProperty("卡口纬度")
	private String latitude;

	@ApiModelProperty("出入口封闭[0:收费站全关闭, 1:收费站未封闭, 2:入口封闭, 3:出口封闭]")
	private String closeCross;

	@ApiModelProperty("是否关闭车道卡口[0:绿色, 1:黄色, 2:紫色, 3:红色]")
	private String closeLaneCross;

	@ApiModelProperty("收费站拥堵状态[0:正常, 1:动环预警, 2:拥堵, 3:多种预警(拥堵预警 + 动环预警)]")
	private String rampCross;

	@ApiModelProperty("所属管理中心名称")
	private String orgName;

	@ApiModelProperty("服务区:两客一危数量[1: 0, 2: 1-5, 3: 5-10, 4: 10以上]")
	private String state;

	@ApiModelProperty("国编号码")
	private String gcode;

	@ApiModelProperty("动环告警等级[1:正常, 2:温度告警, 3:湿度告警, 4:水浸告警, 5:烟雾告警, 6:门禁告警, 7:动力告警]")
	private String dhAlarmLevel;

	@ApiModelProperty("门架是否正常")
	private String normal;

	@ApiModelProperty("隧道是否预警[1:正常, 0:预警]")
	private String tunnelNormal;

	@ApiModelProperty("收费站拥堵状态[0:正常, 1:缓行, 2:拥堵],移动端使用,不与web端冲突")
	private String rampStatus;
}
