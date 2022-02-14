package com.kingroad.brainui.web.locationPlatform.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Map;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/11/25 15:54
 * @version: 1.0
 */
@Data
@ApiModel(description = "视频流dto")
public class WsDto {

    @ApiModelProperty("设备id")
    private String id;

    @ApiModelProperty("视频流协议[1:ws, 2:hls]")
    private String protocol;

    @ApiModelProperty("车牌号")
    private String carNo;

    @ApiModelProperty("流地址")
    private String url;

    @ApiModelProperty("接收通道编码")
    private String receiveChannelNo;

    @ApiModelProperty("返回通道编码")
    private Map resultChannelNo;
}
