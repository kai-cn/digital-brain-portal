package com.kingroad.brainui.pc.tollAge.dto;

import com.kingroad.brainui.pc.cacheentity.toll.CacheCurrentMonthActualCharge;
import com.kingroad.brainui.pc.cacheentity.toll.CacheCurrentYearActualCharge;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "收费业务详细情况")
public class DetailsFeeDto {

    @ApiModelProperty("本月实得收费")
    private CacheCurrentMonthActualCharge cacheCurrentMonthActualCharge;

    @ApiModelProperty("本年实得收费")
    private CacheCurrentYearActualCharge cacheCurrentYearActualCharge;
}
