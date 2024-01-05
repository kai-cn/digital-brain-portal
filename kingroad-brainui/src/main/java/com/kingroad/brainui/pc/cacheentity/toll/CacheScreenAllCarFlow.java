package com.kingroad.brainui.pc.cacheentity.toll;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "全路网当日车流量")
@RedisCacheData("CACHE_SCREEN_ALL_CAR_FLOW")
public class CacheScreenAllCarFlow {

    @ApiModelProperty("入口车流量,收费站、省界")
    @RedisCacheField(value = "in_flow",type = RedisCacheFieldTypeEnum.FIELD)
    private String inFlow;

    @ApiModelProperty("出口车流量,收费站、省界")
    @RedisCacheField(value = "out_flow",type = RedisCacheFieldTypeEnum.FIELD)
    private String outFlow;

    @ApiModelProperty("客车流量,收费站、省界")
    @RedisCacheField(value = "car_flow",type = RedisCacheFieldTypeEnum.FIELD)
    private String carFlow;

    @ApiModelProperty("货车流量,收费站、省界")
    @RedisCacheField(value = "truck_flow",type = RedisCacheFieldTypeEnum.FIELD)
    private String truckFlow;

    @ApiModelProperty("收费站入口车流量,收费站")
    @RedisCacheField(value = "toll_in_flow",type = RedisCacheFieldTypeEnum.FIELD)
    private String tollInFlow;

    @ApiModelProperty("收费站出口车流量,收费站")
    @RedisCacheField(value = "toll_out_flow",type = RedisCacheFieldTypeEnum.FIELD)
    private String tollOutFlow;

    @ApiModelProperty("入赣车流量,省界")
    @RedisCacheField(value = "in_jx_flow",type = RedisCacheFieldTypeEnum.FIELD)
    private String inJxFlow;

    @ApiModelProperty("出赣车流量,省界")
    @RedisCacheField(value = "out_jx_flow",type = RedisCacheFieldTypeEnum.FIELD)
    private String outJxFlow;

    @ApiModelProperty("ETC车流量,收费站")
    @RedisCacheField(value = "etc_flow",type = RedisCacheFieldTypeEnum.FIELD)
    private String etcFlow;

    @ApiModelProperty("MTC车流量，收费站")
    @RedisCacheField(value = "mtc_flow",type = RedisCacheFieldTypeEnum.FIELD)
    private String mtcFlow;

}
