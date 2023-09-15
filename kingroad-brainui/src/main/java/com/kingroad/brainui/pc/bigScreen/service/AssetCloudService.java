package com.kingroad.brainui.pc.bigScreen.service;

import com.kingroad.brainui.pc.cacheEntity.basics.*;
import com.kingroad.brainui.pc.cacheEntity.basics.InnerCache;

import java.util.List;

/**
 * @author zzj
 * @className AssetCloudService
 * @date 2023/9/13 10:12
 **/
public interface AssetCloudService {

    /**
     * 集团资产信息
     * @return
     */
    AssetOverviewCache getAssetOverview();

    /**
     * 分控统计信息
     * @return
     */
    AssetOverviewFKCache getAssetOverviewFK();

    /**
     * 资产类别统计
     * @return
     */
    AssetOverviewTypeCache getAssetOverviewType();

    /**
     * 数字资产概况
     * @return
     */
    DigitalAssetInfoCache getDigitalAssetInfo();

    DigitalAssetCompareCache getDigitalAssetCompare();

    List<InnerCache> getDigitalAssetCloudData();
}
