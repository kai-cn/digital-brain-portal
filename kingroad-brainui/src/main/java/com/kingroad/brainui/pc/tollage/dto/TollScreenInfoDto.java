package com.kingroad.brainui.pc.tollage.dto;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "收费站屏幕信息")
public class TollScreenInfoDto {


    @ApiModelProperty("经度")
    private String longitude;

    @ApiModelProperty("纬度")
    private String latitude;

    @ApiModelProperty("收费站编码")
    private String tollCode;

    @ApiModelProperty("收费站编码")
    private String tollCodeMerge;

    @ApiModelProperty("收费站编码")
    private String stateCodeMerge;

    @ApiModelProperty("收费站名称")
    private String tollName;

    @ApiModelProperty("关闭类型（00：出入口关闭，01：入口关闭；10：出口关闭；11：正常）")
    private String closeType;
    private String rampType;
    @ApiModelProperty("管制状态（0：未管制，1：管制）")
    private String gzType;

    @ApiModelProperty("拥堵状态 1:通畅；2：缓行；3：拥堵")
    private String ydType;

    @ApiModelProperty("管控状态 1:正常；2：0~30%;3:30%~60%;4:60%以上")
    private String gkType;

    @ApiModelProperty("收费站车流量排名")
    private String tollFlowRank;

    @ApiModelProperty("车流")
    private String flow;

    @ApiModelProperty("收费站昨日收费排名")
    private String tollFeeRank;

    @ApiModelProperty("是否是春运保障收费站：0：否；1：是")
    private String focusToll = "0";

    @ApiModelProperty("附近 - 距离")
    private String nearbyDistance;

    @ApiModelProperty("GIS坐标类型 [1:收费站 2:服务区 3:隧道 4:桥梁 5:门架]")
    private String GISType;

    @ApiModelProperty("管理中心名称")
    private String orgName;

    private String squareMonitorResource;
}
