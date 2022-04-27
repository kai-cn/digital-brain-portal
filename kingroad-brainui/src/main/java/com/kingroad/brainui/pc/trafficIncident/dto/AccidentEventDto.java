package com.kingroad.brainui.pc.trafficIncident.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author yf
 * @date 2022/4/1
 **/
@Data
@ApiModel("事故数据")
public class AccidentEventDto {

    @ApiModelProperty("救援工单号")
    private String rescueNo;

    @ApiModelProperty("路线编码")
    private String roadCode;

    @ApiModelProperty("路线名称")
    private String roadName;

    @ApiModelProperty("上报时间")
    private String created;

    @ApiModelProperty("报警电话")
    private String callHelpPhone;

    @ApiModelProperty("信息来源")
    private String source;

    @ApiModelProperty("救援类型（事故/故障）")
    private String typename;

    @ApiModelProperty("站点")
    private String station;

    @ApiModelProperty("所在位置")
    private String location;

    @ApiModelProperty("桩号")
    private String miles;

    @ApiModelProperty("发布单位")
    private String nickName;

    @ApiModelProperty("经度")
    private String longitude;

    @ApiModelProperty("维度")
    private String latitude;

    @ApiModelProperty("救援队所在纬度")
    private String startLat;

    @ApiModelProperty("救援队所在经度")
    private String startLon;

    @ApiModelProperty("角度")
    private String angle;

    @ApiModelProperty("状态(0:未工作,1:工作中)")
    private String status;

    @ApiModelProperty("所属管理中心编码")
    private String compCode;

    @ApiModelProperty("所属管理中心名称")
    private String compName;

    @ApiModelProperty("车道")
    private RoadlaneDto roadlane;

    @ApiModelProperty("路网路段编码")
    private String sectionCodeLw;

    @ApiModelProperty("路网路段名称")
    private String sectionNameLw;

    @ApiModelProperty("救援")
    private List<DispatchDto> dispath;

    @ApiModelProperty("车道信息")
    private List<LaneDto> lane;

}
