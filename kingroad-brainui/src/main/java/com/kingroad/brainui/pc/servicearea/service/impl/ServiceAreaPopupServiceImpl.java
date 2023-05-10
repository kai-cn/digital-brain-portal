package com.kingroad.brainui.pc.servicearea.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.pc.cacheEntity.servicearea.*;
import com.kingroad.brainui.pc.constant.ServiceAreaConstant;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.pc.servicearea.client.IServiceAreaApi;
import com.kingroad.brainui.pc.servicearea.dto.*;
import com.kingroad.brainui.pc.servicearea.service.*;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import com.kingroad.brainui.web.video.util.CameraSignUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.DateFormatUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

/**
 * @author yf
 * @date 2021/12/16
 */
@Slf4j
@Service
public class ServiceAreaPopupServiceImpl implements ServiceAreaPopupService {

    @Autowired
    private ServiceAreaRevenueService serviceAreaRevenueService;
    @Autowired
    private ServiceAreaVehicleService serviceAreaVehicleService;
    @Autowired
    private ServiceAreaEvaluateService serviceAreaEvaluateService;
    @Autowired
    private ServiceAreaEnergyService serviceAreaEnergyService;
    @Autowired
    private PermissionService permissionService;
    @Resource
    private IServiceAreaApi serviceAreaApi;

    @Override
    public ServiceAreaRevenue getPopupRevenue(String serviceCode) {
        return serviceAreaRevenueService.getPopupRevenue(serviceCode);
    }

    @Override
    public ServiceAreaTotalEvaluateDto getPopupEvaluate(String serviceCode) {
        return serviceAreaEvaluateService.getPopupEvaluate(serviceCode);
    }

    @Override
    public ServiceAreaEnergy getPopUpEnergy(String serviceCode) {
        return serviceAreaEnergyService.getPopUpEnergy(serviceCode);
    }

    @Override
    public ServiceAreaPopupLeftDto getPopupLeft(BaseRequestParam param) {
        ServiceAreaPopupLeftDto serviceAreaPopupLeftDto = new ServiceAreaPopupLeftDto();
        Map<String, ServiceAreaInfo> cacheToMap = RedisCacheConvertUtils.getCacheToMap(ServiceAreaInfo.class);
        if(MapUtil.isEmpty(cacheToMap)){
            return serviceAreaPopupLeftDto;
        }
        ServiceAreaInfo serviceAreaInfo = cacheToMap.get(param.getIdCard());
        if(!BeanUtil.isEmpty(serviceAreaInfo)){
            ServiceAreaRevenue popupRevenue = this.serviceAreaRevenueService.getPopupRevenue(serviceAreaInfo.getServiceCode());
            if(!BeanUtil.isEmpty(popupRevenue)){
                serviceAreaPopupLeftDto.setServiceAreaRevenue(popupRevenue);
            }
            // 车流量
            ServiceAreaPopupTrafficFlowDto popupTrafficFlow = this.getPopupTrafficFlow(serviceAreaInfo.getServiceCode());
            if(!BeanUtil.isEmpty(popupTrafficFlow)){
                serviceAreaPopupLeftDto.setServiceAreaPopupTrafficFlowDto(popupTrafficFlow);
            }

            // 服务区车流量信息 货车、客车
            Map<String, ServiceAreaFlowInfo> cacheListByKey = RedisCacheConvertUtils.getCacheToMap(ServiceAreaFlowInfo.class);
            serviceAreaPopupLeftDto.setServiceAreaFlowInfo(cacheListByKey.get(serviceAreaInfo.getServiceCode()));

            // 昨日车流量及排名
            /*Map<String, ServiceAreaFlowRankDetail> yesterdayCacheListByKey = RedisCacheConvertUtils.getCacheToMap(ServiceAreaFlowRankDetail.class);
            serviceAreaPopupLeftDto.setServiceAreaFlowRankDetail(yesterdayCacheListByKey.get(serviceAreaInfo.getServiceCode()));*/
            // 根据登录角色取昨日车流排名
            String orgLevel = permissionService.getPermissionInfo().getOrgLevel();
            String flowRank = null;
            if(ElectromechanicalConstantPC.PERMISSION_LW.equals(orgLevel) || ElectromechanicalConstantPC.PERMISSION_JT.equals(orgLevel)) flowRank="flowRank_JT";
            if(ElectromechanicalConstantPC.PERMISSION_GY.equals(orgLevel)) flowRank="flowRank_GY";
            if(ElectromechanicalConstantPC.PERMISSION_GLZX.equals(orgLevel)) flowRank="flowRank_ZX";
            JSONObject json = RedisCacheConvertUtils.getCacheJsonObject(ElectromechanicalConstantPC.CACHE_SERVICE_YESTERDAY_CAR_FLOW_RANK_SECTION);//todo:昨日车流排名测试
            ServiceAreaFlowRankDetail serviceAreaFlowRankDetail = null;
            if(json.size() == 0){
                serviceAreaFlowRankDetail = new ServiceAreaFlowRankDetail();
                serviceAreaFlowRankDetail.setServiceCode(serviceAreaInfo.getServiceCode());
                log.warn("trafficFlow or ranking is not data");
            }else{
                JSONObject serviceAreaFlowRankDetailJson = json.getJSONObject(serviceAreaInfo.getServiceCode());
                serviceAreaFlowRankDetail = serviceAreaFlowRankDetailJson==null? new ServiceAreaFlowRankDetail():serviceAreaFlowRankDetailJson.toJavaObject(ServiceAreaFlowRankDetail.class);//
                Object yesterdayRankObject = serviceAreaFlowRankDetailJson.get(flowRank);
                Object flowObject = serviceAreaFlowRankDetailJson.get("flow");
                serviceAreaFlowRankDetail.setRank(yesterdayRankObject == null ? 0 : Integer.parseInt(String.valueOf(yesterdayRankObject)));
                serviceAreaFlowRankDetail.setFlow(flowObject == null ? 0 : Integer.parseInt(String.valueOf(flowObject)));
                serviceAreaFlowRankDetail.setServiceCode(serviceAreaInfo.getServiceCode());
            }
            serviceAreaPopupLeftDto.setServiceAreaFlowRankDetail(serviceAreaFlowRankDetail);
        }
        return serviceAreaPopupLeftDto;
    }

