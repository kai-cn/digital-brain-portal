package com.kingroad.brainui.web.video.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotEmpty;

/**
 * 云台控制参数
 *
 * @author Alec
 */
@Data
@ApiModel(description = "云台控制参数")
public class VideoPtzsDto {
	@NotEmpty
	@ApiModelProperty(value = "监控id", required = true)
	private String cameraIndexCode;

	@NotEmpty
	@ApiModelProperty(value = "操作[0:开始, 1:停止]", required = true)
	private String action;
	
	@ApiModelProperty("命令[LEFT:左转, RIGHT:右转, UP:上转, DOWN:下转, LEFT_UP:左上, LEFT_DOWN:左下, " +
			"RIGHT_UP:右上, RIGHT_DOWN:右下, ZOOM_IN:焦距变大, ZOOM_OUT:焦距变小, GOTO_PRESET:到预置点]")
	private String command;

	@ApiModelProperty("云台速度，取值范围为1-100，默认50")
	private Integer speed;

	@ApiModelProperty("预置点编号，可通过查询预置点信息接口获取整数，通常在300以内")
	private Integer presetIndex;
}
