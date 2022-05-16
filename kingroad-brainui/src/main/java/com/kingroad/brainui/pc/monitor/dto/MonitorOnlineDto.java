package com.kingroad.brainui.pc.monitor.dto;

import com.kingroad.brainui.pc.cacheEntity.basics.inside.MonitorStatisticDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author yangfu
 * @date 2022/4/12 15:30
 **/
@Data
@ApiModel("监控在线率")
public class MonitorOnlineDto {

    @ApiModelProperty("主线")
    private MonitorStatisticDto laneMonitor;

    @ApiModelProperty("收费站")
    private MonitorStatisticDto tollMonitor;

    @ApiModelProperty("服务区")
    private MonitorStatisticDto serviceMonitor;

    @ApiModelProperty("隧道")
    private MonitorStatisticDto tunnelMonitor;
}