    @Override
    public ServiceAreaPopupTrafficFlowDto getPopupTrafficFlow(String serviceCode) {
        Map<String, ServiceAreaInfo> cacheBasicMap = RedisCacheConvertUtils.getCacheToMap(ServiceAreaInfo.class);
        // 获取同一个服务区下的服务区业务唯一编码集合（上行和下行）
        List<String> keyList = cacheBasicMap.keySet().stream().filter(key -> {
            ServiceAreaInfo serviceAreaInfo = cacheBasicMap.get(key);
            return !BeanUtil.isEmpty(serviceAreaInfo) &&
                    serviceCode.equals(serviceAreaInfo.getServiceCode());
        }).collect(Collectors.toList());

        // 从redis中获取数据
        String yearMonthDay = DateUtil.format(new Date(), ServiceAreaConstant.YYYY_MM_DD);
        ServiceAreaPopupTrafficFlowDto serviceAreaPopupTrafficFlowDto = new ServiceAreaPopupTrafficFlowDto();
        JSONObject trafficFlowObject = RedisCacheConvertUtils.getCacheJsonObject(ElectromechanicalConstantPC.CACHE_SERVICE_UNLATERAL_DAY_CAR_FLOW_COPY + yearMonthDay);
        // 根据用户角色取当日车流排名数据
        String orgLevel = permissionService.getPermissionInfo().getOrgLevel();
        String flowRank = null;
        if(ElectromechanicalConstantPC.PERMISSION_LW.equals(orgLevel) || ElectromechanicalConstantPC.PERMISSION_JT.equals(orgLevel)) flowRank="flowRank_JT";
        if(ElectromechanicalConstantPC.PERMISSION_GY.equals(orgLevel)) flowRank="flowRank_GY";
        if(ElectromechanicalConstantPC.PERMISSION_GLZX.equals(orgLevel)) flowRank="flowRank_ZX";
        JSONObject rankingObject = RedisCacheConvertUtils.getCacheJsonObject("CACHE_SERVICE_DAY_CAR_FLOW_RANK_SECTION");//todo:当日车流排名测试
        if(trafficFlowObject == null || rankingObject == null){
            log.warn("trafficFlow or ranking is not data");
            return serviceAreaPopupTrafficFlowDto;
        }
        // 遍历上下行唯一编码 汇总车流量
        AtomicReference<Integer> complainHandleAtomic = new AtomicReference<>(0);
        for (String key : keyList) {
            if (trafficFlowObject.containsKey(key)){
                complainHandleAtomic.updateAndGet(v -> v + Integer.parseInt(String.valueOf(trafficFlowObject.get(key))));
            }
        }
        //Object rankObject = rankingObject.get(serviceCode);
        Object rankObject = rankingObject.size()==0 ? null:rankingObject.getJSONObject(serviceCode).get(flowRank);
        serviceAreaPopupTrafficFlowDto.setDailyFlow(complainHandleAtomic.get());
        serviceAreaPopupTrafficFlowDto.setRanking( rankObject == null ? 0 : Integer.parseInt(String.valueOf(rankObject)));
        return serviceAreaPopupTrafficFlowDto;
    }

    @Override
    public ServiceAreaPopupVehicleDto getPopupVehicle(String serviceCode) {
        return this.serviceAreaVehicleService.getPopupVehicle(serviceCode);
    }

