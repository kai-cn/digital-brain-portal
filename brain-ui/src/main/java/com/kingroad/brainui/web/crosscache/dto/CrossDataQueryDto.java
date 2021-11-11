package com.kingroad.brainui.web.crosscache.dto;

import javax.validation.constraints.NotNull;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "卡口详情查询信息")
public class CrossDataQueryDto {
	
	@NotNull
	@ApiModelProperty(value = "卡口类型[1:门架, 2:收费站, 3:服务区, 5:隧道]")
	private String type;
	
	@ApiModelProperty("卡口编码 / 车牌号")
	private String code;	
	
	@NotNull
	@ApiModelProperty("收费站状态选择[1:收费站封闭, 2:车道封闭, 3:收费站预警, 4:收费站动环预警]")
	private String status;
}
