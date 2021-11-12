package com.kingroad.brainui.web.option.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "选项详情信息")
public class OptionDetailInfoDto {

	@ApiModelProperty("符合事件条件数量")
	private String num;
	
	@ApiModelProperty("/总数量")
	private String total;
	
	@ApiModelProperty("单位")
	private String unit;
	
	@ApiModelProperty("标题")
	private String title;
	
	@ApiModelProperty("排序")
	private int sort;
	
	@ApiModelProperty("类型[1: num + total, 2: total]")
	private String optionType;
	
	@ApiModelProperty("接口请求类型[0:收费站封闭, 1:车道管控, 4:收费站预警, 5:求助救援]")
	private String key;
}