    @Override
    public ServiceAreaPopupRightDto getPopupRight(BaseRequestParam param) {
        ServiceAreaPopupRightDto serviceAreaPopupRightDto = new ServiceAreaPopupRightDto();
        Map<String, ServiceAreaInfo> cacheToMap = RedisCacheConvertUtils.getCacheToMap(ServiceAreaInfo.class);
        if(MapUtil.isEmpty(cacheToMap)){
            log.error("service data is null");
            return serviceAreaPopupRightDto;
        }
        ServiceAreaInfo serviceAreaInfo = cacheToMap.get(param.getIdCard());
        if(!BeanUtil.isEmpty(serviceAreaInfo)){
            ServiceAreaTotalEvaluateDto popupEvaluate = this.serviceAreaEvaluateService.getPopupEvaluate(serviceAreaInfo.getServiceCode());
            if(!BeanUtil.isEmpty(popupEvaluate)){
                serviceAreaPopupRightDto.setServiceAreaTotalEvaluateDto(popupEvaluate);
            }
            // 能源
            ServiceAreaEnergy popUpEnergy = this.serviceAreaEnergyService.getPopUpEnergy(serviceAreaInfo.getServiceCode());
            if(!BeanUtil.isEmpty(popUpEnergy)){
                serviceAreaPopupRightDto.setServiceAreaEnergy(popUpEnergy);
            }
            // 两车一危
            ServiceAreaPopupVehicleDto popupVehicle = this.serviceAreaVehicleService.getPopupVehicle(serviceAreaInfo.getServiceCode());
            if(!BeanUtil.isEmpty(popupVehicle)){
                serviceAreaPopupRightDto.setServiceAreaPopupVehicleDto(popupVehicle);
            }
        }
        return serviceAreaPopupRightDto;
    }

    @Override
    public JSONObject getAbnormalParkingCar(ParkingCarQueryParam queryParam) {
        Date date = new Date();
        String today = DateUtil.format(date, "yyyy-MM-dd");
        String startDate = queryParam.getStartDate();
        startDate = StrUtil.isEmpty(startDate) ? today : startDate;
        String endDate = queryParam.getEndDate();
        endDate = StrUtil.isEmpty(endDate) ? today : endDate;

        CacheParkingFlow cache = RedisCacheConvertUtils.getCacheWithSuffix(() ->
                RedisCacheConvertUtils.getCache(CacheParkingFlow.class), ":"+queryParam.getServiceCode());

        TreeMap<String, String> header = getSignHeader();
        TreeMap<String, Object> param = new TreeMap<>();
        param.put("serviceCode", queryParam.getServiceCode());
        param.put("plateNumber", StringUtils.isEmpty(queryParam.getPlateNumber()) ? "" : queryParam.getPlateNumber());
        param.put("startDate", startDate);
        param.put("endDate", endDate);
        param.put("pageNum", queryParam.getPageNum());
        param.put("pageSize", queryParam.getPageSize());
        param.put("orderBy", "desc"); //最新倒序排列
        // 加入签名
        CameraSignUtils.sign(header, param);

        JSONObject resource = serviceAreaApi.getParkingFlow(header, param);

        //出入口车流
        JSONObject rtnJson = resource.getJSONObject("obj");
        rtnJson.put("inOutFlow", cache);
        JSONArray array = rtnJson.getJSONArray("list");
        if(CollectionUtil.isNotEmpty(array)){
            for (int i = 0; i < array.size(); i++) {
                JSONObject jsonObject = array.getJSONObject(i);
                String inImg = jsonObject.getString("inImg");
                String inPlateImg = jsonObject.getString("inPlateImg");
                String outImg = jsonObject.getString("outImg");
                String outPlateImg = jsonObject.getString("outPlateImg");

                try {
                    if(StrUtil.isNotEmpty(inImg)){
                        String decode = URLDecoder.decode(inImg, "UTF-8");
                        decode = decode.replaceAll("\\\\","/");
                        jsonObject.put("inImg", decode);
                    }
                    if(StrUtil.isNotEmpty(inPlateImg)){
                        String decode = URLDecoder.decode(inPlateImg, "UTF-8");
                        decode = decode.replaceAll("\\\\","/");
                        jsonObject.put("inPlateImg", decode);
                    }
                    if(StrUtil.isNotEmpty(outImg)){
                        String decode = URLDecoder.decode(outImg, "UTF-8");
                        decode = decode.replaceAll("\\\\","/");
                        jsonObject.put("outImg", decode);
                    }
                    if(StrUtil.isNotEmpty(outPlateImg)){
                        String decode = URLDecoder.decode(outPlateImg, "UTF-8");
                        decode = decode.replaceAll("\\\\","/");
                        jsonObject.put("outPlateImg", decode);
                    }
                } catch (UnsupportedEncodingException e) {
                    log.error("url解码失败");
                }
            }
        }
        rtnJson.put("list", array);
        return rtnJson;
    }

    // 获取签名用头部
    private TreeMap<String, String> getSignHeader() {
        TreeMap<String, String> header = new TreeMap<>();
        header.put("appID", "APL");
        header.put("nonce", RandomStringUtils.randomAlphabetic(12));
        header.put("timestamp", DateFormatUtils.format(new Date(), "yyyyMMddHHmmss"));
        header.put("secretKey", "45d6a321-fcba-4d38-9595-c04ffe90a6c6");
        return header;
    }
}
