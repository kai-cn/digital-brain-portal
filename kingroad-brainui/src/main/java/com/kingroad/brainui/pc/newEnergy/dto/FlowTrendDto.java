package com.kingroad.brainui.pc.newEnergy.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel("新能源车-流量走势")
public class FlowTrendDto {

    @ApiModelProperty("车流量(辆)")
    private List<String> flow;

    @ApiModelProperty("占比")
    private List<String> ratio;

    @ApiModelProperty("日期")
    private List<String> date;
}
