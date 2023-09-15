package com.kingroad.brainui.pc.cacheEntity.basics;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author zzj
 * @className InnerCache
 * @description
 * @date 2023/9/15 11:57
 **/
@Data
@ApiModel("内部数据")
@RedisCacheData("CACHE_DIGITAL_ASSET_NBDATA")
public class InnerCache {

    @ApiModelProperty("名称")
    @RedisCacheField(value = "name")
    private String name;

    @ApiModelProperty("数据容量")
    @RedisCacheField(value = "dataTatol")
    private Long dataTatol;

    @ApiModelProperty("入库系统个数")
    @RedisCacheField(value = "num")
    private Integer num = 0;

}
