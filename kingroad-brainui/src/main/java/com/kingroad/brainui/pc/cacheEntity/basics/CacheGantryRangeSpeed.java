package com.kingroad.brainui.pc.cacheEntity.basics;

import com.kingroad.brainui.pc.cacheEntity.basics.inside.HousrSpeedDto;
import com.kingroad.brainui.pc.cacheEntity.basics.inside.PathCoordinateDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(description = "门架区间车速")
@RedisCacheData("CACHE_GANTRY_RANGE_SPEED")
public class CacheGantryRangeSpeed {

    @ApiModelProperty("起始门架编码")
    @RedisCacheField("startGantryCode")
    private String startGantryCode;

    @ApiModelProperty("起始门架名称")
    @RedisCacheField("startGantryName")
    private String startGantryName;

    @ApiModelProperty("终点门架编码")
    @RedisCacheField("endGantryCode")
    private String endGantryCode;

    @ApiModelProperty("终点门架名称")
    @RedisCacheField("startGantryName")
    private String endGantryName;

    @RedisCacheField("paths")
    private String paths;

    @ApiModelProperty("平均速度")
    @RedisCacheField("avgSpeed")
    private String avgSpeed;

    @ApiModelProperty("拥堵级别 [1:严重拥堵0<avgSpeed<15，2:拥堵15<avgSpeed<30，3:缓行30<avgSpeed<50，4:畅通avgSpeed>50]")
    @RedisCacheField("blockState")
    private String blockState;

    @ApiModelProperty("里程")
    @RedisCacheField("mileage")
    private String mileage;

    @ApiModelProperty("区间流量")
    @RedisCacheField("flow")
    private Integer flow;

    @ApiModelProperty("近两小时车速")
    @RedisCacheField(value = "nearTowHousrSpeed", type = RedisCacheFieldTypeEnum.LIST)
    private List<HousrSpeedDto> nearTowHousrSpeed;

    @ApiModelProperty("路径")
    private List<PathCoordinateDto> pathList;
}
