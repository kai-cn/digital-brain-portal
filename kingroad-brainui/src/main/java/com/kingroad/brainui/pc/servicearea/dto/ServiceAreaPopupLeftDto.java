package com.kingroad.brainui.pc.servicearea.dto;

import com.kingroad.brainui.pc.servicearea.entity.ServiceAreaEnergy;
import com.kingroad.brainui.pc.servicearea.entity.ServiceAreaRevenue;
import io.swagger.annotations.ApiModel;
import lombok.Data;

/**
 * @author yf
 * @date 2021/12/16
 */
@Data
@ApiModel(description = "弹窗左侧面板")
public class ServiceAreaPopupLeftDto {

    private ServiceAreaEnergy serviceAreaEnergy;

    private ServiceAreaRevenue serviceAreaRevenue;
}
