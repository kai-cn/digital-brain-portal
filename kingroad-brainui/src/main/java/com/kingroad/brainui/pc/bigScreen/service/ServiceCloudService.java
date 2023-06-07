package com.kingroad.brainui.pc.bigScreen.service;

import com.kingroad.brainui.pc.bigScreen.dto.ServiceAreaRevenueDto;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaPopupVehicleDto;

public interface ServiceCloudService {

    /**
     * 服务区营收
     * @return
     */
    ServiceAreaRevenueDto getServiceAreaRevenue();

    /**
     * 两客一危统计
     * @return
     */
    ServiceAreaPopupVehicleDto getServiceABVehicleCount();
}
