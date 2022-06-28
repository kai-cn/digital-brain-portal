package com.kingroad.brainui.pc.bigScreen.controller;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.kingroad.brainui.pc.bigScreen.client.IMaintainCloudApi;
import com.kingroad.brainui.pc.bigScreen.service.IMaintainCloudService;
import com.kingroad.brainui.pc.cacheEntity.basics.*;
import com.kingroad.brainui.pc.cacheEntity.basics.inside.MaintenanceTypeDetail;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.*;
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

    @Resource
    private IMaintainCloudApi maintainCloudApi;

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

    @GetMapping("/getMileageCache")
    @ApiOperation("管辖里程")
    public JsonResult<MileageDto> getMileageCache()
    {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        return JsonResult.ok(maintainCloudService.getMileageCache(permissionInfo.getOrgCode()));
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
    public JsonResult<TunnelInfoCache> getTunnelCache()
    {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        List<String> sectionCodeList = Arrays.asList(permissionInfo.getSectionCode().split(","));
        return JsonResult.ok(maintainCloudService.getTunnelCache(sectionCodeList));
    }

    @GetMapping("/getTunnelPop")
    @ApiOperation("获取隧道弹窗地址")
    public JsonResult<String> getTunnelPop(@ApiParam(name = "tunnelCode", value = "隧道编码以G或S开头")@RequestParam String tunnelCode)
    {
        String url = null;
        if(StrUtil.isNotEmpty(tunnelCode))
        {
            TreeMap<String, Object> param = new TreeMap<>();
            param.put("head", new TreeMap<>());
            TreeMap<Object, Object> body = new TreeMap<>();
            body.put("tunnelCode", tunnelCode);
            param.put("body", body);

            String paramStr = JSON.toJSONString(param);
            Map<String, Object> tunnelPopUrl = maintainCloudApi.getTunnelPopUrl(paramStr);
            if(null != tunnelPopUrl)
            {
                Object respondBody = tunnelPopUrl.get("body");
                if(null != respondBody)
                {
                    url = respondBody.toString();
                }
            }
        }
        return JsonResult.ok(url);
    }


    // 设备维修

    /**
     * 设备工单
     *
     * @param dateType Year-年、Month-月、Day-日
     * @return json
     */
    @GetMapping("/getOrderStatistics/{dateType}")
    @ApiOperation("设备工单统计")
    public JsonResult<Object> getOrderStatistics(@ApiParam(name = "dateType", value = "Year:年,Month:月,Day:日")@PathVariable String dateType)
    {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        maintainCloudService.getOrderStatistics(permissionInfo.getOrgCode(), dateType);
        return JsonResult.ok();
    }
}
