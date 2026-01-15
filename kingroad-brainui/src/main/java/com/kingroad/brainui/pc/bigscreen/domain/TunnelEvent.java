package com.kingroad.brainui.pc.bigscreen.domain;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.persistence.Id;
import javax.persistence.Transient;
import java.util.Date;
import java.util.List;

/**
 * HikUnit Description
 *
 * @author Alec
 * @date 2023-09-19 11:07
 */
@Data
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
@ApiModel(description = "隧道事件")
public class TunnelEvent {

    @Id
    @ExcelIgnore
    @ApiModelProperty("id")
    private String id;

    @ExcelProperty("所属管理中心")
    @ApiModelProperty("所属管理中心")
    private String orgName;

    @ExcelProperty("所属高速")
    @ApiModelProperty("所属高速")
    private String roadName;

    @ExcelIgnore
    @ApiModelProperty("隧道编码")
    private String tunnelCode;

    @ExcelProperty("隧道名称")
    @ApiModelProperty("隧道名称")
    private String tunnelName;

    @ExcelProperty("方向")
    @ApiModelProperty("上下行")
    private String directionName;

    @ExcelProperty("桩号")
    @ApiModelProperty("桩号")
    private String location;

    @ExcelIgnore
    @ApiModelProperty("事件类型")
    private String eventType;

    @ExcelProperty("事件类型")
    @ApiModelProperty("事件类型名称")
    private String eventTypeName;

    @ExcelProperty("发生时间")
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
    @ApiModelProperty("发生时间")
    private Date changeTime;

    @ExcelProperty("更新时间")
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
    @ApiModelProperty("更新时间")
    private Date syncTime;

    @ExcelIgnore
    @ApiModelProperty("视频流")
    private String streamUrl;

    @ExcelProperty("事件图片")
    @ApiModelProperty("图片地址")
    private String eventImg;

    @ExcelProperty("事件视频")
    @ApiModelProperty("视频地址")
    private String eventVideo;

    @Transient
    @ExcelIgnore
    private Date startDate;

    @Transient
    @ExcelIgnore
    private Date endDate;

    /**
     * 高速交警权限
     */
    @Transient
    @ExcelIgnore
    private List<String> idList;

    public TunnelEvent() {
    }

    public TunnelEvent(String id, String tunnelCode, String tunnelName, String orgName, String roadName,
                       String directionName, String location, String eventType, String eventTypeName,
                       Date syncTime, Date changeTime, String streamUrl, String eventImg, String eventVideo) {
        this.id = id;
        this.tunnelCode = tunnelCode;
        this.tunnelName = tunnelName;
        this.orgName = orgName;
        this.roadName = roadName;
        this.directionName = directionName;
        this.location = location;
        this.eventType = eventType;
        this.eventTypeName = eventTypeName;
        this.syncTime = syncTime;
        this.changeTime = changeTime;
        this.streamUrl = streamUrl;
        this.eventImg = eventImg;
        this.eventVideo = eventVideo;
     }


}
