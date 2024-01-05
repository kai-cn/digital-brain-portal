package com.kingroad.brainui.pc.cacheentity.basics.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author zzj
 * @className SubUnitDto
 * @description 直属下级单位
 * @date 2023/9/13 10:16
 **/
@Data
@ApiModel("直属下级单位")
public class SubUnitDto {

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

    @ApiModelProperty("百分比")
    @RedisCacheField(value = "percent")
    private BigDecimal percent;

}
