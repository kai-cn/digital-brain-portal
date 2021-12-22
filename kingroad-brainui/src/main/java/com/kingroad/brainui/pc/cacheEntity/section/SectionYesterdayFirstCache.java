package com.kingroad.brainui.pc.cacheEntity.section;

import com.kingroad.brainui.pc.cacheEntity.section.inside.FirstInsideDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/12/15 09:15
 */
@Data
@ApiModel(description = "路段昨日第一数据")
@RedisCacheData("SECTION_YESTERDAY_FIRST_CACHE")
public class SectionYesterdayFirstCache {

    @ApiModelProperty("流量")
    @RedisCacheField(value = "flow", type = RedisCacheFieldTypeEnum.OBJECT)
    private FirstInsideDto flow;

    @ApiModelProperty("收费")
    @RedisCacheField(value = "fee", type = RedisCacheFieldTypeEnum.OBJECT)
    private FirstInsideDto fee;

    @ApiModelProperty("事故")
    @RedisCacheField(value = "accident", type = RedisCacheFieldTypeEnum.OBJECT)
    private FirstInsideDto accident;

}
