package com.kingroad.brainui.pc.cacheEntity.toll;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(description = "各管理中心昨日实得收费")
@RedisCacheData("CACHE_MANAGE_YESTERDAY_OBTAIN_FEE")
public class CacheManageYesterdayObtainFee {

    @ApiModelProperty("管理中心编码")
    @RedisCacheField(value = "manageCode")
    private String manageCode;

    @ApiModelProperty("管理中心名称")
    @RedisCacheField(value = "manageName")
    private String manageName;

    @ApiModelProperty("昨日实得收费（万元）")
    @RedisCacheField(value = "yesterdayObtainFee")
    private String yesterdayObtainFee;

    @ApiModelProperty("收费排名")
    @RedisCacheField(value = "rank")
    private String rank;

    @ApiModelProperty("展示排序")
    private String orgSort;
}
