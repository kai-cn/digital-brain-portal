package com.kingroad.brainui.pc.servicearea.service.impl;

import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaPopupVehicleDto;
import com.kingroad.brainui.pc.servicearea.service.ServiceAreaBigScreenService;
import com.kingroad.brainui.pc.servicearea.service.ServiceAreaVehicleService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author yf
 * @date 2021/12/18
 */
@Slf4j
@Service
public class ServiceAreaServiceBigScreenImpl implements ServiceAreaBigScreenService {

    @Autowired
    private ServiceAreaVehicleService serviceAreaVehicleService;


    @Override
    public ServiceAreaPopupVehicleDto getBigScreenVehicle() {
        return serviceAreaVehicleService.getBigScreenVehicle();
    }
}
