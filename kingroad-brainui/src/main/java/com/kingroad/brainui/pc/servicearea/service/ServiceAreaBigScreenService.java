package com.kingroad.brainui.pc.servicearea.service;

import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaPopupVehicleDto;

/**
 * @author yf
 * @date 2021/12/18
 */
public interface ServiceAreaBigScreenService {

    /**
     * 大屏两客一危 车数量
     * @return 两客一危
     */
    ServiceAreaPopupVehicleDto getBigScreenVehicle();
}
