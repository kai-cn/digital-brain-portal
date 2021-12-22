package com.kingroad.brainui.web.option.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@Data
@ApiModel(description = "选项查询")
public class OptionQueryDto {

	@ApiModelProperty("类型[1:门架, 2:收费站, 3:服务区, 4:车牌号, 5:隧道]")
	private String type = "2";
}
