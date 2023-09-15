package com.kingroad.brainui.pc.cacheEntity.basics;

import com.kingroad.brainui.pc.cacheEntity.basics.inside.AssetCategoryDto;
import com.kingroad.brainui.pc.cacheEntity.basics.inside.AssetTypeDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author zzj
 * @className DigitalAssetInfoCache
 * @description
 * @date 2023/9/15 11:32
 **/
@Data
@ApiModel("资产类别统计")
@RedisCacheData("CACHE_DIGITAL_ASSET_VIEW")
public class DigitalAssetInfoCache {

    @ApiModelProperty("数据总量")
    @RedisCacheField(value = "dataTotal")
    private Long dataTotal;

    @ApiModelProperty("数据条数")
    @RedisCacheField(value = "dataNum")
    private Long dataNum;

    @ApiModelProperty("数据表数")
    @RedisCacheField(value = "dataTable")
    private Long dataTable;

    @ApiModelProperty("当日新增总量")
    @RedisCacheField(value = "todayAdd")
    private Long todayAdd;

    @ApiModelProperty("本月增长")
    @RedisCacheField(value = "monthAdd")
    private Long monthAdd;

    @ApiModelProperty("资产类别信息")
    @RedisCacheField(value = "list", type = RedisCacheFieldTypeEnum.LIST)
    private List<AssetCategoryDto> list;

}
