package com.kingroad.brainui.pc.bigscreen.controller;

import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.pc.bigscreen.client.IMaintainCloudApi;
import com.kingroad.brainui.pc.bigscreen.service.IMaintainCloudService;
import com.kingroad.brainui.pc.cacheentity.basics.*;
import com.kingroad.brainui.pc.cacheentity.basics.inside.*;
import com.kingroad.brainui.pc.electromechanical.dto.ElectromechanicalPointDto;
import com.kingroad.brainui.pc.maintain.dto.MaintainDto;
import com.kingroad.brainui.pc.maintain.service.MaintainService;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/**
 * 大屏养护云
 *
 * @author xlb
 * @date 2022-06-25
 */
@Slf4j
@Api(tags = "大屏养护云")
@RestController
@RequestMapping("bigScreen/maintain")
public class MaintainCloudController {

    @Resource
    private PermissionService permissionService;

    @Resource
    private MaintainService maintainService;

    @Resource
    private IMaintainCloudService maintainCloudService;

    @Resource
    private IMaintainCloudApi maintainCloudApi;

    @Resource
    private Environment env;

    @GetMapping("/getConstruct")
    @ApiOperation("养护施工")
    public JsonResult<MaintainConstructionCache> getConstruct() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        List<String> sectionCodeList = Arrays.asList(permissionInfo.getSectionCode().split(","));

        MaintainConstructionCache result = maintainCloudService.getConstructCache(sectionCodeList);

