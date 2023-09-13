package com.kingroad.brainui.pc.cacheEntity.basics.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author zzj
 * @className AssetTypeDto
 * @description 资产类别
 * @date 2023/9/13 10:41
 **/
@Data
@ApiModel("资产类别")
public class AssetTypeDto {

    @ApiModelProperty("资产类别名称")
    @RedisCacheField(value = "typeName")
    private String typeName;

    @ApiModelProperty("总金额")
    @RedisCacheField(value = "totalSum")
    private BigDecimal totalSum;

    @ApiModelProperty("总数量")
    @RedisCacheField(value = "totalNum")
    private Integer totalNum;

    @ApiModelProperty("百分比")
    @RedisCacheField(value = "percent")
    private BigDecimal percent;

}
