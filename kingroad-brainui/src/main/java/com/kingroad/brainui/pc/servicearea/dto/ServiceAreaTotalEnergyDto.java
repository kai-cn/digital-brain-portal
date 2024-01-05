package com.kingroad.brainui.pc.servicearea.dto;

import com.kingroad.brainui.pc.cacheentity.servicearea.ServiceAreaEnergy;
import io.swagger.annotations.ApiModel;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 服务区能源
 * @author yf
 * @date 2021/12/15
 */
@Data
@ApiModel(description = "服务区能源")
public class ServiceAreaTotalEnergyDto extends ServiceAreaEnergy {

    public ServiceAreaTotalEnergyDto() {
        this.setChargPileAmount(new BigDecimal("0.00"));
        this.setTankAmount(new BigDecimal("0.00"));
        this.setChargPileNum(0);
        this.setTankNum(0);
    }
}
