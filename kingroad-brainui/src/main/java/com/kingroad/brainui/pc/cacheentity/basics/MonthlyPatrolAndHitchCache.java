package com.kingroad.brainui.pc.cacheentity.basics;

import com.kingroad.brainui.pc.cacheentity.basics.inside.HitchDto;
import com.kingroad.brainui.pc.cacheentity.basics.inside.PatrolDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

/**
 * @author zzj
 * @ClassName MonthlyPatrolAndHitchCache
 * @Description 日常管理
 * @Date 2023/8/15 15:18
 * @Version 1.0.0
 **/
@ApiModel("日常管理缓存实体")
@RedisCacheData("CACHE_ELECTROMECHANICAL_HITCH_PATROL")
@Getter
@Setter
public class MonthlyPatrolAndHitchCache {

    @ApiModelProperty("年度累计故障工单总数(个)")
    @RedisCacheField("hitchTotal")
    private Integer hitchTotal;

    @ApiModelProperty("年度累计巡检工单总数(个)")
    @RedisCacheField("patrolTotal")
    private Integer patrolTotal;

    @ApiModelProperty("故障报修")
    @RedisCacheField(value = "hitch", type = RedisCacheFieldTypeEnum.LIST)
    private List<HitchDto> hitch;

    @ApiModelProperty("养护巡检")
    @RedisCacheField(value = "patrol", type = RedisCacheFieldTypeEnum.LIST)
    private List<PatrolDto> patrol;

}
