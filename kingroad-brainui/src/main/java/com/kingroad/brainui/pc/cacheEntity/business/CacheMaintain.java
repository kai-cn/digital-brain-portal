package com.kingroad.brainui.pc.cacheEntity.business;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "养护数据统计")
@RedisCacheData("CACHE_MAINTAIN")
public class CacheMaintain {

    static String statistics = "statistics";
    static String road = "road";
    static String bridge = "bridge";
    static String tunnel = "tunnel";

    @ApiModelProperty("巡查覆盖率")
    @RedisCacheField("patrolCoverage")
    private String patrolCoverage;

    @ApiModelProperty("发现病害数")
    @RedisCacheField("discoverDisease")
    private String discoverDisease;

    @ApiModelProperty("日常维修")
    @RedisCacheField("dailyMaintain")
    private String dailyMaintain;

    @ApiModelProperty("路面RQI")
    @RedisCacheField("RQI")
    private String RQI;

    @ApiModelProperty("路面SRI")
    @RedisCacheField("SRI")
    private String SRI;

    @ApiModelProperty("路面PSSI")
    @RedisCacheField("PSSI")
    private String PSSI;

    @ApiModelProperty("路面PBI")
    @RedisCacheField("PBI")
    private String PBI;

    @ApiModelProperty("路面RDI")
    @RedisCacheField("RDI")
    private String RDI;

    @ApiModelProperty("路面PCI")
    @RedisCacheField("PCI")
    private String PCI;

    @ApiModelProperty("桥梁一类")
    @RedisCacheField("A")
    private String A;

    @ApiModelProperty("桥梁二类")
    @RedisCacheField("B")
    private String B;

    @ApiModelProperty("桥梁三类")
    @RedisCacheField("C")
    private String C;

    @ApiModelProperty("桥梁四类")
    @RedisCacheField("D")
    private String D;

    @ApiModelProperty("桥梁五类")
    @RedisCacheField("E")
    private String E;

    @ApiModelProperty("桥梁未检测")
    @RedisCacheField("F")
    private String F;
}
