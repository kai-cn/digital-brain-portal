package com.kingroad.brainui.web.brainFlowRank.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotEmpty;

/**
 * @author jiaokunpeng
 * @date 2021-10-21
 */
@Data
@ApiModel(description = "流量列表返回参数")
public class ResultListDto {

	@ApiModelProperty("路段名称")
	private String sectionName;

	@ApiModelProperty("路段编码")
	private String sectionCode;

	@ApiModelProperty("机构名称")
	private String orgName;

	@ApiModelProperty("门架名称")
	private String gantryName;
	private String gantryCode;

	@ApiModelProperty("收费站名称")
	private String tollName;

	@ApiModelProperty("收费站编码")
	private String tollCode;

	@ApiModelProperty("服务区名称")
	private String serviceName;

	@ApiModelProperty("省界名称")
	private String boundaryName;

	@ApiModelProperty("经度")
	private String lon;

	@ApiModelProperty("纬度")
	private String lat;

	@NotEmpty
	@ApiModelProperty("流量|实的金额")
	private String flow;

	@ApiModelProperty("客车流量")
	private String carFlow;

	@ApiModelProperty("货车流量")
	private String truckFlow;

	@ApiModelProperty("客车金额")
	private String carFee;

	@ApiModelProperty("货车金额")
	private String truckFee;

	private Integer rank;
}
