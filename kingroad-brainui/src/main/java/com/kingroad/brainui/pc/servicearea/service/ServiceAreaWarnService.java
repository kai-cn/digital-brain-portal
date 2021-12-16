package com.kingroad.brainui.pc.servicearea.service;

import com.kingroad.brainui.pc.servicearea.dto.*;

import java.util.List;

/**
 * @author yf
 * @date 2021/12/15
 */
public interface ServiceAreaWarnService {

    /**
     * 获取服务区预警列表
     * @return 服务区预警集合
     */
    List<ServiceAreaWarnDto> getServiceAreaWarnList();

}
