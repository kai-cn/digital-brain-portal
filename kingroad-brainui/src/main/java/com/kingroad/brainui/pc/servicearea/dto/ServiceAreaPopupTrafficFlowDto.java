package com.kingroad.brainui.pc.servicearea.dto;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author yf
 * @date 2021/12/16
 */
@Data
@ApiModel(description = "车流量")
public class ServiceAreaPopupTrafficFlowDto {

    @ApiModelProperty("当日车流量")
    private Integer dailyFlow;

    @ApiModelProperty("排名")
    private Integer ranking;

    public ServiceAreaPopupTrafficFlowDto() {
        this.dailyFlow = 0;
        this.ranking = 0;
    }
}
