package com.kingroad.brainui.pc.tunnel.dto;

import com.kingroad.brainui.pc.tunnel.dto.inside.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel("动环设备信息实体类")
public class DynamicLoopDeviceDto {

    @ApiModelProperty("温湿度设备")
    private List<HumitureDto> humitureDtos;

    @ApiModelProperty("除湿机设备")
    private List<ArefactionDto> arefactionDtos;

    @ApiModelProperty("风机设备")
    private FanDto fanDto;

    @ApiModelProperty("消防漏水设备")
    private FireControlDto fireControlDto;

    @ApiModelProperty("UPS设备")
    private UPS ups;

    @ApiModelProperty("EPS设备")
    private EPS eps;

    @ApiModelProperty("配电设备")
    private DistributionDto distributionDto;
}
