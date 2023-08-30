package com.kingroad.brainui.pc.cacheEntity.basics;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * @author zzj
 * @className RoadDamageClaimCache
 * @description 路损理赔情况
 * @date 2023/8/30 16:22
 **/
@ApiModel("路损理赔情况")
@RedisCacheData("CACHE_RAOD_DAMAGE_CLIAM")
@Getter
@Setter
public class RoadDamageClaimCache {

    @ApiModelProperty("发生案件总数")
    @RedisCacheField("caseNum")
    private Integer caseNum;

    @ApiModelProperty("结案率")
    @RedisCacheField("settleCaseRate")
    private BigDecimal settleCaseRate;

    @ApiModelProperty("办结案件数量")
    @RedisCacheField("concludeCaseNum")
    private Integer concludeCaseNum;

    @ApiModelProperty("未赔案件数量")
    @RedisCacheField("unclaimedCaseNum")
    private Integer unclaimedCaseNum;

    @ApiModelProperty("逃逸案件数量")
    @RedisCacheField("escapeCaseNum")
    private Integer escapeCaseNum;

    @ApiModelProperty("损失金额")
    @RedisCacheField("loseAmoutSum")
    private BigDecimal loseAmoutSum;

    @ApiModelProperty("赔偿率")
    @RedisCacheField("reparationRate")
    private BigDecimal reparationRate;

    @ApiModelProperty("追回金额")
    @RedisCacheField("recoveryAmount")
    private BigDecimal recoveryAmount;

    @ApiModelProperty("未赔金额")
    @RedisCacheField("unclaimedAmount")
    private BigDecimal unclaimedAmount;

    @ApiModelProperty("逃逸损失金额")
    @RedisCacheField("escapeAmount")
    private BigDecimal escapeAmount;

}
