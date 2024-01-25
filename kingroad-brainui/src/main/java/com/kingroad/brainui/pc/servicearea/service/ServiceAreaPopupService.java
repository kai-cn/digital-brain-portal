package com.kingroad.brainui.pc.servicearea.service;


import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.pc.bigscreen.dto.DutyDto;
import com.kingroad.brainui.pc.cacheentity.servicearea.ServiceAreaEnergy;
import com.kingroad.brainui.pc.cacheentity.servicearea.ServiceAreaRevenue;
import com.kingroad.brainui.pc.servicearea.dto.*;

/**
 * @author yf
 * @date 2021/12/16
 */
public interface ServiceAreaPopupService {

    ServiceAreaRevenue getPopupRevenue(String serviceCode);

    ServiceAreaTotalEvaluateDto getPopupEvaluate(String serviceCode);

    ServiceAreaEnergy getPopUpEnergy(String serviceCode);

    ServiceAreaPopupLeftDto getPopupLeft(BaseRequestParam param);

    ServiceAreaPopupTrafficFlowDto getPopupTrafficFlow(String serviceCode);

    ServiceAreaPopupVehicleDto getPopupVehicle(String serviceCode);

    ServiceAreaPopupRightDto getPopupRight(BaseRequestParam param);

    JSONObject getAbnormalParkingCar(ParkingCarQueryParam param);

    JSONArray getDutyList(DutyDto dto);
}
