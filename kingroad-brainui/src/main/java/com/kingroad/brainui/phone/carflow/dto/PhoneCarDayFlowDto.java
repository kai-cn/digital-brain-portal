package com.kingroad.brainui.phone.carflow.dto;

import java.util.List;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@Data
@ApiModel(description = "单日 /月日/节日车流dto")
public class PhoneCarDayFlowDto {

	@ApiModelProperty("单日车流")
	private List<PhoneCarDayFlowInfoDto> dayFlow;
	
	@ApiModelProperty("月日车流")
	private List<PhoneCarDayFlowInfoDto> monthFlow;
	
	@ApiModelProperty("节日车流")
	private List<PhoneCarHolDayFlowDto> holDayFlow; 
}
