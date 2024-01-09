package com.kingroad.brainui.pc.bigscreen.service;

import com.alibaba.fastjson.JSONArray;
import com.kingroad.brainui.pc.bigscreen.dto.AccidentEventWithVehicleDetailDto;
import com.kingroad.brainui.pc.bigscreen.dto.AccidentEventWithVehicleDto;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;

import java.util.List;
import java.util.Map;

public interface IDisPatchService {

    /**
     * 根据权限获取事故及车辆列表
     *
     * @param permissionInfo 权限info
     * @return dto
     */
    List<AccidentEventWithVehicleDto> getAccidentEventWithVehicle(PermissionDto permissionInfo);

    /**
     * 处理详情
     * @param dto 详情
     */
    void handleDetails(AccidentEventWithVehicleDetailDto dto);

    /**
     * 根据车牌list获取当前位置
     *
     * @param list 车牌集合
     * @return 车牌——位置 Map
     */
    Map<String, Map<String, String>> getNowLocation(List<String> list);


    /**
     * 查询车辆历史轨迹
     * @param dispatchvehiclename 车牌
     * @param beginTime 开始时间——2022-05-26 18:13:40
     * @param endTime 结束时间
     * @return 经纬度集合
     */
    List<Map<String, String>> getHistoryLoca(String dispatchvehiclename, String beginTime, String endTime);

    List<String> getUrlList(String cp);

    /**
     * 查询车辆轨迹
     * @param plate 车牌
     * @param beginTime 开始时间
     * @return json
     */
    JSONArray getHisJxgsLoc(String plate, String beginTime);
}
