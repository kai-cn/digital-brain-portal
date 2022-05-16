package com.kingroad.brainui.pc.monitor.service;

import com.kingroad.brainui.pc.monitor.dto.MonitorOnlineDto;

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

}
