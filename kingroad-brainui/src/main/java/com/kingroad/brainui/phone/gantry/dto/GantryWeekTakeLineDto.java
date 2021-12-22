package com.kingroad.brainui.phone.gantry.dto;

import java.math.BigDecimal;
import java.util.List;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@Data
@ApiModel(description = "近一周抓拍/流水dto")
public class GantryWeekTakeLineDto {

	@ApiModelProperty("日期")
	private List<String> date;
	@ApiModelProperty("抓拍")
	private List<BigDecimal> take;
	@ApiModelProperty("流水")
	private List<BigDecimal> flow;
}
