package com.kingroad.brainui.pc.trafficIncident.dto;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author yf
 * @date 2022/3/31
 **/
@ApiModel("交通事件")
@Data
public class TrafficIncidentListDto {

    @ApiModelProperty("报警事件ID")
    private String alarmId;

    @ApiModelProperty("报警时间")
    private String alarmTime;

    @ApiModelProperty("报警类型 0:救援车 1:拥堵事件 2:违停事件 3:撞车事件 4:逆行事件 5:抛洒物事件 6:行人事件 7:烟火事件 8:塌方事件 9:违规变道 10:超速事件 11:低速事件 12:禁区占用 13:事件结束 14:事故事件")
    private String alarmType;
//
//    @ApiModelProperty("事件等级编码 1:轻度 2:中度 3:严重")
//    private String alarmLevel;
//
    @ApiModelProperty("报警事件描述")
    private String alarmDescription;
//
//    @ApiModelProperty("事件相关车牌")
//    private String alarmLicensePlate;
//
//    @ApiModelProperty("报警车道")
//    private String alarmLane;
//
//    @ApiModelProperty("上下行 1:上行 2:下行 3:双向")
//    private String direction;

    @ApiModelProperty("经度")
    private String longitude;

    @ApiModelProperty("纬度")
    private String latitude;

    @ApiModelProperty("角度")
    private String angle;

    @ApiModelProperty("状态(0:未工作,1:工作中)")
    private String status;
}
