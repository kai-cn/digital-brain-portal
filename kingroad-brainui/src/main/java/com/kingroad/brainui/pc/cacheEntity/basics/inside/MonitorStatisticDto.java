package com.kingroad.brainui.pc.cacheEntity.basics.inside;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author yangfu
 * @date 2022/4/12 15:21
 **/
@Data
@ApiModel("监控统计")
public class MonitorStatisticDto {

    @ApiModelProperty("总数")
    private Integer total;

    @ApiModelProperty("在线数")
    private Integer online;
}
