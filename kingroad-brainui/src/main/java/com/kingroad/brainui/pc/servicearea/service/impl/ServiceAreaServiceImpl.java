package com.kingroad.brainui.pc.servicearea.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.enums.ServiceAreaEvaluateTypeEnum;
import com.kingroad.brainui.pc.cacheEntity.servicearea.ServiceAreaEvaluate;
import com.kingroad.brainui.pc.cacheEntity.servicearea.ServiceAreaFlowRankDetail;
import com.kingroad.brainui.pc.cacheEntity.servicearea.ServiceAreaInfo;
import com.kingroad.brainui.pc.cacheEntity.servicearea.ServiceAreaRevenue;
import com.kingroad.brainui.pc.constant.ServiceAreaConstant;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.pc.servicearea.dto.*;
import com.kingroad.brainui.pc.servicearea.service.*;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import com.kingroad.brainui.utils.ReflectBeanUtil;
import com.kingroad.brainui.web.brief.dto.FlowListService;
import com.kuiren.common.util.copy.BeanCopyUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

/**
 * @author yf
 * @date 2021/12/15
 */
@Slf4j
@Service
public class ServiceAreaServiceImpl implements ServiceAreaService {

    @Autowired
    private ServiceAreaWarnService serviceAreaWarnService;
    @Autowired
    private ServiceAreaVehicleService serviceAreaVehicleService;
    @Autowired
    private ServiceAreaRevenueService serviceAreaRevenueService;
    @Autowired
    private ServiceAreaEvaluateService serviceAreaEvaluateService;
    @Autowired
    private ServiceAreaEnergyService serviceAreaEnergyService;
    @Autowired
    private PermissionService permissionService;

    @Autowired
    private CacheUtil cache;


    @Override
    public ServiceAreaTotalWarnDto getServiceAreaWarnList() {
        return this.serviceAreaWarnService.getServiceAreaWarnList();
    }

    @Override
    public List<ServiceAreaRevenueDto> getServiceAreaRevenueList() {
        return this.serviceAreaRevenueService.getServiceAreaRevenueList();
    }

    @Override
    public List<ServiceAreaEvaluateDto> getServiceAreaEvaluateList() {
        return this.serviceAreaEvaluateService.getServiceAreaEvaluateList();
    }

    @Override
    public ServiceAreaTotalVehicleDto getServiceAreaVehicleList() {
        return this.serviceAreaVehicleService.getServiceAreaVehicleList();
    }

    @Override
    public ServiceAreaTotalRevenueDto getServiceAreaTotalRevenue() {
        return this.serviceAreaRevenueService.getServiceAreaTotalRevenue();
    }

    @Override
    public ServiceAreaTotalEvaluateDto getServiceAreaTotalEvaluate() {
        return this.serviceAreaEvaluateService.getServiceAreaTotalEvaluate();
    }

    @Override
    public ServiceAreaTotalEnergyDto getServiceAreaTotalEnergy() {
        return this.serviceAreaEnergyService.getServiceAreaTotalEnergy();
    }

