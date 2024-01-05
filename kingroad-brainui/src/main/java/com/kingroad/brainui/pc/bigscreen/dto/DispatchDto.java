package com.kingroad.brainui.pc.bigscreen.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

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

    @ApiModelProperty("经度")
    private String longitude;

    @ApiModelProperty("维度")
    private String latitude;

    @ApiModelProperty("角度")
    private String angle;

    @ApiModelProperty("救援工单号")
    private String rescueNo;

}
