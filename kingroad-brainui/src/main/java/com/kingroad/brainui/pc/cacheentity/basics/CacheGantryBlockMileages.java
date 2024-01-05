package com.kingroad.brainui.pc.cacheentity.basics;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "车辆平均区间车速公里数")
@RedisCacheData("CACHE_GANTRY_BLOCK_MILEAGES")
public class CacheGantryBlockMileages {

    @ApiModelProperty("0~15km/h里程数（km）")
    @RedisCacheField("block_state_one")
    private String blockStateOne;

    @ApiModelProperty("15~30km/h里程数（km）")
    @RedisCacheField("block_state_two")
    private String blockStateTwo;

    @ApiModelProperty("30~50km/h里程数（km）")
    @RedisCacheField("block_state_three")
    private String blockStateThree;

    @ApiModelProperty("50+km/h里程数（km）")
    @RedisCacheField("block_state_four")
    private String blockStateFour;
}
