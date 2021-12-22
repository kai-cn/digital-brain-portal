package com.kingroad.brainui.web.realTimeTraffic.dto;

import java.util.List;

import com.kingroad.brainui.pc.cacheEntity.section.LocationPlatformCache;
import com.kingroad.brainui.web.locationPlatform.dto.EquipmentDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import com.kingroad.brainui.web.alarm.dto.AlarmDataDto;
import com.kingroad.brainui.web.alarm.dto.ConGdInfoDto;
import com.kingroad.brainui.web.alarm.dto.CongestionInfoDto;

@Data
@ApiModel(description = "实时路况数量及列表信息")
public class RealTimeTrafficStaticDto {
	@ApiModelProperty("定位车辆数量")
	private int positionCarNum;

	@ApiModelProperty("定位车辆列表")
	private List<LocationPlatformCache> positionCarList;

	@ApiModelProperty("交通管制数量")
	private int trafficControlNum;
	
	@ApiModelProperty("路段拥堵数量")
	private int roadCongestionNum;
	
	@ApiModelProperty("收费站拥堵数量")
	private int tollStationsCongestionNum;
	
	@ApiModelProperty("交通管制信息列表")
	private List<ConGdInfoDto> trafficControlList;
	
	@ApiModelProperty(value = "路段拥堵路线列表")
	private List<CongestionInfoDto> roadCongestionList;
	
	@ApiModelProperty("路段拥堵信息列表")
	private List<AlarmDataDto> roadCongestingAlarmList;
	
	@ApiModelProperty("收费站拥堵列表")
	private List<TrafficRoadTollDto> tollStationsCongestionList;
	
	@ApiModelProperty("故障")
	private List<ConGdInfoDto> faults;
	
	@ApiModelProperty("故障数量")
	private int faultNum;
	
	@ApiModelProperty("施工")
	private List<ConGdInfoDto> cons;
	
	@ApiModelProperty("施工数量")
	private int conNum;
	
	@ApiModelProperty("封路")
	private List<ConGdInfoDto> controls;
	
	@ApiModelProperty("封路数量")
	private int controlNum;
	
	@ApiModelProperty("恶劣天气")
	private List<ConGdInfoDto> badWeters;
	
	@ApiModelProperty("恶劣天气数量")
	private int badWeterNum;
	
	@ApiModelProperty("湿滑路面")
	private List<ConGdInfoDto> slippers;
	
	@ApiModelProperty("路面湿滑数量")
	private int slipperRoadNum;
	
	@ApiModelProperty("公告")
	private List<ConGdInfoDto> notes;
	
	@ApiModelProperty("公告数量")
	private int noteNum;
}
