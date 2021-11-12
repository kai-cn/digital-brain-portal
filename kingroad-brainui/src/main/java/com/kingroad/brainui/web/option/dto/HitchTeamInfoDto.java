package com.kingroad.brainui.web.option.dto;

import java.math.BigDecimal;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@Data
@ApiModel(description = "排障队伍信息")
public class HitchTeamInfoDto {

	@ApiModelProperty("正在作业队伍数")
	private BigDecimal workingRanks;
	@ApiModelProperty("待命作业队伍数")
	private BigDecimal waitingRanks;
	@ApiModelProperty("已完成排障数")
	private BigDecimal completeHitch;
	@ApiModelProperty("总队伍数量")
	private BigDecimal teamCount;
}