    @Override
    public ServiceAreaMainBoardVo mainBoard() {
        String orgLevel = permissionService.getPermissionInfo().getOrgLevel();
        ServiceAreaMainBoardVo serviceAreaMainBoardVo = new ServiceAreaMainBoardVo();
        // 获取服务区营收数据
        Map<String, ServiceAreaRevenue> serviceAreaRevenueMap = RedisCacheConvertUtils.getCacheToMap(ServiceAreaRevenue.class);
        // 获取服务器满意度数据
        JSONObject evaluateJsonObject = RedisCacheConvertUtils.getCacheJsonObject(ElectromechanicalConstantPC.CACHE_SERVICE_EVALUATE);
        // 获取服务器预警状态数据
        JSONObject cacheJsonObject = RedisCacheConvertUtils.getCacheJsonObject(ElectromechanicalConstantPC.CACHE_SERVICE_STATUS);
        // 服务区当日车流量排名
        JSONObject rankingObject = RedisCacheConvertUtils.getCacheJsonObject(ElectromechanicalConstantPC.CACHE_SERVICE_DAY_CAR_FLOW_RANK_SECTION);
        // 查询服务区基础信息
        Map<String, ServiceAreaInfo> serviceAreaInfoMap = RedisCacheConvertUtils.getCacheToMap(ServiceAreaInfo.class);
        if (MapUtil.isEmpty(serviceAreaInfoMap)) {
            return serviceAreaMainBoardVo;
        }
        Map<String, List<ServiceAreaMainBoardDto>> map = new HashMap<>(16);
        serviceAreaInfoMap.forEach((key, value) -> {
            List<ServiceAreaMainBoardDto> list = new ArrayList<>();
            ServiceAreaMainBoardDto serviceAreaMainBoardDto = new ServiceAreaMainBoardDto();
            // 两客一危
            JSONObject jsonObject = RedisCacheConvertUtils.getCacheJsonObject(ElectromechanicalConstantPC.CACHE_SERVICE_AB_VEHICLE + key);
            // 预警状态
            Object statusObject = cacheJsonObject.get(value.getServiceCode());
            // 转成营收实体类
            ServiceAreaRevenue serviceAreaRevenue = serviceAreaRevenueMap.size() == 0 ? null : serviceAreaRevenueMap.get(value.getServiceCode());
            // 当日车流量排名
            JSONObject rankObject = rankingObject.getJSONObject(value.getServiceCode());
            Integer rankOfCarFlow = 0;
            if (orgLevel.equals("LW")) {
                rankOfCarFlow = rankObject.getInteger("flowRank_JT");
            } else if (orgLevel.equals("JT")) {
                rankOfCarFlow = rankObject.getInteger("flowRank_JT");
            } else if (orgLevel.equals("GY")) {
                rankOfCarFlow = rankObject.getInteger("flowRank_GY");
            } else if (orgLevel.equals("GLZX")) {
                rankOfCarFlow = rankObject.getInteger("flowRank_ZX");
            }
            rankOfCarFlow = rankOfCarFlow == null ? -1 : rankOfCarFlow.intValue();

            // 满意度对象
            ServiceAreaEvaluate serviceAreaEvaluate = null;
            JSONObject jsonObjectEvaluate = evaluateJsonObject.getJSONObject(value.getServiceCode());
            if (jsonObjectEvaluate != null && jsonObjectEvaluate.size() > 0) {
                serviceAreaEvaluate = jsonObjectEvaluate.toJavaObject(ServiceAreaEvaluate.class);
            }
            serviceAreaMainBoardDto.setWarnStatus(statusObject == null ? 0 : Integer.parseInt(String.valueOf(statusObject)));
            serviceAreaMainBoardDto.setVehicleStatus(jsonObject.size() > 0 ? 1 : 0);
            serviceAreaMainBoardDto.setCashYesterdayRank(serviceAreaRevenue == null ? -1 : serviceAreaRevenue.getCashYesterdayRank());
            serviceAreaMainBoardDto.setSatisfaction(serviceAreaEvaluate == null ? "100%" : serviceAreaEvaluate.getSatisfaction());
            serviceAreaMainBoardDto.setServiceCode(value.getServiceCode());
            serviceAreaMainBoardDto.setOrgName(value.getOrgName());
            serviceAreaMainBoardDto.setDistrictName(value.getDistrictName());
            serviceAreaMainBoardDto.setCarFlowRank(rankOfCarFlow);
            serviceAreaMainBoardDto.setDirection(value.getDirection());
            serviceAreaMainBoardDto.setIdCard(value.getIdCard());
            serviceAreaMainBoardDto.setServiceName(value.getServiceName());
            serviceAreaMainBoardDto.setLatitude(value.getLatitude());
            serviceAreaMainBoardDto.setLongitude(value.getLongitude());
            serviceAreaMainBoardDto.setRankGy(serviceAreaRevenue == null ? 0 : serviceAreaRevenue.getRankGY());
            serviceAreaMainBoardDto.setRankJt(serviceAreaRevenue == null ? 0 : serviceAreaRevenue.getRankJT());
            serviceAreaMainBoardDto.setRankZx(serviceAreaRevenue == null ? 0 : serviceAreaRevenue.getRankZX());

            Double satisfaction = null;
            if (serviceAreaEvaluate != null && !StrUtil.isEmpty(serviceAreaEvaluate.getSatisfaction())) {
                satisfaction = Double.parseDouble(serviceAreaEvaluate.getSatisfaction().substring(0, serviceAreaEvaluate.getSatisfaction().indexOf("%")));
            }
            serviceAreaMainBoardDto.setSatisfactionType(ServiceAreaEvaluateTypeEnum.getSatisfactionType(satisfaction));
            list.add(serviceAreaMainBoardDto);

            // 存放服务区对应的上下行数据
            if (!map.containsKey(value.getServiceCode())) {
                map.put(value.getServiceCode(), list);
            } else {
                // 将同一个服务区编码的 数据放入map中
                List<ServiceAreaMainBoardDto> serviceAreaMainBoardDtos = map.get(value.getServiceCode());
                serviceAreaMainBoardDtos.add(serviceAreaMainBoardDto);
                map.put(value.getServiceCode(), serviceAreaMainBoardDtos);
            }
        });

        AtomicReference<Integer> warnAtomic = new AtomicReference<>(0);
        AtomicReference<Integer> vehicleAtomic = new AtomicReference<>(0);
        List<ServiceAreaMainBoardDto> serviceAreaMainBoard = this.getServiceAreaMainBoard(map, warnAtomic, vehicleAtomic);

        serviceAreaMainBoardVo.setServiceAreaMainBoardDtoList(serviceAreaMainBoard);
        serviceAreaMainBoardVo.setVehicleCount(vehicleAtomic.get());
        serviceAreaMainBoardVo.setWarnCount(warnAtomic.get());
        serviceAreaMainBoardVo.setTotalCount(serviceAreaMainBoard.size());
        return serviceAreaMainBoardVo;
    }

