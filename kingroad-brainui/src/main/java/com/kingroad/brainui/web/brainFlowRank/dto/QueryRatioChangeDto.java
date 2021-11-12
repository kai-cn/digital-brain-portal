package com.kingroad.brainui.web.brainFlowRank.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.Date;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/10/21 15:56
 */
@Data
@ApiModel(description = "流量占比/变化趋势请求参数")
public class QueryRatioChangeDto {

	@ApiModelProperty("机构编码[不传返回所有]")
	private String orgCode;

	@ApiModelProperty("路段编码[不传返回所有,多个以逗号隔开]")
	private String sectionCode;

	@ApiModelProperty("省界门架编码[不传返回所有,多个以逗号隔开]")
	private String gantryCode;

	@ApiModelProperty("省界名称[不传返回所有,多个以逗号隔开]")
	private String boundaryName;

	@ApiModelProperty("收费站编码[不传返回所有,多个以逗号隔开]")
	private String tollCode;

	@ApiModelProperty("服务区业务唯一编号[不传返回所有,多个以逗号隔开]")
	private String idCard;

	@ApiModelProperty("服务区编码[不传返回所有,多个以逗号隔开]")
	private String serviceCode;

	@ApiModelProperty("方向/出入口[0:上行/入口,1:下行/出口,不传返回所有]")
	private String direction;

	@NotEmpty
	@ApiModelProperty(value = "限制time的格式[0:年月日,1:年月,2:年]", required = true)
	private String timeType;

	@NotNull
	@ApiModelProperty(value = "查询日期[yyyy-mm-dd]", required = true)
	private Date time;

	@NotEmpty
	@ApiModelProperty(value = "流量名称[1:路段,2:省界,3:收费站,4:服务区]", required = true)
	private String flowName;
}
