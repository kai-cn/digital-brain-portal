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
@ApiModel("救援信息")
public class DispatchDto {

    @ApiModelProperty("调度资源")
    private String ointName;

    @ApiModelProperty("救援队伍")
    private String eamName;

    @ApiModelProperty("救援车辆")
    private String isPatchVehicleName;

    @ApiModelProperty("救援人员")
    private String isPatchMemberNames;

    @ApiModelProperty("求援车辆类型")
    private String ehicleType;

    @ApiModelProperty("派单时间")
    private String reated;

    @ApiModelProperty("救援节点")
    private List<RackDto> rack;

}
