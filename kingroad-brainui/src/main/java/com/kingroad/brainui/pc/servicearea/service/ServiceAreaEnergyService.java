package com.kingroad.brainui.pc.servicearea.service;

import com.kingroad.brainui.pc.cacheEntity.servicearea.ServiceAreaEnergy;
import com.kingroad.brainui.pc.servicearea.dto.BaseRequestParam;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaTotalEnergyDto;

/**
 * @author yf
 * @date 2021/12/16
 */
public interface ServiceAreaEnergyService {


    /**
     * 获取服务区能源
     * @return 服务区能源
     */
    ServiceAreaTotalEnergyDto getServiceAreaTotalEnergy();

    /**
     * 弹窗能源
     * @return 能源
     */
    ServiceAreaEnergy getPopUpEnergy(BaseRequestParam param);
}
