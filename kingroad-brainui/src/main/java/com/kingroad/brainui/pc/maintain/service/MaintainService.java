package com.kingroad.brainui.pc.maintain.service;


import com.kingroad.brainui.pc.bigScreen.dto.MaintainInfoDto;
import com.kingroad.brainui.pc.cacheEntity.business.CacheEquipmentOnline;
import com.kingroad.brainui.pc.cacheEntity.business.CacheMaintainRepairDetail;
import com.kingroad.brainui.pc.maintain.dto.EquipmentOnlineDto;
import com.kingroad.brainui.pc.maintain.dto.MaintainDto;
import com.kingroad.brainui.pc.maintain.dto.MaintainRepairDetailDto;
import com.kingroad.brainui.pc.maintain.dto.PatrolCarDto;

import java.util.List;

/**
 * 土建养护
 * @author yangfu
 * @date 2022/4/12 9:30
 */

public interface MaintainService {


    /**
     * 获取大屏养护数据统计
     *
     * @return 养护统计信息
     */
    MaintainDto getBigScreenMaintainStatistics();

    /**
     * 巡查养护车辆
     *
     * @return 巡查养护车辆信息
     */
    List<MaintainInfoDto> getMaintainCar(List<String> patrolCarList);


    /**
     * 巡查养护车辆详情
     *
     * @param patrolCar 车牌号
     * @return 详情
     */
    PatrolCarDto getMaintainCarDetail(String patrolCar);


    /**
     * 获取维修点信息
     *
     * @return 集合信息
     */
    List<MaintainInfoDto> getRepairDetail();


    /**
     * 获取维修点详情
     *
     * @param maintainId 维修点id
     * @return 维修信息
     */
    MaintainRepairDetailDto getRepairDetailDetail(String maintainId);


    /**
     * 机电养护
     * 获取门架、情报板及收费门架在线率
     *
     * @return 对象
     */
    EquipmentOnlineDto getEquipmentOnline();
}
