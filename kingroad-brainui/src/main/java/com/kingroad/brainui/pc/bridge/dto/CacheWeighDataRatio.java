package com.kingroad.brainui.pc.bridge.dto;

import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * BridgeTrafficFlow Description
 * 车流信息、超重信息
 *
 * @author 59986
 * @date 2022-08-29 10:33
 */
@Data
@ApiModel(description = "称重数据占比")
@RedisCacheData("CACHE_WEIGH_RATIO")
public class CacheWeighDataRatio {

    @ApiModelProperty("轴数占比")
    @RedisCacheField(value = "axleNumRatio", type = RedisCacheFieldTypeEnum.LIST)
    private List<NameValueDto> axleNumRatio;

    @ApiModelProperty("超重占比")
    @RedisCacheField(value = "overweightRatio", type = RedisCacheFieldTypeEnum.LIST)
    private List<NameValueDto> overloadFlow;

    @ApiModelProperty("超载车辆信息")
    @RedisCacheField(value = "axleNumTable", type = RedisCacheFieldTypeEnum.LIST)
    private List<AxleTableDto> axleNumTable;

    @ApiModelProperty("超载车辆图")
    private JSONObject lineJson;
}
