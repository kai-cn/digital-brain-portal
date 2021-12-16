package com.kingroad.brainui.pc.servicearea.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.kingroad.brainui.pc.servicearea.dto.*;
import com.kingroad.brainui.pc.servicearea.service.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author yf
 * @date 2021/12/15
 */
@Slf4j
@Service
public class ServiceAreaServiceImpl implements ServiceAreaService {

    @Autowired
    private ServiceAreaWarnService serviceAreaWarnService;
    @Autowired
    private ServiceAreaVehicleService serviceAreaVehicleService;
    @Autowired
    private ServiceAreaRevenueService serviceAreaRevenueService;
    @Autowired
    private ServiceAreaEvaluateService serviceAreaEvaluateService;
    @Autowired
    private ServiceAreaEnergyService serviceAreaEnergyService;


    @Override
    public List<ServiceAreaWarnDto> getServiceAreaWarnList() {
        return this.serviceAreaWarnService.getServiceAreaWarnList();
    }

    @Override
    public List<ServiceAreaRevenueDto> getServiceAreaRevenueList() {
        return this.serviceAreaRevenueService.getServiceAreaRevenueList();
    }

    @Override
    public List<ServiceAreaEvaluateDto> getServiceAreaEvaluateList() {
        return this.serviceAreaEvaluateService.getServiceAreaEvaluateList();
    }

    @Override
    public List<ServiceAreaVehicleDto> getServiceAreaVehicleList() {
        return this.serviceAreaVehicleService.getServiceAreaVehicleList();
    }

    @Override
    public ServiceAreaTotalRevenueDto getServiceAreaTotalRevenue() {
        return this.serviceAreaRevenueService.getServiceAreaTotalRevenue();
    }

    @Override
    public ServiceAreaTotalEvaluateDto getServiceAreaTotalEvaluate() {
        return this.serviceAreaEvaluateService.getServiceAreaTotalEvaluate();
    }

    @Override
    public ServiceAreaTotalEnergyDto getServiceAreaTotalEnergy() {
        return this.serviceAreaEnergyService.getServiceAreaTotalEnergy();
    }

    @Override
    public ServiceAreaRightBoardDto rightBoard() {
        ServiceAreaRightBoardDto serviceAreaRightBoard = new ServiceAreaRightBoardDto();
        // 营收
        ServiceAreaTotalRevenueDto serviceAreaTotalRevenue = this.getServiceAreaTotalRevenue();
        if(!BeanUtil.isEmpty(serviceAreaTotalRevenue)){
            serviceAreaRightBoard.setServiceAreaTotalRevenue(serviceAreaTotalRevenue);
        }
        // 能源
        ServiceAreaTotalEnergyDto serviceAreaEnergy = this.getServiceAreaTotalEnergy();
        if(!BeanUtil.isEmpty(serviceAreaEnergy)){
            serviceAreaRightBoard.setServiceAreaTotalEnergy(serviceAreaEnergy);
        }
        // 满意度及投诉
        ServiceAreaTotalEvaluateDto serviceAreaEvaluate = this.getServiceAreaTotalEvaluate();
        if(!BeanUtil.isEmpty(serviceAreaEvaluate)){
            serviceAreaRightBoard.setServiceAreaTotalEvaluate(serviceAreaEvaluate);
        }
        return serviceAreaRightBoard;
    }
}
