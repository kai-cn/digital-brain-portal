package com.kingroad.brainui.pc.bigScreen.service;

import com.kingroad.brainui.pc.cacheEntity.basics.BridgeCache;
import com.kingroad.brainui.pc.cacheEntity.basics.MileageDto;
import com.kingroad.brainui.pc.cacheEntity.basics.TunnelInfoCache;

import java.util.List;

/**
 * IMaintainService
 * 养护云Service
 *
 * @author lew
 * @date 2022-06-27 9:58
 */
public interface IMaintainCloudService {

    MileageDto getMileageCache(String orgCode);

    /**
     * 根据路段权限查询桥梁缓存
     *
     * @param sectionCodeList 路段列表
     * @return 桥梁汇总信息
     */
    BridgeCache getBridgeCache(List<String> sectionCodeList);

    /**
     * 根据路段权限查询隧道缓存
     *
     * @param sectionCodeList 路段列表
     * @return 桥梁汇总信息
     */
    TunnelInfoCache getTunnelCache(List<String> sectionCodeList);

}
