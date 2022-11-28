package com.kingroad.brainui.phone.nearby.service;

import com.kingroad.brainui.phone.nearby.dto.BasePointSummaryDto;
import com.kingroad.brainui.phone.nearby.dto.QueryDistanceDto;

public interface INearbyService {

    /**
     * 根据起始坐标和距离查询附近坐标点
     * @param queryDistanceDto 查询参数
     * @return
     */
    BasePointSummaryDto getBaseInfoDtosByLonlatAndDistance(QueryDistanceDto queryDistanceDto);

    /**
     * 检索列表
     * @param longitude
     * @param latitude
     * @return
     */
    BasePointSummaryDto searchAllPoints(String longitude, String latitude);
}
