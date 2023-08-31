package com.kingroad.brainui.pc.cacheEntity.basics;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author zzj
 * @className RoadDamageClaimCache
 * @description 路损理赔情况
 * @date 2023/8/30 16:22
 **/
@ApiModel("路损理赔情况")
@Data
public class RoadDamageClaimCache {

    @ApiModelProperty("发生案件总数")
    @RedisCacheField("caseNum")
    private String caseNum;

    @ApiModelProperty("结案率")
    @RedisCacheField("settleCaseRate")
    private String settleCaseRate;

    @ApiModelProperty("办结案件数量")
    @RedisCacheField("concludeCaseNum")
    private String concludeCaseNum;

    @ApiModelProperty("未赔案件数量")
    @RedisCacheField("unclaimedCaseNum")
    private String unclaimedCaseNum;

    @ApiModelProperty("逃逸案件数量")
    @RedisCacheField("escapeCaseNum")
    private String escapeCaseNum;

    @ApiModelProperty("损失金额")
    @RedisCacheField("loseAmoutSum")
    private String loseAmoutSum;

    @ApiModelProperty("赔偿率")
    @RedisCacheField("reparationRate")
    private String reparationRate;

    @ApiModelProperty("追回金额")
    @RedisCacheField("recoveryAmount")
    private String recoveryAmount;

    @ApiModelProperty("未赔金额")
    @RedisCacheField("unclaimedAmount")
    private String unclaimedAmount;

    @ApiModelProperty("逃逸损失金额")
    @RedisCacheField("escapeAmount")
    private String escapeAmount;

}
