package com.kingroad.brainui.web.carflow.dto;

import java.math.BigDecimal;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "当日异常车辆dto")
public class AbNormalCarDto {

	@ApiModelProperty("总通行车流量")
	private BigDecimal generalCarCount;
	
	@ApiModelProperty("大车小标")
	private BigDecimal draySmallLabel;
	
	@ApiModelProperty("U/J车型")
	private BigDecimal ujCar;
}
