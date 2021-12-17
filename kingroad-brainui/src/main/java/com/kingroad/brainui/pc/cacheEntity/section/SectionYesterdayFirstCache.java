package com.kingroad.brainui.pc.cacheEntity.section;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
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

    /**固定的键*/
    /**流量*/
    private Dto flow;
    /**收费*/
    private Dto fee;
    /**事故*/
    private Dto accident;

    class Dto {
        @ApiModelProperty("总数")
        @RedisCacheField("total")
        private String total;

        @ApiModelProperty("第一的数量")
        @RedisCacheField("firstNum")
        private String firstNum;

        @ApiModelProperty("收费站编码")
        @RedisCacheField("sectionCode")
        private String sectionCode;

        @ApiModelProperty("收费站名称")
        @RedisCacheField("sectionName")
        private String sectionName;
    }
}
