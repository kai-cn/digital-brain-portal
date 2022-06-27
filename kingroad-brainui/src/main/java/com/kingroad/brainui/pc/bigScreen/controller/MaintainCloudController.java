package com.kingroad.brainui.pc.bigScreen.controller;

import cn.hutool.core.collection.CollectionUtil;
import com.kingroad.brainui.pc.bigScreen.service.IMaintainCloudService;
import com.kingroad.brainui.pc.cacheEntity.basics.BridgeCache;
import com.kingroad.brainui.pc.cacheEntity.basics.MaintainConstructionCache;
import com.kingroad.brainui.pc.cacheEntity.basics.MaintainPlanCache;
import com.kingroad.brainui.pc.cacheEntity.basics.inside.MaintenanceTypeDetail;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@Api(tags = "大屏养护云")
@RestController
@RequestMapping("bigScreen/maintain")
public class MaintainCloudController {

    @Autowired
    private PermissionService permissionService;

    @Resource
    private IMaintainCloudService maintainCloudService;

    @GetMapping("/construct")
    @ApiOperation("养护施工")
    public JsonResult<MaintainConstructionCache> getConstruct() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        List<String> sectionCodeList = Arrays.asList(permissionInfo.getSectionCode().split(","));

        MaintainConstructionCache result = new MaintainConstructionCache();
        List<MaintainConstructionCache> list = new ArrayList<>();
        Map<String, MaintainConstructionCache> cacheToMap = RedisCacheConvertUtils.getCacheToMap(MaintainConstructionCache.class);
        sectionCodeList.forEach(sectionCode -> {
            cacheToMap.forEach((k,v) -> {
                if(k.equals(sectionCode)){
                    cacheToMap.remove(k);
                    MaintainConstructionCache dto = cacheToMap.get(k);
                    list.add(dto);
                }
            });
        });

        if(CollectionUtil.isNotEmpty(list)){
            Integer totalNums = list.stream().map(MaintainConstructionCache::getTotalNums).reduce(0, Integer::sum);

            List<MaintenanceTypeDetail> typeList = new ArrayList<>();
            list.forEach(e -> {
                List<MaintenanceTypeDetail> maintenanceType = e.getMaintenanceType();
                typeList.addAll(maintenanceType);
            });
            Map<String, List<MaintenanceTypeDetail>> collectMap = typeList.stream().collect(Collectors.groupingBy(MaintenanceTypeDetail::getTypeName));

            result.setTotalNums(totalNums);
            result.setMaintenanceType(typeList);
        }

        return JsonResult.ok(result);
    }

    @GetMapping("/plan")
    @ApiOperation("养护方案金额分布")
    public JsonResult<MaintainPlanCache> getPlan() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();

        MaintainPlanCache result = RedisCacheConvertUtils.getCacheWithSuffix(() ->
                RedisCacheConvertUtils.getCache(MaintainPlanCache.class), "_" + orgCode);

        return JsonResult.ok(result);
    }

    @GetMapping("/getBridgeCache")
    @ApiOperation("桥梁信息")
    public JsonResult<BridgeCache> getBridgeCache()
    {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        List<String> sectionCodeList = Arrays.asList(permissionInfo.getSectionCode().split(","));
        return JsonResult.ok(maintainCloudService.getBridgeCache(sectionCodeList));
    }

    @GetMapping("/getTunnelCache")
    @ApiOperation("隧道信息")
    public JsonResult<BridgeCache> getTunnelCache()
    {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        List<String> sectionCodeList = Arrays.asList(permissionInfo.getSectionCode().split(","));
        return JsonResult.ok(maintainCloudService.getBridgeCache(sectionCodeList));
    }


}
