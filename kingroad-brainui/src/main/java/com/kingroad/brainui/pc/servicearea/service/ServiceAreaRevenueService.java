package com.kingroad.brainui.pc.servicearea.service;

import com.kingroad.brainui.pc.cacheEntity.servicearea.ServiceAreaRevenue;
import com.kingroad.brainui.pc.servicearea.dto.BaseRequestParam;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaRevenueDto;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaTotalRevenueDto;

import java.util.List;

/**
 * @author yf
 * @date 2021/12/15
 */
public interface ServiceAreaRevenueService {


    /**
     * 获取服务区营收列表
     * @return 服务区营收列表
     */
    List<ServiceAreaRevenueDto> getServiceAreaRevenueList();

    /**
     * 获取服务区昨日总营收
     * @return 昨日总营收
     */
    ServiceAreaTotalRevenueDto getServiceAreaTotalRevenue();


    /**
     * 弹窗获取营收数据
     * @param serviceCode 服务区编码
     * @return 营收
     */
    ServiceAreaRevenue getPopupRevenue(String serviceCode);

}
