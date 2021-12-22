package com.kingroad.brainui.web.crosscache.dto;

import java.util.List;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "状态路线信息")
public class LngLatStateDto {

	public LngLatStateDto() {
	}

	public LngLatStateDto(Integer state, String code) {
		this.state = state;
		this.code = code;
	}
	
	@ApiModelProperty("状态")
	private Integer state;
	
	@ApiModelProperty("唯一标识")
	private String code;

	@ApiModelProperty("线路点信息")
	public List<PointDto> points;
}
