package com.kingroad.brainui.sso.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AppVersionDto {

	@ApiModelProperty("版本")
	private String version;

	@ApiModelProperty("更新url")
	private String url;
}
