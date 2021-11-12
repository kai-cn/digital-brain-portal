package com.kingroad.brainui.web.brainFlowRank.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author jiaokunpeng
 * @date 2021-10-21
 */
@Data
@ApiModel(description = "流量变化趋势返回参数")
public class ResultChangeDto {

	@ApiModelProperty("timeType为0返回每天的0-23点，timeType为1返回1-31日，timeType为2时返回1-12月")
	private String[] date;

	@ApiModelProperty("上一天、上一月、上一年的流量")
	private String[] last;

	@ApiModelProperty("当天，当月，当年的流量")
	private String[] now;

}
