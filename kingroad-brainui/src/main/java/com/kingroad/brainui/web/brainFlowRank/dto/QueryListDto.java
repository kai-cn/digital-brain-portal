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
@ApiModel(description = "流量列表请求参数")
public class QueryListDto {

	@ApiModelProperty("机构编码[不传返回所有]")
	private String orgCode;

	@ApiModelProperty("路段编码[不传返回所有,多个以逗号隔开]")
	private String sectionCode;

	@ApiModelProperty("路段类型[1为收费路段（默认），2为养护路段（原排名），3为管理中心]")
	private String sectionType;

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
	@ApiModelProperty(value = "[0总流量,1客车流量,2货车流量]", required = true)
	private String type;

	@NotEmpty
	@ApiModelProperty(value = "限制time的格式[0:年月日,1:年月,2:年,3:期间年月日-年月日]", required = true)
	private String timeType;

	@NotNull
	@ApiModelProperty(value = "查询日期[yyyyMMdd]|[yyyyMMdd-yyyyMMdd]", required = true)
	private String time;

	@NotEmpty
	@ApiModelProperty(value = "排序[asc:升序,desc:降序]", required = true)
	private String order;

	@NotEmpty
	@ApiModelProperty(value = "流量名称[1:路段,2:省界,3:收费站,4:服务区,5:实得收费]", required = true)
	private String flowName;

	@ApiModelProperty("断面流量类型[1为最大断面流量(默认)，2为所辖收费站总流量]")
	private String flowType;

	@ApiModelProperty("管理中心名称")
	private String orgName;

	@ApiModelProperty("查询名称")
	private String name;
}
