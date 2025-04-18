package com.kingroad.brainui.pc.realtimetraffic.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.kingroad.brainui.web.crosscache.dto.LngLatStateDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Data
@ApiModel(description = "告警数据信息")
public class AlarmDataDto {

	@ApiModelProperty("告警类型[1:车辆告警类型, 2:救援类型, 3:断面类型, 4:高德拥堵类型]")
	private String alarmType;
	@ApiModelProperty("告警名称")
	private String alarmName;
	@ApiModelProperty("告警时间")
	private String alarmTime;
	@ApiModelProperty("告警详情内容")
	private String alarmContent;
	@ApiModelProperty("车辆告警类型时,车牌号 / 救援类型时,救援工单号")
	private String code;
	@ApiModelProperty("车辆告警类型时,车辆颜色编码")
	private String colorCode;
	@ApiModelProperty("详情id")
	private String detailId;


	/** 其他冗余字段，用于冗余字段方便前端使用 */
	@ApiModelProperty("拥堵状态[202:缓行, 203:拥堵, 204:严重拥堵]")
	private String type;

	@ApiModelProperty("事件名称描述")
	private String name;

	@ApiModelProperty("所属大类型[3:高德拥堵类型, 5:交通类型, 6:拥堵收费站类型]")
	private String category;

	@ApiModelProperty("事件描述")
	private String eventDesc;

	@ApiModelProperty("app事件描述")
	private String eventDescApp;

	@ApiModelProperty("app弹窗标题")
	private String brief;

	@ApiModelProperty("开始时间")
	private String startTime;


	//以下为查看拥堵路段详情冗余字段
	@ApiModelProperty("路段名称")
	private String roadName;

	@ApiModelProperty("起始位置")
	private String startAddress;

	@ApiModelProperty("终点位置")
	private String endAddress;

	@ApiModelProperty("拥堵距离(米)")
	private String distance;

	@ApiModelProperty("拥堵趋势")
	private String trend;

	@ApiModelProperty("持续拥堵时长(分钟)")
	private String durationMin;

	@ApiModelProperty("拥堵状态名称")
	private String stateName;

	@ApiModelProperty("平均速度(KM/h)")
	private BigDecimal speed;

	@ApiModelProperty("简易线路信息")
	private List<LngLatStateDto> statePoints;

	@ApiModelProperty("方向")
	private String direction;

	@ApiModelProperty("所在路段")
	private String belongSection;

	//以下字段为救援详情冗余字段
	@ApiModelProperty("救援状态")
	private String helpStatus;


	private String fillStatus;
	private String isAccurate;
	private String reasonType;
	private String reason;
	@JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
	private Date updateTime;
}
