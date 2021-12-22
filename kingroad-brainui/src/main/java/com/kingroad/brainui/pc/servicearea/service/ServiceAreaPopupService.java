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

    ServiceAreaRevenue getPopupRevenue(BaseRequestParam param);

    ServiceAreaTotalEvaluateDto getPopupEvaluate(BaseRequestParam param);

    ServiceAreaEnergy getPopUpEnergy(BaseRequestParam param);

    ServiceAreaPopupLeftDto getPopupLeft(BaseRequestParam param);

    ServiceAreaPopupTrafficFlowDto getPopupTrafficFlow(BaseRequestParam param);

    ServiceAreaPopupVehicleDto getPopupVehicle(BaseRequestParam param);

    ServiceAreaPopupRightDto getPopupRight(BaseRequestParam param);

    Set<String> getPopupCentre(PopupCentreParam param);
}
