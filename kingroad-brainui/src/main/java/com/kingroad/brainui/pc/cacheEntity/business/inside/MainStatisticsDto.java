package com.kingroad.brainui.pc.cacheEntity.business.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "养护统计详情内部类")
public class MainStatisticsDto {

    @ApiModelProperty("当日巡查覆盖率")
    @RedisCacheField("patrolCoverage")
    private String patrolCoverage;

    @ApiModelProperty("昨日巡查覆盖率")
    @RedisCacheField("patrolZrCoverage")
    private String patrolZrCoverage;

    @ApiModelProperty("发现病害数")
    @RedisCacheField("discoverDisease")
    private String discoverDisease;

    @ApiModelProperty("日常维修")
    @RedisCacheField("dailyMaintain")
    private String dailyMaintain;

    @ApiModelProperty("巡查车辆数")
    @RedisCacheField("patrolCarNum")
    private String patrolCarNum;
}
