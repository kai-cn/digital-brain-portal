package com.kingroad.brainui.pc.bigScreen.controller;

import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.pc.cacheEntity.basics.*;
import com.kingroad.brainui.pc.cacheEntity.basics.inside.CarStatistics;
import com.kingroad.brainui.pc.cacheEntity.basics.inside.PersonStatics;
import com.kingroad.brainui.pc.cacheEntity.basics.inside.StagnationPointInfo;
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

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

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

        ManagementMileageCache result = RedisCacheConvertUtils.getCacheWithSuffix(() -> RedisCacheConvertUtils.getCache(ManagementMileageCache.class), "_" + orgCode);
//        ManagementMileageCache result = new ManagementMileageCache("5457.8","2909.3","2548.5","53:47");
        return JsonResult.ok(result);
    }

    @GetMapping("/getRescueTeam")
    @ApiOperation("救援大队")
    public JsonResult<RescueTeamCache> getRescueTeam() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();

        RescueTeamCache result = RedisCacheConvertUtils.getCacheWithSuffix(() -> RedisCacheConvertUtils.getCache(RescueTeamCache.class), "_" + orgCode);
//        RescueTeamCache result = new RescueTeamCache("14","49","47","96");
        return JsonResult.ok(result);
    }

    @GetMapping("/getStandbyCarAndPerson")
    @ApiOperation("待命人车")
    public JsonResult<StandbyCarAndPersonCache> getStandbyCarAndPerson() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();

        StandbyCarAndPersonCache result = RedisCacheConvertUtils.getCacheWithSuffix(() -> RedisCacheConvertUtils.getCache(StandbyCarAndPersonCache.class), "_" + orgCode);
//        StandbyCarAndPersonCache result = new StandbyCarAndPersonCache("14","49","47","96","2022-05-19");
        return JsonResult.ok(result);
    }

    @GetMapping("/getRescuePersonComposition")
    @ApiOperation("救援人员构成")
    public JsonResult<RescuePersonCompositionCache> getRescuePersonComposition() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();

        RescuePersonCompositionCache cacheWithSuffix = RedisCacheConvertUtils.getCacheWithSuffix(() -> RedisCacheConvertUtils.getCache(RescuePersonCompositionCache.class), "_" + orgCode);

        List<PersonStatics> personStaticsList = new ArrayList<>();
        personStaticsList.add(new PersonStatics("1","司机","127"));
        personStaticsList.add(new PersonStatics("2","调度员","92"));
        personStaticsList.add(new PersonStatics("3","救援员","92"));
        personStaticsList.add(new PersonStatics("4","救援辅助人员","238"));

        RescuePersonCompositionCache result = new RescuePersonCompositionCache();
        result.setPersonStatisticsList(personStaticsList);
        return JsonResult.ok(cacheWithSuffix);
    }

    @GetMapping("/getRescueCarComposition")
    @ApiOperation("救援车辆构成")
    public JsonResult<RescueCarCompositionCache> getRescueCarComposition() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();

        RescueCarCompositionCache cacheWithSuffix = RedisCacheConvertUtils.getCacheWithSuffix(() -> RedisCacheConvertUtils.getCache(RescueCarCompositionCache.class), "_" + orgCode);

        List<CarStatistics> carStatisticsList = new ArrayList<>();
        carStatisticsList.add(new CarStatistics("46","216","21.2%","1","3吨折叠式平板清障车"));
        carStatisticsList.add(new CarStatistics("106","216","49.1%","2","3吨折叠式拖车"));
        carStatisticsList.add(new CarStatistics("64","216","29.6%","3","3吨折叠式抢修车"));

        RescueCarCompositionCache result = new RescueCarCompositionCache();
        result.setCarStatisticsList(carStatisticsList);
        return JsonResult.ok(cacheWithSuffix);
    }

    @GetMapping("/getRescueWorkOrderCondition")
    @ApiOperation("救援工单概况")
    public JsonResult<RescueWorkOrderConditionCache> getRescueWorkOrderCondition() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();

        RescueWorkOrderConditionCache cache = RedisCacheConvertUtils.getCacheWithSuffix(() -> RedisCacheConvertUtils.getCache(RescueWorkOrderConditionCache.class), "_" + orgCode);
        List<StagnationPointInfo> statisticsByYears = cache.getStatisticsByYears();
        List<StagnationPointInfo> statisticsByMonths = cache.getStatisticsByMonths();
        List<StagnationPointInfo> statisticsByDays = cache.getStatisticsByDays();

        String strId = UUID.randomUUID().toString();
        String strId2 = UUID.randomUUID().toString();
        List<StagnationPointInfo> statisticsByYears1 = new ArrayList<>();
        statisticsByYears1.add(new StagnationPointInfo(strId,"赣州一级驻点","4623"));
        statisticsByYears1.add(new StagnationPointInfo(strId2,"九江一级驻点","7105"));
        List<StagnationPointInfo> statisticsByMonths1 = new ArrayList<>();
        statisticsByMonths1.add(new StagnationPointInfo(strId,"赣州一级驻点","764"));
        statisticsByMonths1.add(new StagnationPointInfo(strId2,"九江一级驻点","1354"));
        List<StagnationPointInfo> statisticsByDays1 = new ArrayList<>();
        statisticsByDays1.add(new StagnationPointInfo(strId,"赣州一级驻点","99"));
        statisticsByDays1.add(new StagnationPointInfo(strId2,"九江一级驻点","154"));
        RescueWorkOrderConditionCache result = new RescueWorkOrderConditionCache(statisticsByYears1,statisticsByMonths1,statisticsByDays1);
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
