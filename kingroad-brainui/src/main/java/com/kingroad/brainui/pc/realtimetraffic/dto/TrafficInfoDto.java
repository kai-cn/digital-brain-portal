package com.kingroad.brainui.pc.realtimetraffic.dto;

import com.kingroad.brainui.pc.cacheentity.business.CacheRescueCar;
import com.kingroad.brainui.pc.cacheentity.business.inside.DetailDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/12/25 11:22
 * @Description: com.kingroad.brainui.pc.realTimeTraffic.dto
 * @version: 1.0
 */
@Data
@ApiModel(description = "事故故障详细信息，包含救援车")
public class TrafficInfoDto {

    @ApiModelProperty("事故故障详细信息")
    private DetailDto traffic;

    @ApiModelProperty("救援车详细信息")
    private CacheRescueCar rescueCar;

}
