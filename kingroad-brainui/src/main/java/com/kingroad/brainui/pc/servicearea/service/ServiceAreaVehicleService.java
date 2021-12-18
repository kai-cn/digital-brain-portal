package com.kingroad.brainui.pc.servicearea.service;

import com.kingroad.brainui.pc.servicearea.dto.*;

import java.util.List;

/**
 * @author yf
 * @date 2021/12/16
 */
public interface ServiceAreaVehicleService {

    /**
     * 获取两客一危
     * @return 两客一危列表
     */
    List<ServiceAreaVehicleDto> getServiceAreaVehicleList();

    /**
     * 弹窗两客一危
     * @param param 参数
     * @return 两客一危
     */
    ServiceAreaPopupVehicleDto getPopupVehicle(BaseRequestParam param);

    /**
     * 大屏两客一危
     * @return 两客一危
     */
    ServiceAreaPopupVehicleDto getBigScreenVehicle();
}
