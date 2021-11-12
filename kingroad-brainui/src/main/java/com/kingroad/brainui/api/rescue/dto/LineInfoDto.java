package com.kingroad.brainui.api.rescue.dto;

import java.util.List;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import com.kingroad.brainui.api.tVehicleWaste.dto.LatLngDto;
@Data
@ApiModel(description = "救援线路信息")
public class LineInfoDto {

	@ApiModelProperty("路线信息")
	private List<LatLngDto> points;
}
