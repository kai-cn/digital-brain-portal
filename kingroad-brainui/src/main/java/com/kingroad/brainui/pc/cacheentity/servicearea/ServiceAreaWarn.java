package com.kingroad.brainui.pc.cacheentity.servicearea;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 服务区预警实体类
 * @author yf
 * @date 2021/12/15
 */
@Data
@ApiModel(description = "服务区预警实体类")
@RedisCacheData(value = "CACHE_SERVICE_STATUS")
public class ServiceAreaWarn {

    /**
     *  0:正常，1：封闭，2:拥堵预警，3:火灾预警
     */
    @ApiModelProperty("状态， 0:正常，1：封闭，2:拥堵预警，3:火灾预警")
    @RedisCacheField(value = "status")
    private String status;

}
