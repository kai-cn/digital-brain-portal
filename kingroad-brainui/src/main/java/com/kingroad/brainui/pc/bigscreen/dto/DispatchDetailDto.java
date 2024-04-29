package com.kingroad.brainui.pc.bigscreen.dto;

import com.kingroad.brainui.pc.trafficIncident.dto.RackDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author yf
 * @date 2022/4/1
 **/
@Data
@ApiModel("救援信息")
public class DispatchDetailDto extends com.kingroad.brainui.pc.trafficIncident.dto.DispatchDto {

    @ApiModelProperty("经度")
    private String longitude;

    @ApiModelProperty("维度")
    private String latitude;

    @ApiModelProperty("角度")
    private String angle;

    @ApiModelProperty("接单时间")
    private String accepttime;

    @ApiModelProperty("驻点名称")
    private String pointname;

    @ApiModelProperty("救援人员电话")
    private String rescueManPhoneNo;

    @ApiModelProperty("救援人员历史救援数")
    private String rescueHistoryTaskCounts;

    @ApiModelProperty("救援人员评分")
    private String rescueEvaScore;

    @ApiModelProperty("救援工单号")
    private String rescueNo;

    @ApiModelProperty("派遣单状态")
    private String dispatchStatusname;

    @ApiModelProperty("救援队伍")
    private String teamname;

    @ApiModelProperty("队员名字")
    private String dispatchmembernames;

    @ApiModelProperty("救援车辆")
    private String dispatchvehiclename;

    @ApiModelProperty("派单时间")
    private String created;

    private String arrmile;

    @ApiModelProperty("求援车辆类型")
    private String vehicleType;

    @ApiModelProperty("救援状态")
    private String status;

    @ApiModelProperty("车辆是否装载设备：1是、0否")
    private String isFacility;

    @ApiModelProperty("救援节点")
    private List<RackDto> track;

    @ApiModelProperty(value = "队伍类型 (108888: 自建，188010: 社会)" )
    private String teamType;

    @ApiModelProperty(value = "救援大队")
    private String bigTeamName;

}
