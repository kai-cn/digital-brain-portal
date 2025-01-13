package com.kingroad.brainui.web.crosscache.dto;

import com.alibaba.fastjson.JSONObject;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "卡口详细信息")
public class CrossDetailInfoDto  {

	@ApiModelProperty("类型[1:门架, 3:服务区, 5: 隧道], 默认:门架")
	private String type;
	
	@ApiModelProperty("编码")
	private String code;
	
	@ApiModelProperty("国编")
	private String gcode;
	
	@ApiModelProperty("管理中心名称")
	private String orgName;
	
	@ApiModelProperty("名称")
	private String name;

	@ApiModelProperty("serviceCode")
	private String serviceCode;
	
	@ApiModelProperty("服务区详情")
	private ServiceAreaCrossDetailInfoDto serviceDetailInfo;
	
	@ApiModelProperty("隧道详情")
	private TunnelCrossDetailInfoDto tunnelDetailInfo;

	@ApiModelProperty("联系人")
	private String contact;

	@ApiModelProperty("加油站联系人")
	private String gasContact;

	@ApiModelProperty("所属组织")
	private String company;

	@ApiModelProperty("所属组织")
	private String parentCompany;

	@ApiModelProperty("收费站扩展信息")
	private ServiceExpandDto serviceExpand;

	@ApiModelProperty("收费站车流信息")
	private JSONObject serviceFlow;
}
