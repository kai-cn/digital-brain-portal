package com.kingroad.brainui.phone.gantry.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@ApiModel("流水信息")
@NoArgsConstructor
@AllArgsConstructor
public class FlowDto {

	@ApiModelProperty("流水时间")
	private String statisticsDate;
	@ApiModelProperty("抓拍数")
	private int flow;
	@ApiModelProperty("流水排名")
	private int level;
	@ApiModelProperty("流水数")
	private Integer reportFlow;
	@ApiModelProperty("流水误差率")
	private Double  errorRate;
	@ApiModelProperty("是否正常")
	private boolean abnormal;
}
