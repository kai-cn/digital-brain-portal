package com.kingroad.brainui.phone.carflow.dto;

import java.math.BigDecimal;
import java.util.List;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@Data
@ApiModel(description = "车流折线信息")
public class CarFlowLineDto {

	@ApiModelProperty("日期")
	private List<String> date;
	
	@ApiModelProperty("当前数据")
	private List<BigDecimal> now;
	
	@ApiModelProperty("上一次数据")
	private List<BigDecimal> last;

	@ApiModelProperty("昨天数据")
	private List<BigDecimal> yesterday;
}
