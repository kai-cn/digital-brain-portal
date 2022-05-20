package com.kingroad.brainui.pc.bigScreen.controller;

import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.pc.cacheEntity.basics.*;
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

@Slf4j
@Api(tags = "大屏调度云")
@RestController
@RequestMapping("bigScreen/dispatch")
public class DispatchController {

    @Autowired
    private CacheUtil cacheUtil;

    @Autowired
    private PermissionService permissionService;

    @GetMapping("/getManagementMileage")
    @ApiOperation("管理里程")
    public JsonResult<ManagementMileageCache> getManagementMileage() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();

        ManagementMileageCache result = new ManagementMileageCache();
        return JsonResult.ok(result);
    }

    /**
     * 救援实时统计数据
     * @return JsonResult
     */
    @GetMapping("/getRealTimeStatistic")
    @ApiOperation("救援实时统计数据")
    public JsonResult<RealTimeStatisticCache> getRealTimeStatistic() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();

        RealTimeStatisticCache result =
                RedisCacheConvertUtils.getCacheWithSuffix(() ->
                        RedisCacheConvertUtils.getCache(RealTimeStatisticCache.class), "_" + orgCode);

        return JsonResult.ok(result);
    }

    /**
     * 频发时段统计
     * @return JsonResult
     */
    @GetMapping("/getFrequentTimeCountCache")
    @ApiOperation("频发时段统计")
    public JsonResult<FrequentTimeCountCache> getFrequentTimeCountCache() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();

        FrequentTimeCountCache result =
                RedisCacheConvertUtils.getCacheWithSuffix(() ->
                        RedisCacheConvertUtils.getCache(FrequentTimeCountCache.class), "_" + orgCode);

        return JsonResult.ok(result);
    }

    /**
     * 救援处理时长分布
     * @return JsonResult
     */
    @GetMapping("/getRescueDurDistCache")
    @ApiOperation("救援处理时长分布")
    public JsonResult<RescueDurDistCache> getRescueDurDistCache() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();

        RescueDurDistCache result =
                RedisCacheConvertUtils.getCacheWithSuffix(() ->
                        RedisCacheConvertUtils.getCache(RescueDurDistCache.class), "_" + orgCode);

        return JsonResult.ok(result);
    }

    /**
     * 重大救援事件类型
     * @return JsonResult
     */
    @GetMapping("/getMajorRescueEventsCache")
    @ApiOperation("重大救援事件类型")
    public JsonResult<MajorRescueEventsCache> getMajorRescueEventsCache() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();

        MajorRescueEventsCache result =
                RedisCacheConvertUtils.getCacheWithSuffix(() ->
                        RedisCacheConvertUtils.getCache(MajorRescueEventsCache.class), "_" + orgCode);

        return JsonResult.ok(result);
    }

    /**
     * 事件车辆类型构成
     * @return JsonResult
     */
    @GetMapping("/getAccidentCountByCarCache")
    @ApiOperation("事件车辆类型构成")
    public JsonResult<AccidentCountByCarCache> getAccidentCountByCarCache() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();

        AccidentCountByCarCache result =
                RedisCacheConvertUtils.getCacheWithSuffix(() ->
                        RedisCacheConvertUtils.getCache(AccidentCountByCarCache.class), "_" + orgCode);

        return JsonResult.ok(result);
    }

    /**
     * 频发路段统计
     * @return JsonResult
     */
    @GetMapping("/getFrequentSectionCountCache")
    @ApiOperation("频发路段统计")
    public JsonResult<FrequentSectionCountCache> getFrequentSectionCountCache() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();

        FrequentSectionCountCache result =
                RedisCacheConvertUtils.getCacheWithSuffix(() ->
                        RedisCacheConvertUtils.getCache(FrequentSectionCountCache.class), "_" + orgCode);

        return JsonResult.ok(result);
    }

}
