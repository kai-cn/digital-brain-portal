package com.kingroad.brainui.pc.cacheEntity.toll;


import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;


@Data
@ApiModel(description = "收费站封闭统计")
@RedisCacheData("CACHE_TOLL_CLOSE_STATISTIC")
public class CacheTollCloseStatistic {

    @ApiModelProperty("封闭时长")
    @RedisCacheField("closeTime")
    private String closeTime;

    @ApiModelProperty("封闭类型（00：都关，01：入口关闭；10：出口关闭")
    @RedisCacheField("closeType")
    private String closeType;

}
