package com.kingroad.brainui.pc.realtimetraffic.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Data
@ApiModel(description = "拥堵路线详细信息")
public class CongestionInfoDto {

	@ApiModelProperty("拥堵ID")
	private String code;

	@ApiModelProperty("拥堵状态[2:缓行, 3:拥堵, 4:严重拥堵]")
	private String type;

	@ApiModelProperty("事件名称描述")
	private String name;

	@ApiModelProperty("路线名称")
	private String roadName;

	@ApiModelProperty("路段编码")
	private String sectionCode;

	@ApiModelProperty("路段名称")
	private String sectionName;

	@ApiModelProperty("拥堵状态[2:缓行, 3:拥堵, 4:严重拥堵]")
	private Integer state;

	@ApiModelProperty("拥堵状态名称")
	private String stateName;

	@ApiModelProperty("通行时间")
	private String travelTime;

	@ApiModelProperty("长度")
	private String length;

	@ApiModelProperty("路线坐标")
	private List<LngLatDto> points;

	private List<List<LngLatDto>> pointsList;

	@ApiModelProperty("摄像头集合")
	private List<CameraResultDto> cameraList;

	@ApiModelProperty("拥堵距离(米)")
	private String distance;

	@ApiModelProperty("拥堵趋势")
	private String trend;

	@ApiModelProperty("持续拥堵时长(分钟)")
	private String durationMin;

	@ApiModelProperty("起始位置")
	private String startAddress;

	@ApiModelProperty("终点位置")
	private String endAddress;

	@ApiModelProperty("平均速度(KM/h)")
	private BigDecimal speed;

	@ApiModelProperty("所属大类型[3:高德拥堵类型, 5:交通类型, 6:拥堵收费站类型]")
	private String category;

	@ApiModelProperty("描述内容")
	private String content;

	@ApiModelProperty("事件描述")
	private String eventDesc;

	@ApiModelProperty("开始时间")
	private String startTime;

	@ApiModelProperty("起始经度")
	private String longitude;

	@ApiModelProperty("起始纬度")
	private String latitude;

	private BigDecimal impRate;

	@ApiModelProperty("拥堵方向 0-上行；1-下行 ")
	private String direction;

	@ApiModelProperty("拥堵趋势分析")
	private List trendList;

	private String fillStatus;
	private String isAccurate;
	private String reasonType;
	private String reason;
	@JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
	private Date updateTime;

	private Integer id;
}
