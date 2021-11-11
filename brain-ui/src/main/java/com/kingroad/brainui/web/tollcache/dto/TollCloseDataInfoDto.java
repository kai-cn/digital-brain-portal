package com.kingroad.brainui.web.tollcache.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data

@ApiModel(description = "收费站车道关闭数据统计信息")
public class TollCloseDataInfoDto {

	@ApiModelProperty("关闭收费站总个数")
	private Integer tollCloseNum;
	
	@ApiModelProperty("关闭车道总个数")
	private Integer laneCloseNum;
}
