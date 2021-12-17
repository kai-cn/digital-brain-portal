package com.kingroad.brainui.pc.servicearea.service;

import com.kingroad.brainui.pc.servicearea.dto.*;

import java.util.List;

/**
 * @author yf
 * @date 2021/12/16
 */
public interface ServiceAreaEvaluateService {

    /**
     * 获取服务区满意度及投诉
     * @return 服务务区满意度及投诉
     */
    List<ServiceAreaEvaluateDto> getServiceAreaEvaluateList();


    /**
     * 获取服务区满意度及投诉
     * @return 满意度及投诉
     */
    ServiceAreaTotalEvaluateDto getServiceAreaTotalEvaluate();

    /**
     * 获取服务区弹窗满意度及投诉
     * @return 满意度及投诉
     */
    ServiceAreaTotalEvaluateDto getPopupEvaluate(BaseRequestParam param);

}
