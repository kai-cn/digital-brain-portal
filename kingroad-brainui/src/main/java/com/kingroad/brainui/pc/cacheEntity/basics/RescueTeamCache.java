package com.kingroad.brainui.pc.cacheEntity.basics;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@ApiModel(description = "救援大队")
@RedisCacheData("CACHE_RESCUE_BRIGADE")
@NoArgsConstructor
@AllArgsConstructor
public class RescueTeamCache {

    @ApiModelProperty("大队数量")
    @RedisCacheField("totalBrigade")
    private String totalBrigade;

    @ApiModelProperty("自建中队")
    @RedisCacheField("selfBuiltSquadron")
    private String selfBuiltSquadron;

    @ApiModelProperty("社会中队")
    @RedisCacheField("sociologySquadron")
    private String sociologySquadron;

    @ApiModelProperty("中队总数")
    @RedisCacheField("totalSquadron")
    private String totalSquadron;
}