        return JsonResult.ok(result);
    }

    @GetMapping("/getPlan")
    @ApiOperation("养护方案金额分布")
    public JsonResult<?> getPlan() {
        PermissionDto permissionInfo = this.permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();
        JSONObject plan = this.maintainCloudService.getPlan(orgCode);
        return JsonResult.ok(plan);
    }

    @GetMapping("/getInvestment")
    @ApiOperation("历史(年度)养护投入")
    public JsonResult<List<InvestmentInfoDto>> getInvestment(){
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();

        Map<String, List<InvestmentInfoDto>> cacheWithSuffix = RedisCacheConvertUtils.getCacheWithSuffix(() -> RedisCacheConvertUtils.getCacheListToMap(InvestmentInfoDto.class), "_" + orgCode);
        List<InvestmentInfoDto> resultList = cacheWithSuffix.get(orgCode);
        resultList.sort((Comparator.comparingInt(o -> Integer.parseInt(o.getYear()))));

        return JsonResult.ok(resultList);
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
                    /*
                     * 测试环境临时替换
                     */
                    if(StrUtil.isNotEmpty(url))
                    {
                        String tRepBf = env.getProperty("tunnel.replace.bf");
                        String tRepAf = env.getProperty("tunnel.replace.af");
                        if(StrUtil.isNotEmpty(tRepBf) && StrUtil.isNotEmpty(tRepAf) && url.contains(tRepBf))
                        {
                            url = url.replace(tRepBf, tRepAf);
                        }
                    }
                }
            }
        }
        return JsonResult.ok(url);
    }

    @GetMapping("/getMapPoint")
    @ApiOperation("获取地图坐标")
    public JsonResult<List<JSONObject>> getMapPoint() {
        List<JSONObject> result = new ArrayList<>();
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        // 作业点信息
        List<JSONObject> cacheList = maintainCloudService.getSmoJobs(permissionInfo.getSectionCode());

        /*
         * 故障分组信息
         */
        HitchAndGroupDetailInfoCache hitchAndGroupDetailInfoCache = maintainCloudService.getHitchAndGroupDetailInfoCache(permissionInfo.getOrgCode());
        List<GroupDto> group = hitchAndGroupDetailInfoCache.getGroup();

        List<String> sectionCodeList = Arrays.asList(permissionInfo.getSectionCode().split(","));
        // 故障点采用《机电详细信息-/electromechanical/detail》中的故障点
        List<ElectromechanicalPointDto> hitch = maintainCloudService.getFaultDto(permissionInfo.getOrgLevel(), sectionCodeList);
        // 病害信息
        List<DiseaseCache> diseaseCacheList = maintainCloudService.getDiseaseCache(sectionCodeList);

        // 巡查车辆
        List<JSONObject> xjCars = maintainCloudService.getXjCars();


        AtomicReference<JSONObject> json = new AtomicReference<>(new JSONObject());
        cacheList.stream()
                .filter(consDataDto -> ObjectUtils.isNotEmpty(consDataDto.getString("id")))
                .forEach(consDataDto -> {
                    json.set(new JSONObject());
                    json.get().put("id", consDataDto.getString("id"));
                    json.get().put("longitude", consDataDto.getBigDecimal("jobStartLng"));
                    json.get().put("latitude", consDataDto.getBigDecimal("jobStartLat"));
                    json.get().put("name", consDataDto.getString("name"));
                    json.get().put("type", "1");
                    json.get().put("subType", consDataDto.getString("type"));
                    result.add(json.get());
                });
        hitch.stream()
                .filter(faultDto -> ObjectUtils.isNotEmpty(faultDto.getBreakdownId()))
                .forEach(faultDto -> {
                    json.set(new JSONObject());
                    json.get().put("id", faultDto.getBreakdownId());
                    json.get().put("longitude", faultDto.getLongitude());
                    json.get().put("latitude", faultDto.getLatitude());
                    json.get().put("name", faultDto.getDeviceName());
                    json.get().put("type", "2");
                    json.get().put("level", faultDto.getLevel());
                    result.add(json.get());
                });
        group.stream()
                .filter(groupDto -> ObjectUtils.isNotEmpty(groupDto.getId()))
                .filter(groupDto -> ObjectUtils.isNotEmpty(groupDto.getLongitude()))
                .filter(groupDto -> ObjectUtils.isNotEmpty(groupDto.getLatitude()))
                .forEach(groupDto -> {
                    json.set(new JSONObject());
                    json.get().put("id", groupDto.getId());
                    json.get().put("longitude", groupDto.getLongitude());
                    json.get().put("latitude", groupDto.getLatitude());
                    json.get().put("name", groupDto.getGroupName());
                    json.get().put("type", "3");
                    result.add(json.get());
                });
        diseaseCacheList.stream()
                .filter(diseaseCache -> ObjectUtils.isNotEmpty(diseaseCache.getId()))
                .forEach(diseaseCache -> {
                    json.set(new JSONObject());
                    json.get().put("id", diseaseCache.getId());
                    json.get().put("longitude", diseaseCache.getLongitude());
                    json.get().put("latitude", diseaseCache.getLatitude());
                    json.get().put("name", diseaseCache.getType());
                    json.get().put("type", "4");
                    result.add(json.get());
                });
        xjCars.stream()
                .filter(j -> ObjectUtils.isNotEmpty(j.getString("patrolCar")))
                .forEach(j -> {
                    json.set(new JSONObject());
                    json.get().put("id", j.getString("patrolCar"));
                    json.get().put("longitude", j.getBigDecimal("longitude"));
                    json.get().put("latitude", j.getBigDecimal("latitude"));
                    json.get().put("name", j.getString("patrolCar"));
                    json.get().put("type", "5");
                    result.add(json.get());
                });
        return JsonResult.ok(result);
    }

    @GetMapping("/getMapPointInfo/{id}/{type}")
    @ApiOperation("获取地图坐标详细信息")
    public JsonResult<JSONObject> getMapPointInfo(@ApiParam("id: 坐标id, type: 坐标类型") @PathVariable String id, @PathVariable String type) {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        if (ElectromechanicalConstant.ONE.equals(type)) {
            JSONObject smoJobInfo = maintainCloudService.getSmoJobInfo(id);
            if(null != smoJobInfo)
            {
                JSONObject jobInfo = smoJobInfo.getJSONObject("jobInfo");
                if(null != jobInfo && !jobInfo.isEmpty())
                {
                    return JsonResult.ok(smoJobInfo);
                }
            }
        }
        else if (ElectromechanicalConstant.TWO.equals(type)) {
            List<FaultDto> hitchList = maintainCloudService.getHitchAndGroupDetailInfoCache(permissionInfo.getOrgCode()).getHitch();
            Optional<FaultDto> first = hitchList.stream().filter(hitch -> id.equals(hitch.getId())).findFirst();
            return first.map(faultDto -> JsonResult.ok(JSONObject.parseObject(JSONObject.toJSONString(faultDto)))).orElseGet(() -> JsonResult.error("坐标信息错误"));
        }
        else if (ElectromechanicalConstant.THREE.equals(type)) {
            List<GroupDto> groupList = maintainCloudService.getHitchAndGroupDetailInfoCache(permissionInfo.getOrgCode()).getGroup();
            Optional<GroupDto> first = groupList.stream().filter(group -> id.equals(group.getId())).findFirst();
            return first.map(groupDto -> JsonResult.ok(JSONObject.parseObject(JSONObject.toJSONString(groupDto)))).orElseGet(() -> JsonResult.error("坐标信息错误"));
        }
        else if (ElectromechanicalConstant.FOUR.equals(type)) {
            List<DiseaseCache> diseaseCacheList = maintainCloudService.getDiseaseCache(Arrays.asList(permissionInfo.getSectionCode().split(",")));
            Optional<DiseaseCache> first = diseaseCacheList.stream().filter(diseaseCache -> id.equals(diseaseCache.getId() + "")).findFirst();
            return first.map(diseaseCache -> JsonResult.ok(JSONObject.parseObject(JSONObject.toJSONString(diseaseCache)))).orElseGet(() -> JsonResult.error("坐标信息错误"));
        }
        else if (ElectromechanicalConstant.FIVE.equals(type)) {
            JSONObject json = maintainCloudService.getXjCar(id);
            if(null != json && !json.isEmpty())
            {
                return JsonResult.ok(json);
            }
        }
        return JsonResult.error("坐标信息错误");
    }

    @Deprecated
    @GetMapping("/getMaintainPatrolCache")
    @ApiOperation("日常巡查病害(new)")
    public JsonResult<MaintainConstructionCache> getMaintainPatrolCache() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String sectionCode = permissionInfo.getSectionCode();
        MaintainConstructionCache patrolCache = maintainCloudService.getNewMaintainPatrolCache(sectionCode);
        return JsonResult.ok(patrolCache);
    }

    @Deprecated
    @GetMapping("/getMaintainPatrolCacheMap")
    @ApiOperation("日常巡查地图")
    public JsonResult<?> getMaintainPatrolCacheMap() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String sectionCode = permissionInfo.getSectionCode();
        List<JSONObject> patrolDisease = maintainCloudService.getPatrolDisease(sectionCode);
        return JsonResult.ok(patrolDisease);
    }

    /**
     * 设备工单统计
     *
     * @param dateType Year-年、Month-月、Day-日、Week-近一周
     * @return json
     */
    @GetMapping("/getOrderStatistics/{dateType}")
    @ApiOperation("设备工单统计")
    public JsonResult<Object> getOrderStatistics(@ApiParam(name = "dateType", value = "Year:年,Month:月,Day:日,Week:近一周")@PathVariable String dateType)
    {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        List<OrderStatisticsCache> orderStatistics = maintainCloudService.getOrderStatistics(permissionInfo.getOrgCode(), dateType);
        return JsonResult.ok(orderStatistics);
    }

    /**
     * 设备维修统计
     *
     * @return json
     */
    @GetMapping("/getEquipmentMaintain")
    @ApiOperation("设备维修统计")
    public JsonResult<Object> getEquipmentMaintain()
    {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        MaintainCache maintainCache = maintainCloudService.getMaintainCache(permissionInfo.getOrgCode());
        return JsonResult.ok(maintainCache);
    }

    @GetMapping("/getMapDataStatistics")
    @ApiOperation("获取地图左上角统计数据")
    public JsonResult<JSONObject> getMapDataStatistics() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        // 当日查询覆盖率
        MaintainDto dto = maintainService.getBigScreenMaintainStatistics();
        String patrolCoverage = dto.getStatistics().getPatrolCoverage();
        patrolCoverage = patrolCoverage.replace("%","");
        // 近一周病害数
        List<String> sectionCodeList = Arrays.asList(permissionInfo.getSectionCode().split(","));
        MaintainPatrolCache maintainPatrolCache = maintainCloudService.getMaintainPatrolCache(sectionCodeList);
        Integer totalNums = maintainPatrolCache.getTotalNums();
        // 智慧施工作业处
        List<JSONObject> cacheList = maintainCloudService.getSmoJobs(permissionInfo.getSectionCode());
        AtomicInteger size = new AtomicInteger(0);
        cacheList.forEach(cache -> {
            if (ObjectUtils.isNotEmpty(cache.getString("id"))) {
                size.getAndIncrement();
            }
        });
        JSONObject json = new JSONObject();
        json.put("coverage", patrolCoverage);
        json.put("diseaseNums", totalNums);
        json.put("consNums", size.intValue());
        return JsonResult.ok(json);
    }

    /**
     * 日常养护管理
     */
    @GetMapping("/getMaintain")
    @ApiOperation("日常养护管理")
    public JsonResult<?> getMaintain() {
        return JsonResult.ok(maintainCloudService.getMaintains());
    }

    /**
     * 公路技术状况
     */
    @GetMapping("/getHighwayInfos")
    @ApiOperation("公路技术状况")
    public JsonResult<?> getHighwayInfos() {
        return JsonResult.ok(maintainCloudService.getHighwayInfos());
    }

    /**
     * 计划执行情况
     */
    @GetMapping("/getPlanExecuteInfos")
    @ApiOperation("计划执行情况")
    public JsonResult<?> getPlanExecuteInfos() {
        return JsonResult.ok(maintainCloudService.getPlanExecuteInfos());
    }

    /**
     * 作业安全管理
     */
    @GetMapping("/getSmoJobs")
    @ApiOperation("作业安全管理")
    public JsonResult<?> getSmoJobs() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        return JsonResult.ok(maintainCloudService.getSmoJob(permissionInfo.getSectionCode()));
    }

    /**
     * 作业点详情
     */
    @GetMapping("/getSmoJobInfo/{id}")
    @ApiOperation("作业安全详情")
    public JsonResult<?> getSmoJobInfo(@PathVariable String id) {
        return JsonResult.ok(maintainCloudService.getSmoJobInfo(id));
    }

    @GetMapping("/getDisasterCensuses")
    @ApiOperation("安全普查地图")
    public JsonResult<?> getDisasterCensuses() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        List<JSONObject> disasterCensuses = maintainCloudService.getDisasterCensuses(permissionInfo);
        return JsonResult.ok(disasterCensuses);
    }

    @GetMapping("/getDisasterCensusesStatis")
    @ApiOperation("安全普查统计")
    public JsonResult<?> getDisasterCensusesStatistics() {
        JSONObject disasterCensuses = maintainCloudService.getDisasterCensusesStatistics();
        return JsonResult.ok(disasterCensuses);
    }

    @GetMapping("/getDisasterCensus/{id}")
    @ApiOperation("安全普查详情")
    public JsonResult<?> getDisasterCensus(@PathVariable String id) {
        JSONObject disasterCensus = maintainCloudService.getDisasterCensus(id);
        return JsonResult.ok(disasterCensus);
    }

    @GetMapping("/getRoadConditions")
    @ApiOperation("道路技术状况")
    public JsonResult<?> getRoadConditions() {
        return JsonResult.ok(maintainCloudService.getRoadConditions());
    }

    @GetMapping("/getMilageGlzx")
    @ApiOperation("管辖里程")
    public JsonResult<?> getMilageGlzx() {
        return JsonResult.ok(maintainCloudService.getMilageGlzx());
    }

    @GetMapping("/getBridgeInfos")
    @ApiOperation("养护桥梁信息")
    public JsonResult<?> getBridgeInfos() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        List<String> sectionCodeList = Arrays.asList(permissionInfo.getSectionCode().split(","));
        return JsonResult.ok(maintainCloudService.getBridgeInfos(sectionCodeList));
    }

    @GetMapping("/getBridgeInfo/{keyCode}")
    @ApiOperation("养护桥梁信息")
    public JsonResult<?> getBridgeInfo(@PathVariable String keyCode) {
        return JsonResult.ok(maintainCloudService.getBridgeInfo(keyCode));
    }

    @GetMapping("/getTunnels")
    @ApiOperation("养护隧道信息")
    public JsonResult<?> getTunnels() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        List<String> sectionCodeList = Arrays.asList(permissionInfo.getSectionCode().split(","));
        return JsonResult.ok(maintainCloudService.getTunnels(sectionCodeList));
    }

    @GetMapping("/getTunnel/{keyCode}")
    @ApiOperation("养护隧道信息")
    public JsonResult<?> getTunnel(@PathVariable String keyCode) {
        return JsonResult.ok(maintainCloudService.getTunnel(keyCode));
    }

    @GetMapping("/getMaintainStatistics")
    @ApiOperation("公路技术状况统计")
    public JsonResult<?> getMaintainStatistics() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        return JsonResult.ok(maintainCloudService.getMaintainStatistics(permissionInfo.getOrgCode()));
    }

    @GetMapping({"/getSmoJobMap"})
    @ApiOperation("pc养护智慧作业地图")
    public JsonResult<?> getSmoJobMap() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        return JsonResult.ok(this.maintainCloudService.getSmoJobMap(permissionInfo.getSectionCode()));
    }

    /*
     * 机电相关
     */

    @GetMapping("/getSpecialStatistical")
    @ApiOperation("机电专项统计")
    public JsonResult<List<SpecialDetailDto>> getSpecialStatistical(){
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();

        EquipmentSpecialCache cacheWithSuffix = RedisCacheConvertUtils.getCacheWithSuffix(() ->
                RedisCacheConvertUtils.getCache(EquipmentSpecialCache.class), "_" + orgCode);
        List<SpecialDetailDto> resultList = cacheWithSuffix.getSpecialStatistical();
        resultList.sort((Comparator.comparingInt(o -> Integer.parseInt(o.getYear()))));
        return JsonResult.ok(resultList);
    }

    @GetMapping("/getDailyFundStatistical")
    @ApiOperation("机电日常资金统计")
    public JsonResult<DailyFundStatisticCache> getDailyFundStatistical(){
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();

        DailyFundStatisticCache result = RedisCacheConvertUtils.getCacheWithSuffix(() ->
                RedisCacheConvertUtils.getCache(DailyFundStatisticCache.class), "_" + orgCode);
        result.getFundStatistical().sort(Comparator.comparingInt(o -> Integer.parseInt(o.getDateTime().replace("月", ""))));
        return JsonResult.ok(result);
    }

    @GetMapping("/getJdyhStatisDataCache")
    @ApiOperation("机电养护")
    public JsonResult<JdyhStatisDataCache> getJdyhStatisDataCache() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        JdyhStatisDataCache jdyhStatisDataCache = maintainCloudService.getJdyhStatisDataCache(permissionInfo.getOrgCode());
        return JsonResult.ok(jdyhStatisDataCache);
    }

    @GetMapping("/getSpecialProjectInfoCache")
    @ApiOperation("机电专项管理")
    public JsonResult<List<SpecialProjectDto>> getSpecialProjectInfoCache() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        List<SpecialProjectDto> cacheList = maintainCloudService.getSpecialProjectInfoCache(permissionInfo.getOrgCode());
        return JsonResult.ok(cacheList);
    }

    @GetMapping("/getMonthlyPatrolAndHitchCache")
    @ApiOperation("机电日常管理")
    public JsonResult<MonthlyPatrolAndHitchCache> getMonthlyPatrolAndHitchCache() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        MonthlyPatrolAndHitchCache monthlyPatrolAndHitchCache = maintainCloudService.getMonthlyPatrolAndHitchCache(permissionInfo.getOrgCode());
        return JsonResult.ok(monthlyPatrolAndHitchCache);
    }

    @GetMapping("/getFundInvestCache")
    @ApiOperation("机电资金管理")
    public JsonResult<FundInvestCache> getFundInvestCache() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        FundInvestCache fundInvestCache = maintainCloudService.getFundInvestCache(permissionInfo.getOrgCode());
        return JsonResult.ok(fundInvestCache);
    }

    @GetMapping("/getEnergyConsumptionCache")
    @ApiOperation("机电能耗管理")
    public JsonResult<List<EnergyDto>> getEnergyConsumptionCache() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        List<EnergyDto> cacheList = maintainCloudService.getEnergyConsumptionCache(permissionInfo.getOrgCode());
        return JsonResult.ok(cacheList);
    }

    @GetMapping("/getInfrastructureWarn")
    @ApiOperation("监测预警")
    public JsonResult<Collection<?>> getInfrastructureWarn() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        Collection<?> cacheList = maintainCloudService.getInfrastructureWarn(permissionInfo);
        return JsonResult.ok(cacheList);
    }

    @GetMapping("/getDisasterSection")
    @ApiOperation("灾害路段及山洪淹没区风险路段地图")
    public JsonResult<?> getDisasterSection() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        List<JSONObject> disasterCensuses = maintainCloudService.getDisasterSection(permissionInfo);
        return JsonResult.ok(disasterCensuses);
    }

}