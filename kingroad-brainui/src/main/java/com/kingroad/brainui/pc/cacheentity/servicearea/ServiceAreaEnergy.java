package com.kingroad.brainui.pc.cacheentity.servicearea;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 服务区能源
 * @author yf
 * @date 2021/12/15
 */
@Data
@ApiModel(description = "服务区能源")
@RedisCacheData(value = "CACHE_SERVICE_ENERGY")
public class ServiceAreaEnergy {

    @ApiModelProperty("充电桩数量")
    @RedisCacheField(value = "chargPileNum")
    private Integer chargPileNum;

    @ApiModelProperty("加油机数量")
    @RedisCacheField(value = "tankNum")
    private Integer tankNum;

    @ApiModelProperty("充电量")
    @RedisCacheField(value = "chargPileAmount")
    private BigDecimal chargPileAmount;

    @ApiModelProperty("加油量")
    @RedisCacheField(value = "tankAmount")
    private BigDecimal tankAmount;

    public ServiceAreaEnergy() {
        this.chargPileNum = 0;
        this.tankNum = 0;
        this.chargPileAmount = new BigDecimal("0.00");
        this.tankAmount = new BigDecimal("0.00");
    }
}
