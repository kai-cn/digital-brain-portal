package com.kingroad.brainui.phone.gantry.dto;

import java.math.BigDecimal;
import java.util.List;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@Data
@ApiModel(description = "近一周uj折线信息dto")
public class CarUjDto {

	@ApiModelProperty("时间")
	private List<String> date;
	@ApiModelProperty("数量")
	private List<BigDecimal> numJ;
	@ApiModelProperty("数量")
	private List<BigDecimal> numU;
}
