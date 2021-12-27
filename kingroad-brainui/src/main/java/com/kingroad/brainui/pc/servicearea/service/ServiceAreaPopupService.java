package com.kingroad.brainui.pc.servicearea.service;


import com.kingroad.brainui.pc.cacheEntity.servicearea.ServiceAreaEnergy;
import com.kingroad.brainui.pc.cacheEntity.servicearea.ServiceAreaRevenue;
import com.kingroad.brainui.pc.servicearea.dto.*;

import java.util.Set;

/**
 * @author yf
 * @date 2021/12/16
 */
public interface ServiceAreaPopupService {

    ServiceAreaRevenue getPopupRevenue(String serviceCode);

    ServiceAreaTotalEvaluateDto getPopupEvaluate(String serviceCode);

    ServiceAreaEnergy getPopUpEnergy(String serviceCode);

    ServiceAreaPopupLeftDto getPopupLeft(BaseRequestParam param);

    ServiceAreaPopupTrafficFlowDto getPopupTrafficFlow(String serviceCode);

    ServiceAreaPopupVehicleDto getPopupVehicle(String serviceCode);

    ServiceAreaPopupRightDto getPopupRight(BaseRequestParam param);
}
