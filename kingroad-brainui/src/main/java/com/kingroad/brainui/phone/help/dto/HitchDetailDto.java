package com.kingroad.brainui.phone.help.dto;

import java.util.List;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import com.kingroad.brainui.api.rescue.dto.TrackDto;

@Data
@ApiModel(description = "救援详情信息dto")
public class HitchDetailDto {

	@ApiModelProperty("订单编号")
	private String code;
	@ApiModelProperty("位置")
	private String location;
	@ApiModelProperty("时间")
	private String time;
	@ApiModelProperty("救援人员")
	private String member;
	@ApiModelProperty("救援车牌")
	private String carNum;
	@ApiModelProperty("进展")
	private List<TrackDto> tracks;
}
