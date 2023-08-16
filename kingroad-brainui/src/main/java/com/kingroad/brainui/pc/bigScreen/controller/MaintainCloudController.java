package com.kingroad.brainui.pc.bigScreen.controller;

import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.pc.bigScreen.client.IMaintainCloudApi;
import com.kingroad.brainui.pc.bigScreen.service.IMaintainCloudService;
import com.kingroad.brainui.pc.cacheEntity.basics.*;
import com.kingroad.brainui.pc.cacheEntity.basics.inside.*;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.*;

@Slf4j
@Api(tags = "大屏养护云")
@RestController
@RequestMapping("bigScreen/maintain")
public class MaintainCloudController {

    @Autowired
    private PermissionService permissionService;

    @Autowired
    private CacheUtil cacheUtil;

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
    public JsonResult<MaintainPlanCache> getPlan() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();

        MaintainPlanCache result = RedisCacheConvertUtils.getCacheWithSuffix(() ->
                RedisCacheConvertUtils.getCache(MaintainPlanCache.class), "_" + orgCode);

        return JsonResult.ok(result);
    }

    @GetMapping("/getInvestment")
    @ApiOperation("历史养护投入")
    public JsonResult<List<InvestmentInfoDto>> getInvestment(){
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();

        Map<String, List<InvestmentInfoDto>> cacheWithSuffix = RedisCacheConvertUtils.getCacheWithSuffix(() -> RedisCacheConvertUtils.getCacheListToMap(InvestmentInfoDto.class), "_" + orgCode);
        List<InvestmentInfoDto> resultList = cacheWithSuffix.get(orgCode);
        resultList.sort((Comparator.comparingInt(o -> Integer.parseInt(o.getYear()))));

        return JsonResult.ok(resultList);
    }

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

    @GetMapping("/getJdyhStatisDataCache")
    @ApiOperation("机电养护")
    public JsonResult<JdyhStatisDataCache> getJdyhStatisDataCache() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        JdyhStatisDataCache jdyhStatisDataCache = maintainCloudService.getJdyhStatisDataCache(permissionInfo.getOrgCode());
        return JsonResult.ok(jdyhStatisDataCache);
    }

    @GetMapping("/getSpecialProjectInfoCache")
    @ApiOperation("专项管理")
    public JsonResult<List<SpecialProjectDto>> getSpecialProjectInfoCache() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        List<SpecialProjectDto> cacheList = maintainCloudService.getSpecialProjectInfoCache(permissionInfo.getOrgCode());
        return JsonResult.ok(cacheList);
    }

    @GetMapping("/getMonthlyPatrolAndHitchCache")
    @ApiOperation("日常管理")
    public JsonResult<MonthlyPatrolAndHitchCache> getMonthlyPatrolAndHitchCache() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        MonthlyPatrolAndHitchCache monthlyPatrolAndHitchCache = maintainCloudService.getMonthlyPatrolAndHitchCache(permissionInfo.getOrgCode());
        return JsonResult.ok(monthlyPatrolAndHitchCache);
    }

    @GetMapping("/getFundInvestCache")
    @ApiOperation("资金管理")
    public JsonResult<FundInvestCache> getFundInvestCache() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        FundInvestCache fundInvestCache = maintainCloudService.getFundInvestCache(permissionInfo.getOrgCode());
        return JsonResult.ok(fundInvestCache);
    }

    @GetMapping("/getEnergyConsumptionCache")
    @ApiOperation("能耗管理")
    public JsonResult<List<EnergyDto>> getEnergyConsumptionCache() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        List<EnergyDto> cacheList = maintainCloudService.getEnergyConsumptionCache(permissionInfo.getOrgCode());
        return JsonResult.ok(cacheList);
    }

    @GetMapping("/getGisMapInfoCache")
    @ApiOperation("GIS地图数据缓存")
    public JsonResult<Map<String, Object>> getGisMapInfoCache() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        List<ConsDataDto> cacheList = maintainCloudService.getConstructionLocationCache(permissionInfo.getOrgCode());
        HitchAndGroupDetailInfoCache hitchAndGroupDetailInfoCache = maintainCloudService.getHitchAndGroupDetailInfoCache(permissionInfo.getOrgCode());
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("constructionLocationCache", cacheList);
        map.put("hitchAndGroupDetailInfoCache", hitchAndGroupDetailInfoCache);
        return JsonResult.ok(map);
    }

    @GetMapping("/getMaintainPatrolCache")
    @ApiOperation("日常巡查信息数据缓存")
    public JsonResult<MaintainPatrolCache> getMaintainPatrolCache() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        List<String> sectionCodeList = Arrays.asList(permissionInfo.getSectionCode().split(","));
        MaintainPatrolCache maintainPatrolCache = maintainCloudService.getMaintainPatrolCache(sectionCodeList);
        return JsonResult.ok(maintainPatrolCache);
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
}
