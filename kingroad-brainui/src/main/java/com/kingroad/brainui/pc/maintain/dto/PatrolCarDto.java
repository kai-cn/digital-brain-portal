package com.kingroad.brainui.pc.maintain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "巡查车辆")
public class PatrolCarDto {

    @ApiModelProperty("车牌号")
    private String carNo;

    @ApiModelProperty("机构名称")
    private String orgName;

    @ApiModelProperty("机构编码")
    private String orgCode;

    @ApiModelProperty("经度")
    private String longitude;

    @ApiModelProperty("纬度")
    private String latitude;

    @ApiModelProperty("角度")
    private String angle;

    @ApiModelProperty("状态   0:未工作,1:工作中")
    private String status;

    @ApiModelProperty("路段名称")
    private String sectionName;

    @ApiModelProperty("路段编号")
    private String sectionCode;

    @ApiModelProperty("巡查车辆")
    private String patrolCar;

    @ApiModelProperty("巡查人员")
    private String usersNames;

    @ApiModelProperty("巡查开始时间")
    private String startTime;

    @ApiModelProperty("巡查路段")
    private String tenderName;
}
