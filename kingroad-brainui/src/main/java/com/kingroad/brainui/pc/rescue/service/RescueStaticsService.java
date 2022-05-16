package com.kingroad.brainui.pc.rescue.service;

import com.kingroad.brainui.pc.rescue.dto.RescueStaticsDto;

/**
 * @author yf
 * @date 2022/4/6
 **/
public interface RescueStaticsService {

    /**
     * 获取事故救援统计数据
     *
     * @return
     */
    RescueStaticsDto getRescueStatics();
}
