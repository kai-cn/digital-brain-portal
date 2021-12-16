package com.kingroad.brainui.pc.servicearea.entity;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author yf
 * @date 2021/12/16
 */
@Data
@ApiModel("两客一危")
public class ServiceAreaVehicle {

    @ApiModelProperty("两客一危类型：011-班车客运；012-包车客运；030：道路危险货物运输；031-经营性道路危险货物运输；032-非经营性危险货物运输")
    @RedisCacheField(value = "isSpecies")
    private String isSpecies;

    @ApiModelProperty("车牌颜色:0-蓝色 1-黄色 2-黑色 3-白色 4-渐变绿色 5-黄绿双拼色 6-蓝白渐变色 7-临时牌照 9-未确定 11-绿色 12-红色")
    @RedisCacheField(value = "plateColor")
    private String plateColor;

    @ApiModelProperty("驶入时间（yyyy-MM-dd HH:mm:ss）")
    @RedisCacheField(value = "incomeTime")
    private String incomeTime;

    @ApiModelProperty("服务区业务唯一编码")
    @RedisCacheField(value = "crossCode")
    private String crossCode;

    @ApiModelProperty("车牌号")
    @RedisCacheField(value = "plateCode")
    private String plateCode;

}
