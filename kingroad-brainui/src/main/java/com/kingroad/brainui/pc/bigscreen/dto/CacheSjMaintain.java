package com.kingroad.brainui.pc.bigscreen.dto;

import com.kingroad.brainui.pc.cacheentity.business.inside.MainClassDto;
import com.kingroad.brainui.pc.cacheentity.business.inside.MainOrgCoverages;
import com.kingroad.brainui.pc.cacheentity.business.inside.MainRoadDto;
import com.kingroad.brainui.pc.cacheentity.business.inside.MainStatisticsDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

/**
 * CacheSjMaintain Description
 *
 * @author Alec
 * @date 2024-06-24 9:28
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ApiModel(description = "养护数据统计")
@RedisCacheData("CACHE_SJZT_MAINTAIN")
public class CacheSjMaintain {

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
