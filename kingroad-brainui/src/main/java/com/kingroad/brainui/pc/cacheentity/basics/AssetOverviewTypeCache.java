package com.kingroad.brainui.pc.cacheentity.basics;

import com.kingroad.brainui.pc.cacheentity.basics.inside.AssetTypeDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author zzj
 * @className AssetOverviewTypeCache
 * @description 资产类别统计
 * @date 2023/9/13 10:38
 **/
@Data
@ApiModel("资产类别统计")
@RedisCacheData("CACHE_ASSET_VIEW_TYPE")
public class AssetOverviewTypeCache {

    @ApiModelProperty("机构编码")
    @RedisCacheField(value = "orgCode")
    private String orgCode;

    @ApiModelProperty("机构名称")
    @RedisCacheField(value = "orgName")
    private String orgName;

    @ApiModelProperty("资产类别信息")
    @RedisCacheField(value = "list", type = RedisCacheFieldTypeEnum.LIST)
    private List<AssetTypeDto> list;

}
