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
@RedisCacheData("SECTION_YESTERDAY_FIRST_FLOW_CACHE")
public class SectionYesterdayFirstFlowCache {

    @ApiModelProperty("总数")
    @RedisCacheField("total")
    private String total;

    @ApiModelProperty("第一的数量")
    @RedisCacheField("firstNum")
    private String firstNum;

    @ApiModelProperty("路段编码")
    @RedisCacheField("sectionCode")
    private String sectionCode;

    @ApiModelProperty("路段名称")
    @RedisCacheField("sectionName")
    private String sectionName;
}
