package com.kingroad.brainui.pc.servicearea.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.kingroad.brainui.pc.servicearea.dto.BaseRequestParam;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaPopupLeftDto;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaPopupTrafficFlowDto;
import com.kingroad.brainui.pc.servicearea.entity.ServiceAreaEnergy;
import com.kingroad.brainui.pc.servicearea.entity.ServiceAreaRevenue;
import com.kingroad.brainui.pc.servicearea.service.ServiceAreaEnergyService;
import com.kingroad.brainui.pc.servicearea.service.ServiceAreaPopupService;
import com.kingroad.brainui.pc.servicearea.service.ServiceAreaRevenueService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author yf
 * @date 2021/12/16
 */
@Slf4j
@Service
public class ServiceAreaPopupServiceImpl implements ServiceAreaPopupService {

    @Autowired
    private ServiceAreaRevenueService serviceAreaRevenueService;
    @Autowired
    private ServiceAreaEnergyService serviceAreaEnergyService;

    @Override
    public ServiceAreaRevenue getPopupRevenue(BaseRequestParam param) {
        return serviceAreaRevenueService.getPopupRevenue(param);
    }

    @Override
    public ServiceAreaEnergy getPopUpEnergy(BaseRequestParam param) {
        serviceAreaRevenueService.getPopupRevenue(param);
        return null;
    }

    @Override
    public ServiceAreaPopupLeftDto getPopupLeft(BaseRequestParam param) {
        ServiceAreaPopupLeftDto serviceAreaPopupLeftDto = new ServiceAreaPopupLeftDto();
        ServiceAreaRevenue popupRevenue = this.serviceAreaRevenueService.getPopupRevenue(param);
        if(!BeanUtil.isEmpty(popupRevenue)){
            serviceAreaPopupLeftDto.setServiceAreaRevenue(popupRevenue);
        }
        ServiceAreaEnergy popUpEnergy = this.serviceAreaEnergyService.getPopUpEnergy(param);
        if(!BeanUtil.isEmpty(popUpEnergy)){
            serviceAreaPopupLeftDto.setServiceAreaEnergy(popUpEnergy);
        }
        return serviceAreaPopupLeftDto;
    }

    @Override
    public ServiceAreaPopupTrafficFlowDto getPopupTrafficFlow(BaseRequestParam param) {
        ServiceAreaPopupLeftDto serviceAreaPopupLeftDto = new ServiceAreaPopupLeftDto();

        return null;
    }
}
