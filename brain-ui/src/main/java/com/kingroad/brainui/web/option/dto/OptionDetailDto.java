package com.kingroad.brainui.web.option.dto;

import java.util.List;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import com.kingroad.brainui.web.video.dto.CameraResultDto;

@Data
@ApiModel("救援 / 排障详情数据")
public class OptionDetailDto {

	@ApiModelProperty("类型名称")
	private String typeName;
	
	@ApiModelProperty("工单号")
	private String code;
	
	@ApiModelProperty("选项栏类型[1:救援栏, 3:排障栏]")
	private String optionType;
	
	@ApiModelProperty("所属高速名称")
	private String roadName;
	
	@ApiModelProperty("桩号")
	private String pileNo;
	
	@ApiModelProperty("站点位置")
	private String direction;

	@ApiModelProperty("救援队伍名称")
	private String teamName;
	
	@ApiModelProperty("救援人员信息")
	private String dispatchmembernames;
	
	@ApiModelProperty("受理时间")
	private String accepttime;
	
	@ApiModelProperty("救援状态")
	private String statusname;
	
	@ApiModelProperty("管理中心名称")
	private String orgName;
	
	@ApiModelProperty("摄像头信息列表")
	private List<CameraResultDto> cameraList;
}
