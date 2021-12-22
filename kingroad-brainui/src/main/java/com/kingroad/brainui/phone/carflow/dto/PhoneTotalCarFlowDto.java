package com.kingroad.brainui.phone.carflow.dto;

import java.util.List;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@Data
@ApiModel(description = "总通行车辆dto")
public class PhoneTotalCarFlowDto {

	@ApiModelProperty("日总通行车辆")
	private List<PhoneCarFlowDto> dayFlow;
	
	@ApiModelProperty("月总通行车辆")
	private List<PhoneCarFlowDto> monthFlow;
}
