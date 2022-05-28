package com.kingroad.brainui.pc.bigScreen.service;

import com.kingroad.brainui.pc.bigScreen.dto.AccidentEventWithVehicleDto;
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
     * 根据车牌list获取当前位置
     *
     * @param list 车牌集合
     * @return 车牌——位置 Map
     */
    Map<String, Map<String, String>> getNowLocation(List<String> list);

}
