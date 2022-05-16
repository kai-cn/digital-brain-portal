package com.kingroad.brainui.pc.cacheEntity.basics;

import com.kingroad.brainui.pc.cacheEntity.basics.inside.MonitorStatisticDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author yangfu
 * @date 2022/4/12 15:20
 **/
@Data
@ApiModel("监控在线率")
@RedisCacheData("CACHE_MONITOR_ONLINE_STATISTIC")
public class MonitorOnlineCache {

    @ApiModelProperty("主线")
    @RedisCacheField(value = "laneMonitor", type = RedisCacheFieldTypeEnum.OBJECT)
    private MonitorStatisticDto laneMonitor;

    @ApiModelProperty("收费站")
    @RedisCacheField(value = "tollMonitor", type = RedisCacheFieldTypeEnum.OBJECT)
    private MonitorStatisticDto tollMonitor;

    @ApiModelProperty("服务区")
    @RedisCacheField(value = "serviceMonitor", type = RedisCacheFieldTypeEnum.OBJECT)
    private MonitorStatisticDto serviceMonitor;

    @ApiModelProperty("隧道")
    @RedisCacheField(value = "tunnelMonitor", type = RedisCacheFieldTypeEnum.OBJECT)
    private MonitorStatisticDto tunnelMonitor;
}
