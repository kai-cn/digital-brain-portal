package com.kingroad.brainui.pc.bigScreen.service.impl;

import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.pc.cacheEntity.basics.AssetOverviewCache;
import com.kingroad.brainui.pc.cacheEntity.basics.AssetOverviewFKCache;
import com.kingroad.brainui.pc.cacheEntity.basics.AssetOverviewTypeCache;
import com.kingroad.brainui.pc.bigScreen.service.AssetCloudService;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Map;

/**
 * @author zzj
 * @className AssetCloudServiceImpl
 * @date 2023/9/13 10:21
 **/
@Slf4j
@Service
public class AssetCloudServiceImpl implements AssetCloudService {

    @Resource
    private PermissionService permissionService;

    @Override
    public AssetOverviewCache getAssetOverview() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();
        Map<String, AssetOverviewCache> cacheWithSuffix = RedisCacheConvertUtils.getCacheWithSuffix(() ->
                RedisCacheConvertUtils.getCacheToMap(AssetOverviewCache.class), "_" + orgCode);
        return cacheWithSuffix.get("data");
    }

    @Override
    public AssetOverviewFKCache getAssetOverviewFK() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();
        Map<String, AssetOverviewFKCache> cacheWithSuffix = RedisCacheConvertUtils.getCacheWithSuffix(() ->
                RedisCacheConvertUtils.getCacheToMap(AssetOverviewFKCache.class), "_" + orgCode);
        return cacheWithSuffix.get("data");
    }

    @Override
    public AssetOverviewTypeCache getAssetOverviewType() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();
        Map<String, AssetOverviewTypeCache> cacheWithSuffix = RedisCacheConvertUtils.getCacheWithSuffix(() ->
                RedisCacheConvertUtils.getCacheToMap(AssetOverviewTypeCache.class), "_" + orgCode);
        return cacheWithSuffix.get("data");
    }
}
