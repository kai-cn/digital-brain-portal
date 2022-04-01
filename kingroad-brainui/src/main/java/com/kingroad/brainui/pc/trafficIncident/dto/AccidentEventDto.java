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

    @ApiModelProperty("报警电话")
    private String callHelpPhone;

    @ApiModelProperty("信息来源")
    private String source;

    @ApiModelProperty("救援类型（事故/故障）")
    private String typename;

    @ApiModelProperty("所在位置")
    private String location;

    @ApiModelProperty("桩号")
    private String miles;

    @ApiModelProperty("经度")
    private String longitude;

    @ApiModelProperty("维度")
    private String latitude;

    @ApiModelProperty("状态(0:未工作,1:工作中)")
    private String status;

    @ApiModelProperty("所属管理中心编码")
    private String compCode;

    @ApiModelProperty("所属管理中心名称")
    private String compName;

    @ApiModelProperty("车道")
    private RoadlaneDto roadlane;

    @ApiModelProperty("救援")
    private List<DispatchDto> dispath;



}
