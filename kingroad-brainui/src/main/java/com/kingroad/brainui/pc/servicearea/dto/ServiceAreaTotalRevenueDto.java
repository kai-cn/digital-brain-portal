package com.kingroad.brainui.pc.servicearea.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 服务区昨日总营收
 * @author yf
 * @date 2021/12/15
 */
@Data
@ApiModel(description = "服务区昨日总营收实体类")
public class ServiceAreaTotalRevenueDto {

    @ApiModelProperty("昨日总营收")
    public BigDecimal totalRevenue;
}
