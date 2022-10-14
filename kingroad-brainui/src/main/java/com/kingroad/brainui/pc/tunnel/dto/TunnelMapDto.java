package com.kingroad.brainui.pc.tunnel.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel("隧道地图展示实体")
public class TunnelMapDto {

    @ApiModelProperty("报警数")
    private Integer alarmTotal;

    @ApiModelProperty("隧道列表")
    List<CacheTunnel> tunnelList;
}
