package com.kingroad.brainui.pc.cacheEntity.business;

import com.kingroad.brainui.pc.cacheEntity.business.inside.MainClassDto;
import com.kingroad.brainui.pc.cacheEntity.business.inside.MainOrgCoverages;
import com.kingroad.brainui.pc.cacheEntity.business.inside.MainRoadDto;
import com.kingroad.brainui.pc.cacheEntity.business.inside.MainStatisticsDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@ApiModel(description = "养护数据统计")
@AllArgsConstructor
@NoArgsConstructor
@RedisCacheData("CACHE_MAINTAIN")
public class CacheMaintain {

    @ApiModelProperty("统计")
    @RedisCacheField(value = "statistics", type = RedisCacheFieldTypeEnum.OBJECT)
    private MainStatisticsDto statistics;

    @ApiModelProperty("管理中心巡查覆盖率")
    @RedisCacheField(value = "orgCoverages", type = RedisCacheFieldTypeEnum.LIST)
    private List<MainOrgCoverages> orgCoverages;

    @ApiModelProperty("路面")
    @RedisCacheField(value = "road", type = RedisCacheFieldTypeEnum.OBJECT)
    private MainRoadDto road;

    @ApiModelProperty("桥梁")
    @RedisCacheField(value = "bridge", type = RedisCacheFieldTypeEnum.OBJECT)
    private MainClassDto bridge;

    @ApiModelProperty("隧道")
    @RedisCacheField(value = "tunnel", type = RedisCacheFieldTypeEnum.OBJECT)
    private MainClassDto tunnel;



}
