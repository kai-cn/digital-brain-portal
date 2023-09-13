package com.kingroad.brainui.pc.bigScreen.controller;

import com.kingroad.brainui.pc.cacheEntity.basics.AssetOverviewCache;
import com.kingroad.brainui.pc.cacheEntity.basics.AssetOverviewFKCache;
import com.kingroad.brainui.pc.cacheEntity.basics.AssetOverviewTypeCache;
import com.kingroad.brainui.pc.bigScreen.service.AssetCloudService;
import com.kingroad.brainui.resultutils.JsonResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @author zzj
 * @className AssetCloudController
 * @date 2023/9/13 9:49
 **/
@Slf4j
@Api(tags = "大屏资产云")
@RestController
@RequestMapping("bigScreen/asset")
public class AssetCloudController {

    @Autowired
    private AssetCloudService assetCloudService;

    @ApiOperation("集团资产信息")
    @GetMapping("/getAssetOverview")
    public JsonResult<AssetOverviewCache> getAssetOverview(){
        return JsonResult.ok(assetCloudService.getAssetOverview());
    }

    @ApiOperation("分控统计信息")
    @GetMapping("/getAssetOverviewFK")
    public JsonResult<AssetOverviewFKCache> getAssetOverviewFK(){
        return JsonResult.ok(assetCloudService.getAssetOverviewFK());
    }

    @ApiOperation("资产类别统计信息")
    @GetMapping("/getAssetOverviewType")
    public JsonResult<AssetOverviewTypeCache> getAssetOverviewType(){
        return JsonResult.ok(assetCloudService.getAssetOverviewType());
    }

}
