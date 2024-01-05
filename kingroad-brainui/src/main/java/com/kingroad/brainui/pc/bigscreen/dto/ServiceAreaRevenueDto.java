package com.kingroad.brainui.pc.bigscreen.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("服务区营收")
public class ServiceAreaRevenueDto {

    @ApiModelProperty("昨日总营收(万元)")
    private String yesterdayRevenue;

    @ApiModelProperty("客单交易均价(元)")
    private String customerAveragePrice;

    @ApiModelProperty("现金消费占比(%)")
    private String cashConsumeRatio;

    @ApiModelProperty("电子支付占比(%)")
    private String electronicPaymentRatio;
}
