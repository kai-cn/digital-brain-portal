package com.kingroad.brainui.pc.bigScreen.dto;

import com.kingroad.brainui.pc.trafficIncident.dto.LaneDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author yf
 * @date 2022/4/1
 **/
@Data
@ApiModel("事故详情数据")
public class AccidentEventWithVehicleDetailDto {
    @ApiModelProperty("被救援人电话")
    private String callhelpphone;

    @ApiModelProperty("被救援人姓名")
    private String callhelpname;

    @ApiModelProperty("救援录音")
    private String rescueSoundUrl;

    @ApiModelProperty("报警时间")
    private String alarmtime;

    @ApiModelProperty("救援工单号")
    private String rescueNo;

    @ApiModelProperty("路线编码")
    private String roadCode;

    @ApiModelProperty("路线名称")
    private String roadName;

    @ApiModelProperty("救援类型（事故/故障）")
    private String typename;

    @ApiModelProperty("救援类型（1事故/2故障）")
    private String typeCode;

    @ApiModelProperty("站点")
    private String station;

    @ApiModelProperty("桩号")
    private String miles;

    @ApiModelProperty("经度")
    private String longitude;

    @ApiModelProperty("维度")
    private String latitude;

    @ApiModelProperty("状态(0:未工作,1:工作中)")
    private String status;

    @ApiModelProperty("车道信息")
    private List<LaneDto> lane;

    @ApiModelProperty("救援车辆")
    private List<DispatchDetailDto> dispath;

    @ApiModelProperty("历史轨迹")
    private List<String> historyTrack;

    @ApiModelProperty("规划轨迹")
    private List<String> planTrack;
}
