package com.kingroad.brainui.pc.realtimetraffic.dto;

import com.kingroad.brainui.api.tVehicleWaste.dto.LatLngDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(description = "高德交通事件信息")
public class ConGdInfoDto {
	
	@ApiModelProperty("详细类型[1:事故和故障, 2:施工, 3:管制, 4:恶劣天气, 5:路面湿滑, 6:公告]")
	private String type;
	
	@ApiModelProperty("事件名称描述")
	private String name;
	
	@ApiModelProperty("交通ID")
	private String code;
	
	@ApiModelProperty("线路(暂留)")
	private List<LatLngDto> points;
	
	@ApiModelProperty("事件标题")
	private String brief;
	
	@ApiModelProperty("发布方名称")
	private String nickName;
	
	@ApiModelProperty("纬度")
	private String latitude;
	
	@ApiModelProperty("经度")
	private String longitude;
	
	@ApiModelProperty("道路名称")
	private String roadName;
	
	@ApiModelProperty("事件描述")
	private String eventDesc;
	
	@ApiModelProperty("开始时间")
	private String startTime;
	
	@ApiModelProperty("预计结束时间")
	private String endTime;
	
	@ApiModelProperty("所属大类型[3:高德拥堵类型, 5:交通类型, 6:拥堵收费站类型]")
	private String category;
	
	@ApiModelProperty("事故状态")
	private String status;
}
