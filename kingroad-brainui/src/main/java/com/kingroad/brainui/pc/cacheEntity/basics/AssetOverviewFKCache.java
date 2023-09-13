package com.kingroad.brainui.pc.cacheEntity.basics;

import com.kingroad.brainui.pc.cacheEntity.basics.inside.FKTypeDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author zzj
 * @className AssetOverviewFKCache
 * @description 分控统计
 * @date 2023/9/13 10:29
 **/
@Data
@ApiModel("分控统计")
@RedisCacheData("CACHE_ASSET_VIEW_FK")
public class AssetOverviewFKCache {

    @ApiModelProperty("机构编码")
    @RedisCacheField(value = "orgCode")
    private String orgCode;

    @ApiModelProperty("机构名称")
    @RedisCacheField(value = "orgName")
    private String orgName;

    @ApiModelProperty("分控类型")
    @RedisCacheField(value = "list", type = RedisCacheFieldTypeEnum.LIST)
    private List<FKTypeDto> list;

}