    @Override
    public ServiceAreaRightBoardDto rightBoard() {
        ServiceAreaRightBoardDto serviceAreaRightBoard = new ServiceAreaRightBoardDto();
        // 营收
        ServiceAreaTotalRevenueDto serviceAreaTotalRevenue = this.getServiceAreaTotalRevenue();
        if (!BeanUtil.isEmpty(serviceAreaTotalRevenue)) {
            serviceAreaRightBoard.setServiceAreaTotalRevenue(serviceAreaTotalRevenue);
        } else {
            serviceAreaTotalRevenue = new ServiceAreaTotalRevenueDto();
            serviceAreaTotalRevenue.setTotalRevenue(new BigDecimal("0.00"));
            serviceAreaRightBoard.setServiceAreaTotalRevenue(serviceAreaTotalRevenue);
        }
        // 能源
        ServiceAreaTotalEnergyDto serviceAreaEnergy = this.getServiceAreaTotalEnergy();
        if (!BeanUtil.isEmpty(serviceAreaEnergy)) {
            serviceAreaRightBoard.setServiceAreaTotalEnergy(serviceAreaEnergy);
        }
        // 满意度及投诉
        ServiceAreaTotalEvaluateDto serviceAreaEvaluate = this.getServiceAreaTotalEvaluate();
        if (!BeanUtil.isEmpty(serviceAreaEvaluate)) {
            serviceAreaRightBoard.setServiceAreaTotalEvaluate(serviceAreaEvaluate);
        }
        return serviceAreaRightBoard;
    }

    @Override
    public ServiceAreaStatisticsDto getServiceAreaStatistics() {
        ServiceAreaStatisticsDto serviceAreaStatisticsDto = new ServiceAreaStatisticsDto();
        ServiceAreaTotalWarnDto serviceAreaWarnList = this.getServiceAreaWarnList();
        if (!BeanUtil.isEmpty(serviceAreaWarnList)) {
            serviceAreaStatisticsDto.setServiceAreaTotalWarnDto(serviceAreaWarnList);
        }
        ServiceAreaTotalVehicleDto serviceAreaVehicleList = this.getServiceAreaVehicleList();
        if (!BeanUtil.isEmpty(serviceAreaVehicleList)) {
            serviceAreaStatisticsDto.setServiceAreaTotalVehicleDto(serviceAreaVehicleList);
        }
        return serviceAreaStatisticsDto;
    }

