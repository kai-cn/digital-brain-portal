package com.kingroad.brainui.pc.tunnel.dto;

import com.kingroad.brainui.pc.tunnel.dto.inside.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel("动环设备信息实体类")
public class DynamicLoopDeviceDto {

    @ApiModelProperty("配电房名称")
    private String name;

    @ApiModelProperty("配电房状态  0:无报警  1:报警")
    private String state;

    @ApiModelProperty("报警时间")
    private String alarmDate;

    @ApiModelProperty("左上房间实体")
    private List<RoomDetail> roomList;

    @ApiModelProperty("风机设备")
    private FanDto fan;

    @ApiModelProperty("消防漏水设备")
    private FireControlDto fireControl;

    @ApiModelProperty("UPS设备")
    private UPS ups;

    @ApiModelProperty("EPS设备")
    private EPS eps;

    @ApiModelProperty("配电设备")
    private DistributionDto distribution;
}
