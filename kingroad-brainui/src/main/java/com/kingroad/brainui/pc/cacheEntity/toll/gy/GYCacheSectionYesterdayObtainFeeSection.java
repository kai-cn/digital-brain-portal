package com.kingroad.brainui.pc.cacheEntity.toll.gy;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author yangfu
 * @date 2022/4/26 10:17
 **/
@Data
@ApiModel(description = "赣粤各路段昨日实得收费")
@RedisCacheData("CACHE_SECTION_YESTERDAY_OBTAIN_FEE_SECTION")
public class GYCacheSectionYesterdayObtainFeeSection {

    @ApiModelProperty("路段编码")
    @RedisCacheField("sectionCode")
    private String sectionCode;

    @ApiModelProperty("路段名称")
    @RedisCacheField(value = "sectionName")
    private String sectionName;

    @ApiModelProperty("昨日实得收费（万元）")
    @RedisCacheField(value = "yesterdayObtainFee")
    private String yesterdayObtainFee;

    @ApiModelProperty("收费排名")
    @RedisCacheField(value = "rank")
    private String rank;

    @ApiModelProperty("展示排序")
    private String orgSort;
}
