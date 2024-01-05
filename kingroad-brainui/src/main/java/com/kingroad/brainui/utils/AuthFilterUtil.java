package com.kingroad.brainui.utils;

import com.google.common.collect.Lists;
import com.kingroad.brainui.pc.cacheentity.servicearea.ServiceAreaInfo;
import com.kingroad.brainui.pc.cacheentity.servicearea.ServiceAreaRevenue;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaMainBoardDto;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaMainBoardVo;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaPopupLeftDto;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Service
public class AuthFilterUtil {
    @Autowired
    private PermissionService permissionService;

    //@ApiModelProperty("机构层级（JT:集团，LW:路网，GY:赣粤，GLZX:管理中心）")
    public void serviceAreaMainBoardVoFilter(ServiceAreaMainBoardVo serviceAreaMainBoardVo){
        PermissionDto permissionDto = permissionService.getPermissionInfo();
        String sectionCodeWithComma = permissionDto.getSectionCode();
        if(StringUtils.isEmpty(sectionCodeWithComma)){
            return;
        }
        String orgLevel = permissionDto.getOrgLevel();
        List<String> currentAuthProperties = Lists.newArrayList(sectionCodeWithComma.split(","));
        Map<String, ServiceAreaInfo> cacheToMap = RedisCacheConvertUtils.getCacheToMap(ServiceAreaInfo.class);

        List<ServiceAreaMainBoardDto> serviceAreaMainBoardDtos = serviceAreaMainBoardVo.getServiceAreaMainBoardDtoList();
        List<ServiceAreaMainBoardDto> dtos = serviceAreaMainBoardDtos.stream().filter(e->{
            String idCard = e.getIdCard();
            ServiceAreaInfo serviceAreaInfo = cacheToMap.get(idCard);
            String sectionCode = serviceAreaInfo.getSectionCode();
            if(currentAuthProperties.contains(sectionCode)){
                return true;
            }else{
                return false;
            }
        }).peek(e->{
            if(orgLevel.equals("JT")){
                e.setCashYesterdayRank(e.getRankJt());
            }else if(orgLevel.equals("LW")){
                e.setCashYesterdayRank(e.getRankJt());
            }else if(orgLevel.equals("GY")){
                e.setCashYesterdayRank(e.getRankGy());
            }else if(orgLevel.equals("GLZX")){
                e.setCashYesterdayRank(e.getRankZx());
            }
        }).collect(Collectors.toList());

        int noZeroCount = Long.valueOf(dtos.stream().filter(e->e.getCashYesterdayRank()!=0).count()).intValue();
        AtomicInteger noZeroCountValue = new AtomicInteger(noZeroCount + 1);
        dtos.stream().peek(e->{
            if(orgLevel.equals("JT")){
                int rankJt = e.getRankJt().intValue();
                if(rankJt == 0){
                    e.setCashYesterdayRank(noZeroCountValue.getAndIncrement());
                }
            }else if(orgLevel.equals("LW")){
                int rankJt = e.getRankJt().intValue();
                if(rankJt == 0){
                    e.setCashYesterdayRank(noZeroCountValue.getAndIncrement());
                }
            }else if(orgLevel.equals("GY")){
                int rankGy = e.getRankGy().intValue();
                if(rankGy == 0){
                    e.setCashYesterdayRank(noZeroCountValue.getAndIncrement());
                }
            }else if(orgLevel.equals("GLZX")){
                int rankZx = e.getRankZx().intValue();
                if(rankZx == 0){
                    e.setCashYesterdayRank(noZeroCountValue.getAndIncrement());
                }
            }
        }).collect(Collectors.toList());

        int vehicleCount = (int)dtos.stream().filter(e ->  e.getVehicleStatus().intValue() != 0).count();
        int warnCount = (int)dtos.stream().filter(e ->  e.getWarnStatus().intValue() > 0).count();

        serviceAreaMainBoardVo.setVehicleCount(vehicleCount);
        serviceAreaMainBoardVo.setWarnCount(warnCount);
        serviceAreaMainBoardVo.setTotalCount(dtos.size());
        serviceAreaMainBoardVo.setServiceAreaMainBoardDtoList(dtos);
    }

    public void serviceAreaPopupLeftDtoFilter(ServiceAreaPopupLeftDto serviceAreaPopupLeftDto){
        PermissionDto permissionDto = permissionService.getPermissionInfo();
        String orgLevel = permissionDto.getOrgLevel();

        ServiceAreaRevenue serviceAreaRevenue = serviceAreaPopupLeftDto.getServiceAreaRevenue();
        BigDecimal cashYesterday = serviceAreaRevenue.getCashYesterday();
        if(cashYesterday.compareTo(BigDecimal.ZERO) != 0){
            if(orgLevel.equals("JT")){
                serviceAreaRevenue.setCashYesterdayRank(serviceAreaRevenue.getRankJT());
            }else if(orgLevel.equals("LW")){
                serviceAreaRevenue.setCashYesterdayRank(serviceAreaRevenue.getRankJT());
            }else if(orgLevel.equals("GY")){
                serviceAreaRevenue.setCashYesterdayRank(serviceAreaRevenue.getRankGY());
            }else if(orgLevel.equals("GLZX")){
                serviceAreaRevenue.setCashYesterdayRank(serviceAreaRevenue.getRankZX());
            }
        }
    }

}
