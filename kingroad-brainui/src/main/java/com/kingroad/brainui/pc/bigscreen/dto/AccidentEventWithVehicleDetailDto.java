package com.kingroad.brainui.pc.bigscreen.dto;

import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.pc.trafficIncident.dto.LaneDto;
import com.kingroad.brainui.pc.trafficIncident.dto.RoadlaneDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;
import java.util.Map;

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

    @ApiModelProperty("被救援人车牌")
    private String callhelplicence;

    @ApiModelProperty("救援录音")
    private String rescueSoundUrl;

    @ApiModelProperty("车载监控,默认通道4个——0车前、1车后、2车内、3车顶")
    private List<String> videoUrl;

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

    @ApiModelProperty("救援位置")
    private String location;

    @ApiModelProperty("经度")
    private String longitude;

    @ApiModelProperty("维度")
    private String latitude;

    @ApiModelProperty("状态(0:未工作,1:工作中)")
    private String status;

    @ApiModelProperty("到达现场时间")
    private String arriveTime;

    @ApiModelProperty("到达现场里程")
    private String arriveMile;

    @ApiModelProperty("数据来源")
    private String source;

    @ApiModelProperty("管理中心")
    private String compName;

    @ApiModelProperty("路段名称")
    private String sectionNameLw;

    @ApiModelProperty("上下行 1:上行 2:下行 3:双向")
    private String directionno;

    @ApiModelProperty("行驶方向")
    private String directionname;

    @ApiModelProperty("上报时间")
    private String created;

    @ApiModelProperty("是否接单")
    private String isAccept;

    @ApiModelProperty("工单状态")
    private String statusname;

    @ApiModelProperty("原始车道")
    private RoadlaneDto roadlane;

    @ApiModelProperty("车道信息")
    private List<LaneDto> lane;

    @ApiModelProperty("救援车辆")
    private List<DispatchDetailDto> dispath;

    @ApiModelProperty("历史轨迹")
    private List<Map<String, String>> historyTrack;

    @ApiModelProperty("规划轨迹")
    private List<Map<String, String>> planTrack;

    @ApiModelProperty("信息分中心")
    private JSONObject fzxJson;

    @ApiModelProperty("天气情况")
    private JSONObject weather;

    @ApiModelProperty("救援大队")
    private JSONObject ddJson;
}
