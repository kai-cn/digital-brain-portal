package com.kingroad.brainui.web.locationPlatform.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.web.locationPlatform.client.LocationPlatformClient;
import com.kingroad.brainui.web.locationPlatform.dto.EquipmentDto;

import java.util.*;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/11/24 09:43
 */
@Slf4j
/*@Component*/
public class PullData {
    @Autowired
    private LocationPlatformClient locationPlatformClient;

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Autowired
    private CacheUtil cache;

    private static String token="";

    final int SUCCESSCODE = 200;
    final int ERRORCODE = 505;

    /*@Scheduled(cron=" 0/5 * * * * ?")*/
    public void getEquipment() {
        TreeMap<String, Object> param = new TreeMap<>();
        TreeMap<String, String> header = getHeader();
        param.put("id","");
        param.put("groupId","");
        param.put("groupName","");
        /*车载设备*/
        param.put("zdsbType","1");
        param.put("czsb","");
        param.put("sccj","");
        param.put("sbxlh","");
        param.put("carNo","");
        param.put("isZx","");
        /*已关联车辆*/
        param.put("isGl","1");
        param.put("pageNumber","");
        param.put("pageSize","");
        try {
            /*调用第三方接口*/
            JSONObject jsonResult = locationPlatformClient.getEquipment(header, param);

            Integer rtnCode = jsonResult.getInteger("rtnCode");
            Integer total = jsonResult.getJSONObject("data").getInteger("total");
            if (total == 0) {
                log.error("total == 0");
            }else if (rtnCode == SUCCESSCODE){
                List<EquipmentDto> rows = jsonResult.getJSONObject("data").getJSONArray("rows").toJavaList(EquipmentDto.class);
                Map<String,EquipmentDto> addMap = new HashMap<>();
                rows.forEach(row -> {
                    String replace = row.getOtherParam().replace("\\", "");
                    JSONObject jsonObject = JSON.parseObject(replace);
                    Map<String, Object> innerMap = jsonObject.getInnerMap();
                    row.setOtherParamMap(innerMap);
                    /*车牌号是否为空，测试数据问题*/
                    if (StringUtils.isNotEmpty(row.getCarNo()) && row.getLat() != 0 && row.getLng() != 0){
                        addMap.put(row.getCarNo(),row);
                    }
                });
                /*查询redis*/
                JSONObject jsonRedis = cache.getJsonByHash(ElectromechanicalConstant.LOCATION_PLATFORM_EQUIPMENT);
                Set<String> keySet = jsonRedis.keySet();
                HashSet<String> delSet = new HashSet<>(keySet);
                for (String key:keySet) {
                    EquipmentDto equipmentDto = jsonRedis.getJSONObject(key).toJavaObject(EquipmentDto.class);
                    rows.forEach(row -> {
                        if (equipmentDto.getCarNo().equals(row.getCarNo())) {
                            delSet.remove(key);
                            /*数据更新时间是否为空，测试数据问题*/
                            if (StringUtils.isNotEmpty(equipmentDto.getUploadTime()) && StringUtils.isNotEmpty(row.getUploadTime())){
                                if (equipmentDto.getUploadTime().equals(row.getUploadTime())){
                                    addMap.remove(row.getCarNo());
                                } else {
                                    row.setOldLng(equipmentDto.getLng());
                                    row.setOldLat(equipmentDto.getLat());
                                    row.setOldLngBd(equipmentDto.getLngBd());
                                    row.setOldLatBd(equipmentDto.getLatBd());
                                    addMap.put(row.getCarNo(),row);
                                }
                            }
                        }
                    });
                }
                redisTemplate.opsForHash().putAll(ElectromechanicalConstant.LOCATION_PLATFORM_EQUIPMENT,addMap);
                delSet.forEach(delKey -> {
                    redisTemplate.opsForHash().delete(ElectromechanicalConstant.LOCATION_PLATFORM_EQUIPMENT,delKey);
                });
            }else{
                setToken();
            }
        } catch (Exception e) {
            log.error("未知错误",e);
            setToken();
        }
    }

    private TreeMap<String, String> getHeader() {
        TreeMap<String, String> header = new TreeMap<>();
        header.put("token", token);
        return header;
    }

    private void setToken() {
        TreeMap<String, Object> param = new TreeMap<>();
        param.put("loginName","清障1");
        param.put("password","Post#2021");
        JSONObject tokenJson = locationPlatformClient.getToken(param);
        String tokenString = tokenJson.getJSONObject("data").getString("token");
        token = tokenString;
    }

}
