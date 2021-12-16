package com.kingroad.brainui.pc.cacheEntity.business;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "机电数据统计")
@RedisCacheData("CACHE_ELECTROMECHANICAL")
public class CacheElectromechanical {

    static String statistics = "statistics";
    static String breakdownDetail = "breakdownDetail";

    @ApiModelProperty("接入设备总在线率")
    @RedisCacheField("onlineEquipment")
    private String onlineEquipment;

    @ApiModelProperty("故障数")
    @RedisCacheField("breakdownCount")
    private String breakdownCount;

    @ApiModelProperty("维修数")
    @RedisCacheField("maintainCount")
    private String maintainCount;

    @ApiModelProperty("轻微故障数量")
    @RedisCacheField("slightCount")
    private String slightCount;

    @ApiModelProperty("一般故障数量")
    @RedisCacheField("generalCount")
    private String generalCount;

    @ApiModelProperty("严重故障数量")
    @RedisCacheField("seriousCount")
    private String seriousCount;
}
