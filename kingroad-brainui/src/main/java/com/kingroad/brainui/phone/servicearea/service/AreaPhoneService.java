package com.kingroad.brainui.phone.servicearea.service;

import com.kingroad.brainui.pc.cacheEntity.servicearea.ServiceAreaInfo;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaPopupVehicleDto;

import java.util.Map;

public interface AreaPhoneService {

    /**
     * 根据服务区编码获取两客一危数据
     * @param serviceCode 服务区编码
     * @return
     */
    ServiceAreaPopupVehicleDto getPopupVehicle(Map<String, ServiceAreaInfo> cacheBasicMap, String serviceCode);
}
