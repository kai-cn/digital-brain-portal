package com.kingroad.brainui.pc.servicearea.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @author yf
 * @date 2021/12/17
 */
@Data
@ApiModel("弹窗视频接收参数类")
public class PopupCentreParam extends BaseRequestParam{

    @NotNull
    @ApiModelProperty(value = "方向，1：上行， 2：下行")
    private String direction;

    @NotNull
    @ApiModelProperty(value = "类型，1：外广场监控，2: 内广场监控 3：入口监控， 4：出口监控， ")
    private Integer type;
}
