package com.kingroad.brainui.pc.servicearea.service;


import com.kingroad.brainui.pc.servicearea.dto.BaseRequestParam;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaPopupLeftDto;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaPopupTrafficFlowDto;
import com.kingroad.brainui.pc.servicearea.entity.ServiceAreaEnergy;
import com.kingroad.brainui.pc.servicearea.entity.ServiceAreaRevenue;

/**
 * @author yf
 * @date 2021/12/16
 */
public interface ServiceAreaPopupService {

    ServiceAreaRevenue getPopupRevenue(BaseRequestParam param);

    ServiceAreaEnergy getPopUpEnergy(BaseRequestParam param);

    ServiceAreaPopupLeftDto getPopupLeft(BaseRequestParam param);

    ServiceAreaPopupTrafficFlowDto getPopupTrafficFlow(BaseRequestParam param);
}
