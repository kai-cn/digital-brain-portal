package com.kingroad.brainui.pc.bigScreen.domain;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.persistence.Table;

/**
 * VIEW实体类
 * @author xxx
 * @date 2023年08月02日
 * @version 迪越代码生成器-Java基础模板3.0
 */
@Data
@EqualsAndHashCode(callSuper = false)
@ApiModel(description = "应急资源视图")
public class VBasicData {
	
	@ApiModelProperty("id")
	private String id;
	
	@ApiModelProperty("编码")
	private String code;
	
	@ApiModelProperty("名称")
	private String name;
	
	@ApiModelProperty("经度")
	private String longitude;
	
	@ApiModelProperty("纬度")
	private String latitude;
	
	@ApiModelProperty("类型-1收费站、2养护站、3救援驻点、4维护组、5监控视频、6视频电话、7救援车辆")
	private String type;

	@ApiModelProperty("在线状态：1在线")
	private String onlineStatus;

	@ApiModelProperty("距离km")
	private Double distance;
}
