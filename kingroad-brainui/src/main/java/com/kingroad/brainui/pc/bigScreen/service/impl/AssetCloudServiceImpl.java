package com.kingroad.brainui.pc.bigScreen.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.pc.cacheEntity.basics.*;
import com.kingroad.brainui.pc.bigScreen.service.AssetCloudService;
import com.kingroad.brainui.pc.cacheEntity.basics.InnerCache;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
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

    @Override
    public DigitalAssetInfoCache getDigitalAssetInfo() {
        Map<String, DigitalAssetInfoCache> cacheToMap = RedisCacheConvertUtils.getCacheToMap(DigitalAssetInfoCache.class);
        return cacheToMap.get("data");
    }

    @Override
    public DigitalAssetCompareCache getDigitalAssetCompare() {
        DigitalAssetCompareCache cache = RedisCacheConvertUtils.getCache(DigitalAssetCompareCache.class);
        return cache;
    }

    @Override
    public List<InnerCache> getDigitalAssetCloudData() {
        Map<String, List<InnerCache>> cacheListToMap = RedisCacheConvertUtils.getCacheListToMap(InnerCache.class);
        return cacheListToMap.get("data");
    }

    @Override
    public JSONObject getDigitalAssetDf() {
        JSONObject cacheDigitalAssetDataflow = RedisCacheConvertUtils.getCacheJsonObject("CACHE_DIGITAL_ASSET_DATAFLOW");
        JSONObject json = cacheDigitalAssetDataflow.getJSONObject("data");
        return json;
    }
}
