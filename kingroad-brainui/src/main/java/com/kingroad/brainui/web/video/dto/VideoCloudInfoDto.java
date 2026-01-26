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

	private String orgCode;

	@ApiModelProperty("长度分类[1:特长隧道>3000米,2:长隧道>=1000米,3:中隧道>250米,4:短隧道<=250米]")
	private String lenType;

	@ApiModelProperty("新增字段：监控资源类型[0:枪机,1:半球,2:快球,3:带云机]")
	private String cameraType;

	@ApiModelProperty("新增字段：监控资源状态[0:离线,1:在线]")
	private String status;

	@ApiModelProperty("置灰状态 1：是 2: 否")
	private Integer grayStatus;

	@ApiModelProperty("路段编号")
	private String sectionCode;

	@ApiModelProperty("路段名称")
	private String sectionName;

	@ApiModelProperty("附近 - 距离")
	private String nearbyDistance;

	@ApiModelProperty("GIS坐标类型 [1:收费站 2:服务区 3:隧道 4:桥梁 5:门架]")
	private String GISType;

	@ApiModelProperty("监控计数器用于[1:收费站 2:服务区 3:隧道]")
	private VideoCount counts;

	@ApiModelProperty("是否有事件")
	private boolean hasEvent;

	@ApiModelProperty("收费站关闭类型（00：出入口关闭，01：入口关闭；10：出口关闭；11：正常）")
	private String closeType;
	private String rampType;

	@ApiModelProperty("隧道是否事件报警（0：否，1：是）")
	private String isEventAlarm;

	@ApiModelProperty("隧道是否报警（0：否，1：是，2：无动环设备）")
	private String isAlarm;

	@ApiModelProperty("收费站车流量排名")
	private String tollFlowRank;

	@ApiModelProperty("车流")
	private String flow;

	@ApiModelProperty("拥堵状态 1:通畅；2：缓行；3：拥堵")
	private String ydType;
}