    @Override
    public List<ServiceAreaRandDto> getServiceAreaRandList(String type) {

        List<ServiceAreaRandDto> serviceAreaRandDtoList = new LinkedList<>();

        switch (type) {

            case "Revenue" :

                List<ServiceAreaRevenueDto> serviceAreaRevenueDtoList = this.serviceAreaRevenueService.getServiceAreaRevenueList();

                for (ServiceAreaRevenueDto serviceAreaRevenueDto : serviceAreaRevenueDtoList) {

                    ServiceAreaRandDto serviceAreaRandDto = new ServiceAreaRandDto();

                    serviceAreaRandDto.setName(serviceAreaRevenueDto.getServiceName());
                    serviceAreaRandDto.setValue(serviceAreaRevenueDto.getCashYesterday() != null ? new BigDecimal(serviceAreaRevenueDto.getCashYesterday().toString()) : BigDecimal.ZERO);

                    serviceAreaRandDtoList.add(serviceAreaRandDto);
                }

                break;

            case "Evaluate" :

                List<ServiceAreaEvaluateDto> serviceAreaEvaluateDtoList = this.serviceAreaEvaluateService.getServiceAreaEvaluateList();

                for (ServiceAreaEvaluateDto serviceAreaEvaluateDto : serviceAreaEvaluateDtoList) {

                    ServiceAreaRandDto serviceAreaRandDto = new ServiceAreaRandDto();

                    serviceAreaRandDto.setName(serviceAreaEvaluateDto.getServiceName());
                    serviceAreaRandDto.setValue(serviceAreaEvaluateDto.getSatisfaction() != null ? new BigDecimal(serviceAreaEvaluateDto.getSatisfaction().replace("%", "")) : BigDecimal.ZERO);

                    serviceAreaRandDtoList.add(serviceAreaRandDto);
                }

                break;

            case "Flow" :

                JSONArray serviceFlowList = cache.getJsonArrByHashCache(ElectromechanicalConstant.CACHE_FLOW_BULLETIN, "serviceFlowList");
                if (serviceFlowList != null && !serviceFlowList.isEmpty()) {

                    List<FlowListService> flowListServiceList = serviceFlowList.toJavaList(FlowListService.class);

                    for (FlowListService flowListService : flowListServiceList) {

                        ServiceAreaRandDto serviceAreaRandDto = new ServiceAreaRandDto();

                        serviceAreaRandDto.setName(flowListService.getServiceName());
                        serviceAreaRandDto.setValue(new BigDecimal(flowListService.getFlow()));

                        serviceAreaRandDtoList.add(serviceAreaRandDto);
                    }
                }

                break;
        }

        return serviceAreaRandDtoList.stream().filter(selector -> StringUtils.isNotBlank(selector.getName())).sorted(Comparator.comparing(ServiceAreaRandDto::getValue).reversed()).collect(Collectors.toList());
    }


    /**
     * 获取主页面板数据
     *
     * @return 主页数据集合
     */
    private List<ServiceAreaMainBoardDto> getServiceAreaMainBoard(Map<String, List<ServiceAreaMainBoardDto>> map, AtomicReference<Integer> warnAtomic, AtomicReference<Integer> vehicleAtomic) {
        List<ServiceAreaMainBoardDto> serviceAreaMainBoardDtos = new ArrayList<>();
        map.keySet().stream().map(map::get).forEach(serviceAreaMainBoardList -> {
            ServiceAreaMainBoardDto serviceAreaMainBoardDto = new ServiceAreaMainBoardDto();
            serviceAreaMainBoardList.forEach(v -> {
                if (ServiceAreaConstant.PARAM_1.equals(v.getDirection())) {
                    if (serviceAreaMainBoardDto.getWarnStatus() != null) {
                        v.setWarnStatus(serviceAreaMainBoardDto.getWarnStatus());
                    }
                    if (serviceAreaMainBoardDto.getVehicleStatus() != null) {
                        v.setVehicleStatus(serviceAreaMainBoardDto.getVehicleStatus());
                    }
                    BeanCopyUtil.copyProperties(v, serviceAreaMainBoardDto);
                } else {
                    if (v.getWarnStatus() > 0) {
                        serviceAreaMainBoardDto.setWarnStatus(v.getWarnStatus());
                    }
                    if (v.getVehicleStatus() > 0) {
                        serviceAreaMainBoardDto.setVehicleStatus(v.getVehicleStatus());
                    }
                }
            });

            if (!BeanUtil.isEmpty(serviceAreaMainBoardDto) && ServiceAreaConstant.PARAM_1.equals(serviceAreaMainBoardDto.getDirection())) {
                serviceAreaMainBoardDtos.add(serviceAreaMainBoardDto);
                if (serviceAreaMainBoardDto.getWarnStatus() > 0) {
                    warnAtomic.updateAndGet(v -> v + 1);
                }
                if (serviceAreaMainBoardDto.getVehicleStatus() != 0) {
                    vehicleAtomic.updateAndGet(v -> v + 1);
                }
            }
        });
        return serviceAreaMainBoardDtos;
    }

}
