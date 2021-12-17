package com.kingroad.brainui.pc.servicearea.dto;

import com.kingroad.brainui.pc.cacheEntity.servicearea.ServiceAreaEnergy;
import io.swagger.annotations.ApiModel;
import lombok.Data;

/**
 * 服务区能源
 * @author yf
 * @date 2021/12/15
 */
@Data
@ApiModel(description = "服务区能源")
public class ServiceAreaTotalEnergyDto extends ServiceAreaEnergy {

}
