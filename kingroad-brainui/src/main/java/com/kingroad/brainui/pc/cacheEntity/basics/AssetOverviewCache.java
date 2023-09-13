package com.kingroad.brainui.pc.cacheEntity.basics;

import com.kingroad.brainui.pc.cacheEntity.basics.inside.SubUnitDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author zzj
 * @className AssetOverviewCache
 * @description 资产信息
 * @date 2023/9/13 10:14
 **/
@Data
@ApiModel("资产信息")
@RedisCacheData("CACHE_ASSET_VIEW")
public class AssetOverviewCache {

    @ApiModelProperty("机构编码")
    @RedisCacheField(value = "orgCode")
    private String orgCode;

    @ApiModelProperty("机构名称")
    @RedisCacheField(value = "orgName")
    private String orgName;

    @ApiModelProperty("总金额")
    @RedisCacheField(value = "totalSum")
    private BigDecimal totalSum;

    @ApiModelProperty("总数量")
    @RedisCacheField(value = "totalNum")
    private Integer totalNum;

    @ApiModelProperty("直属下级单位的信息")
    @RedisCacheField(value = "list", type = RedisCacheFieldTypeEnum.LIST)
    private List<SubUnitDto> list;

}
