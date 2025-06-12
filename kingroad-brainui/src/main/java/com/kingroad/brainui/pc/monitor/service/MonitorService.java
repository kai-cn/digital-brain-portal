package com.kingroad.brainui.pc.monitor.service;

import com.kingroad.brainui.pc.monitor.dto.MonitorOnlineDto;
import com.kingroad.brainui.phone.nearby.dto.BaseDataDto;

import java.util.List;

/**
 * @author yf
 * @date 2022/3/30
 **/
public interface MonitorService {

    /**
     * 获取监控在线率统计
     *
     * @return 对象
     */
    MonitorOnlineDto getMonitorOnlineStatistic();

    /**
     * 根据用户信息获取自定义监控终端信息
     * @return List
     */
    List<String> getCustomizeVtByUser();

    /**
     * 保存用户自定义终端信息
     * @param list List
     */
    void saveVtByUser(List<String> list);

    /**
     * 查询拥堵监控信息
     * @return list
     */
    List<BaseDataDto> getCongVtInfo();

    /**
     * 查询交通事故监控信息
     * @return list
     */
    List<BaseDataDto> getAccidentVtInfo();
}
