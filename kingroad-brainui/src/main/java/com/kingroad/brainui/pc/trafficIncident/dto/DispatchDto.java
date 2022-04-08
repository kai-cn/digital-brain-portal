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


    @ApiModelProperty("队员名字")
    private String dispatchmembernames;

    @ApiModelProperty("救援车辆")
    private String dispatchvehiclename;

    @ApiModelProperty("派遣单状态")
    private String dispatchStatusname;

    @ApiModelProperty("救援队伍")
    private String teamname;

    @ApiModelProperty("派单时间")
    private String created;

    @ApiModelProperty("调度资源")
    private String pointname;

    @ApiModelProperty("求援车辆类型")
    private String vehicleType;

    @ApiModelProperty("救援状态")
    private String status;

    @ApiModelProperty("救援节点")
    private List<RackDto> track;

}
