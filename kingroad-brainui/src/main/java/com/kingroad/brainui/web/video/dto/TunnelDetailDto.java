package com.kingroad.brainui.web.video.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author jiaokunpeng
 */
@Data
@ApiModel(description = "隧道详情信息")
public class TunnelDetailDto {
	
	@ApiModelProperty("隧道类型/长度分类[1:特长隧道>3000米,2:长隧道>=1000米,3:中隧道>250米,4:短隧道<=250米]")
	private String lenType;

	@ApiModelProperty("隧道长度[米]")
	private String len;

	@ApiModelProperty("所属路段")
	private String sectionName;

	@ApiModelProperty("中心桩号")
	private String pileNo;

	@ApiModelProperty("起始桩号")
	private String startPileNo;

	@ApiModelProperty("终止桩号")
	private String endPileNo;

	@ApiModelProperty("评定等级[1:一类,2:二类,3:三类,4:四类,5:五类,为空未检测]")
	private String level;

	@ApiModelProperty("评定时间[yyyy-MM-dd]")
	private String levelDate;

}
