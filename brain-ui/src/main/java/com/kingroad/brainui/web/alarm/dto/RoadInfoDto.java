package com.kingroad.brainui.web.alarm.dto;

import java.util.List;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import com.kingroad.brainui.web.crosscache.dto.LngLatDto;
@Data
@ApiModel(description = "路线状态详细信息")
public class RoadInfoDto {

	@ApiModelProperty("路线状态[2:缓慢, 3:拥堵, 4:严重拥堵]")
	private int state;
	
	@ApiModelProperty("路线信息")
	private List<LngLatDto> points;
}
