package com.kingroad.brainui.pc.trafficIncident.service;

import com.kingroad.brainui.pc.trafficIncident.dto.*;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author yf
 * @date 2022/3/30
 **/
public interface TrafficIncidentService {

    /**
     * 获取所有交通事件数据
     * @return 集合
     */
    List<TrafficIncidentListDto> getTrafficIncident();

    /**
     * 查询单个交通事件
     * 获取其详细信息
     * @param param 参数
     * @return 交通事件信息
     */
    TrafficIncidentInfoDto getTrafficIncident(TrafficIncidentParam param);


    /**
     * 获取交通事件集合
     * @return list的数据
     */
    AccidentEventStaticsDto getAccidentList();

}
