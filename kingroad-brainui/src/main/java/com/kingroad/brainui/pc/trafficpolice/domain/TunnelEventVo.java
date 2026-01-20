package com.kingroad.brainui.pc.trafficpolice.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * HikUnit Description
 *
 * @author Alec
 * @date 2023-09-19 11:07
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "隧道事件")
public class TunnelEventVo {

    @ApiModelProperty("id")
    private String id;

    @ApiModelProperty("所属管理中心")
    private String orgName;

    @ApiModelProperty("所属高速")
    @JsonProperty("sectionName")
    private String roadName;

    @ApiModelProperty("隧道编码")
    private String tunnelCode;

    @ApiModelProperty("隧道名称")
    private String tunnelName;

    @ApiModelProperty("上下行")
    private String directionName;

    @ApiModelProperty("桩号")
    @JsonProperty("pileNo")
    private String location;

    @ApiModelProperty("事件类型")
    private String eventType;

    @ApiModelProperty("事件类型名称")
    private String eventTypeName;

    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
    @JsonProperty("foundTime")
    @ApiModelProperty("发生时间")
    private Date changeTime;

    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
    @ApiModelProperty("更新时间")
    private Date syncTime;

    @ApiModelProperty("视频流")
    private String streamUrl;

    @ApiModelProperty("图片地址")
    @JsonProperty("eventImagePath")
    private String eventImg;

    @ApiModelProperty("视频地址")
    @JsonProperty("eventVideoPath")
    private String eventVideo;

    private String latitude;

    private String longitude;

    private String name;

}
