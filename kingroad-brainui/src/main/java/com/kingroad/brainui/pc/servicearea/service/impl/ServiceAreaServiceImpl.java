package com.kingroad.brainui.pc.servicearea.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.enums.ServiceAreaEvaluateTypeEnum;
import com.kingroad.brainui.pc.cacheentity.servicearea.ServiceAreaEvaluate;
import com.kingroad.brainui.pc.cacheentity.servicearea.ServiceAreaInfo;
import com.kingroad.brainui.pc.cacheentity.servicearea.ServiceAreaRevenue;
import com.kingroad.brainui.pc.constant.ServiceAreaConstant;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.pc.servicearea.dto.*;
import com.kingroad.brainui.pc.servicearea.service.*;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import com.kingroad.brainui.utils.DateUtils;
import com.kingroad.brainui.web.brainFlowRank.client.BrainFlowRankClient;
import com.kingroad.brainui.web.brainFlowRank.dto.ResultListDto;
import com.kingroad.brainui.web.video.util.CameraSignUtils;
import com.kuiren.common.util.copy.BeanCopyUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.DateFormatUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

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

    @Resource
    private BrainFlowRankClient brainFlowRankClient;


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
//        JSONObject rankingObject = RedisCacheConvertUtils.getCacheJsonObject(ElectromechanicalConstantPC.CACHE_SERVICE_DAY_CAR_FLOW_RANK_SECTION);
        // 当日流量
        JSONObject cacheFlow = RedisCacheConvertUtils.getCacheJsonObject(ElectromechanicalConstant.SERVICE_AREA_DAY_NEW_FLOW);
        // 查询服务区基础信息
        Map<String, ServiceAreaInfo> serviceAreaInfoMap = RedisCacheConvertUtils.getCacheToMap(ServiceAreaInfo.class);
        if (MapUtil.isEmpty(serviceAreaInfoMap)) {
            return serviceAreaMainBoardVo;
        }
        Map<String, List<String>> codeWithService = getCodeWithService(serviceAreaInfoMap);
        Map<String, Integer> flowRankMap = getFlowRank(codeWithService, cacheFlow);

        JSONObject cacheRealTimeEvent = RedisCacheConvertUtils.getCacheJsonObject("CACHE_REAL_TIME_EVENT");
        List<String> closeSer = new ArrayList<>();
        if(null != cacheRealTimeEvent)
        {
            JSONArray closeService = cacheRealTimeEvent.getJSONArray("closeService");
            if(CollectionUtil.isNotEmpty(closeService))
            {
                for (int i = 0; i < closeService.size(); i++) {
                    JSONObject jsonObject = closeService.getJSONObject(i);
                    String name = jsonObject.getString("name");
                    if(!name.contains("服务区"))
                    {
                        name += "服务区";
                    }
                    closeSer.add(name);
                }
            }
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
            Integer flowRank = flowRankMap.get(value.getServiceCode());
//            JSONObject rankObject = rankingObject.getJSONObject(value.getServiceCode());
//            Integer rankOfCarFlow = 0;
//            if (orgLevel.equals("LW")) {
//                rankOfCarFlow = rankObject.getInteger("flowRank_JT");
//            } else if (orgLevel.equals("JT")) {
//                rankOfCarFlow = rankObject.getInteger("flowRank_JT");
//            } else if (orgLevel.equals("GY")) {
//                rankOfCarFlow = rankObject.getInteger("flowRank_GY");
//            } else if (orgLevel.equals("GLZX")) {
//                rankOfCarFlow = rankObject.getInteger("flowRank_ZX");
//            }
            Integer rankOfCarFlow = flowRank == null ? -1 : flowRank;

            // 满意度对象
            ServiceAreaEvaluate serviceAreaEvaluate = null;
            JSONObject jsonObjectEvaluate = evaluateJsonObject.getJSONObject(value.getServiceCode());
            if (jsonObjectEvaluate != null && jsonObjectEvaluate.size() > 0) {
                serviceAreaEvaluate = jsonObjectEvaluate.toJavaObject(ServiceAreaEvaluate.class);
            }
            if(closeSer.contains(value.getServiceName()))
            {
                serviceAreaMainBoardDto.setWarnStatus(1);
            }else {
                serviceAreaMainBoardDto.setWarnStatus(statusObject == null ? 0 : Integer.parseInt(String.valueOf(statusObject)));
            }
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
                TreeMap<String, Object> param = new TreeMap<>();
                param.put("type", "0");
                param.put("timeType", "0");
                param.put("time", DateUtils.parseDateToStr("yyyyMMdd", DateUtil.date()));
                JsonResult<List<ResultListDto>> result = sendPostGetList(param, "getServiceList", "服务区流量_列表",false,true);
                List<ResultListDto> data = result.getData();
                if(CollectionUtil.isNotEmpty(data)) {
                    for (ResultListDto datum : data) {
                        ServiceAreaRandDto serviceAreaRandDto = new ServiceAreaRandDto();

                        serviceAreaRandDto.setName(datum.getServiceName());
                        serviceAreaRandDto.setValue(new BigDecimal(datum.getFlow()));
                        serviceAreaRandDtoList.add(serviceAreaRandDto);
                    }
                }
                break;
            default:
                break;
        }

        return serviceAreaRandDtoList.stream().filter(selector -> StringUtils.isNotBlank(selector.getName())).sorted(Comparator.comparing(ServiceAreaRandDto::getValue).reversed()).collect(Collectors.toList());
    }

    private JsonResult<List<ResultListDto>> sendPostGetList(TreeMap<String, Object> param, String methodName, String msg, Boolean order, Boolean top){
        TreeMap<String, String> header = getSignHeader();
        // 加入签名
        CameraSignUtils.sign(header, param);
        try {
            // 发送请求
            JSONObject resource = null;
            switch (methodName) {
                case "getSectionList":
                    resource = brainFlowRankClient.getSectionList(header,param);
                    break;
                case "getBoundaryList":
                    resource = brainFlowRankClient.getBoundaryList(header,param);
                    break;
                case "getTollList":
                    resource = brainFlowRankClient.getTollList(header,param);
                    break;
                case "getServiceList":
                    resource = brainFlowRankClient.getServiceList(header,param);
                    break;
                default:
                    throw new Exception();
            }
            if(!resource.getInteger("code").equals(JsonResult.STATUS_CODE_OK)) {
                return JsonResult.error(resource.getString("msg"));
            }
            JSONArray array = jsonArraySort(resource.getJSONArray("obj"), "flow", order);
            if (top){
                return JsonResult.ok(array.size()>5?array.toJavaList(ResultListDto.class).subList(0,5):array.toJavaList(ResultListDto.class));
            }else {
                return JsonResult.ok(array.toJavaList(ResultListDto.class));
            }
        } catch (Exception e) {
            log.error(msg+"请求失败！", e);
            List<ResultListDto> list = new ArrayList<>();
            ResultListDto resultListDto = new ResultListDto();
            resultListDto.setSectionName("");
            resultListDto.setOrgName("");
            resultListDto.setGantryName("");
            resultListDto.setTollName("");
            resultListDto.setServiceName("");
            resultListDto.setBoundaryName("");
            resultListDto.setFlow("0");
            list.add(resultListDto);
            return JsonResult.ok(list);
        }
    }

    private TreeMap<String, String> getSignHeader() {
        TreeMap<String, String> header = new TreeMap<>();
        header.put("appID", "APL");
        header.put("nonce", RandomStringUtils.randomAlphabetic(12));
        header.put("timestamp", DateFormatUtils.format(new Date(), "yyyyMMddHHmmss"));
        header.put("secretKey", "45d6a321-fcba-4d38-9595-c04ffe90a6c6");
        return header;
    }

    private JSONArray jsonArraySort(JSONArray array, final String sortColName,
                            final boolean isAsc) {
        JSONArray sortedJsonArray = new JSONArray();
        List<JSONObject> jsonList = new ArrayList<JSONObject>();
        for (int i = 0; i < array.size(); i++) {
            jsonList.add(array.getJSONObject(i));
        }

        //将 JSONArray 转换成 List,本质上还是对 List 进行排序
        Collections.sort(jsonList, new Comparator<JSONObject>() {
            @Override
            public int compare(JSONObject o1, JSONObject o2) {
                Integer valA = Integer.valueOf(o1.getString(sortColName));
                Integer valB = Integer.valueOf(o2.getString(sortColName));
                if (isAsc) {
                    // 升序
                    return valA.compareTo(valB);
                } else {
                    return valB.compareTo(valA);
                }
            }
        });
        // 此时jsonList已经是排完序的集合了
        for(JSONObject obj : jsonList) {
            sortedJsonArray.add(obj);
        }
        return sortedJsonArray;
    }


    /**
     * 获取主页面板数据
     *
     * @return 主页数据集合
     */
    private List<ServiceAreaMainBoardDto> getServiceAreaMainBoard(Map<String, List<ServiceAreaMainBoardDto>> map, AtomicReference<Integer> warnAtomic, AtomicReference<Integer> vehicleAtomic) {
        List<ServiceAreaMainBoardDto> serviceAreaMainBoardDtos = new ArrayList<>();
        JSONObject event = RedisCacheConvertUtils.getCacheJsonObject("CACHE_REAL_TIME_EVENT");
        JSONArray close = event.getJSONArray("closeService");
        Set<String> closeSet = new HashSet<>();
        if (null != close) {
            for (int i = 0; i < close.size(); i++) {
                JSONObject temp = close.getJSONObject(i);
                closeSet.add(temp.getString("name"));
            }
        }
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
            Integer warnStatus = serviceAreaMainBoardDto.getWarnStatus();
            if (warnStatus != 1 && closeSet.contains(serviceAreaMainBoardDto.getServiceName())) {
                serviceAreaMainBoardDto.setWarnStatus(1);
            }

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

    private Map<String, List<String>> getCodeWithService(Map<String, ServiceAreaInfo> serviceAreaInfoMap)
    {
        Map<String, List<String>> map = new HashMap<>(100);
        for (ServiceAreaInfo info : serviceAreaInfoMap.values()) {
            String serviceCode = info.getServiceCode();
            String idCard = info.getIdCard();
            List<String> list = map.get(serviceCode);
            if(null == list)
            {
                list = new ArrayList<>();
            }
            list.add(idCard);
            map.put(serviceCode, list);
        }
        return map;
    }

    private Map<String, Integer> getFlowRank(Map<String, List<String>> codeWithSer, JSONObject cacheFlow) {
        Map<String, Integer> map = new HashMap<>(1);
        JSONArray array = new JSONArray();
        for (Map.Entry<String, List<String>> entry : codeWithSer.entrySet()) {
            String code = entry.getKey();
            List<String> list = entry.getValue();
            Integer total = 0;
            JSONObject json = new JSONObject();
            for (String idCard : list) {
                JSONObject jsonObject = cacheFlow.getJSONObject(idCard);
                if(null != jsonObject && null != jsonObject.getInteger("totalFlow"))
                {
                    Integer flow = jsonObject.getInteger("totalFlow");
                    total += flow;
                }

            }
            if(0 == total)
            {
                continue;
            }
            json.put("code", code);
            json.put("total", total);
            array.add(json);
        }
        List<JSONObject> totalList = IntStream.range(0, array.size()).mapToObj(index -> array.getJSONObject(index))
                .sorted(Comparator.comparing(total -> total.getIntValue("total"), Comparator.reverseOrder()))
                .collect(Collectors.toList());
        for (int i = 0; i < totalList.size(); i++) {
            map.put(totalList.get(i).getString("code"), i + 1);
        }

        return map;
    }
}
