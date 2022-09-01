package com.kingroad.brainui.pc.tunnel.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import com.alibaba.fastjson.JSONObject;
import com.dtflys.forest.exceptions.ForestRuntimeException;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.pc.tunnel.client.ITunnelApi;
import com.kingroad.brainui.pc.tunnel.dto.*;
import com.kingroad.brainui.pc.tunnel.service.TunnelService;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.*;

@Slf4j
@Service
public class TunnelServiceImpl implements TunnelService {

    @Resource
    ITunnelApi tunnelApi;

    @Autowired
    private PermissionService permissionService;

    @Override
    public JSONObject getDeviceOnlineData() {
        JSONObject rtnJson = new JSONObject();
        // 当前用户所属隧道
        List<String> tunnelCodes = new ArrayList<>();

        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        List<String> sectionCodeList = Arrays.asList(permissionInfo.getSectionCode().split(","));
        TunnelMapDto tunnelMapDto = this.getTunnelList();
        if(tunnelMapDto != null){
            List<CacheTunnel> tunnelList = tunnelMapDto.getTunnelList();
            if(CollectionUtil.isNotEmpty(tunnelList)){
                for (CacheTunnel t : tunnelList) {
                    if(sectionCodeList.contains(t.getSectionCode())){
                        tunnelCodes.add(t.getTunnelCode());
                    }
                }
            }
        }

        if(CollectionUtil.isNotEmpty(tunnelCodes)){
            // 发送请求
            try {
                TreeMap<String, String> header = getHeader("getTunnelEquipStatus");
                Map<String, Object> body = new HashMap<>();
                body.put("tunnelCodes", tunnelCodes.toArray());
                JSONObject resource = tunnelApi.getTunnelEquipStatus(header, body);
                if(CollectionUtil.isNotEmpty(resource)){
                    rtnJson = resource.getJSONObject("data");
                    if(rtnJson != null){
                        rtnJson.put("rate", rtnJson.getBigDecimal("rate").multiply(new BigDecimal("100")).setScale(0,BigDecimal.ROUND_DOWN).toString() + "%");
                    }
                }
            } catch (ForestRuntimeException e) {
                log.error("隧道设备在线率及数量接口请求失败", e);
            }
        }
        return rtnJson;
    }

    @Override
    public TunnelMapDto getTunnelList() {
        TunnelMapDto result = new TunnelMapDto();
        Integer alarmTotal = 0;
        List<CacheTunnel> rtnList = new ArrayList<>();

        Map<String, CacheTunnelThird> thirdTunnelMap = RedisCacheConvertUtils.getCacheToMap(CacheTunnelThird.class);
        Map<String, CacheTunnel> baseTunnelMap = RedisCacheConvertUtils.getCacheToMap(CacheTunnel.class);
        // 权限过滤
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String[] sectionCodes = permissionInfo.getSectionCode().split(",");
        List<String> list = Arrays.asList(sectionCodes);
        baseTunnelMap.forEach((k,v) -> {
            String sectionCode = v.getSectionCode();
            if(list.contains(sectionCode)){
                CacheTunnelThird tunnelThird = thirdTunnelMap.get(k);
                if(tunnelThird != null){
                    v.setUrl(tunnelThird.getUrl());
                    v.setIsAlarm(tunnelThird.getIsAlarm());
                }
                rtnList.add(v);
            }
        });

        for (CacheTunnel cacheTunnel : rtnList) {
            if("1".equals(cacheTunnel.getIsAlarm())){
                alarmTotal++;
            }
        }

        result.setAlarmTotal(alarmTotal);
        result.setTunnelList(rtnList);

        return result;
    }

    @Override
    public List<CacheTunnelAlarm> getTunnelAlarms() {
        List<CacheTunnelAlarm> rtnList = new ArrayList<>();

        Map<String, CacheTunnelAlarm> alarmMap = RedisCacheConvertUtils.getCacheToMap(CacheTunnelAlarm.class);
        Map<String, CacheTunnel> baseTunnelMap = RedisCacheConvertUtils.getCacheToMap(CacheTunnel.class);
        Map<String, CacheTunnelThird> thirdTunnelMap = RedisCacheConvertUtils.getCacheToMap(CacheTunnelThird.class);
        // 权限过滤
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String[] sectionCodes = permissionInfo.getSectionCode().split(",");
        List<String> list = Arrays.asList(sectionCodes);
        alarmMap.forEach((k,v) -> {
            CacheTunnel baseTunnel = baseTunnelMap.get(k);
            if(baseTunnel != null){
                String sectionCode = baseTunnel.getSectionCode();
                if(list.contains(sectionCode)){
                    v.setSectionCode(sectionCode);
                    v.setOrgName(baseTunnel.getOrgName());
                    CacheTunnelThird thirdTunnel = thirdTunnelMap.get(k);
                    if(thirdTunnel != null){
                        v.setUrl(thirdTunnel.getUrl());
                    }
                    rtnList.add(v);
                }
            }
        });

        rtnList.sort((e1, e2) -> {
            DateTime dateTime1 = DateUtil.parse(e1.getReportTime(), "yyyy-MM-dd HH:mm:ss");
            DateTime dateTime2 = DateUtil.parse(e2.getReportTime(), "yyyy-MM-dd HH:mm:ss");
            return dateTime2.compareTo(dateTime1);
        });

        return rtnList;
    }

    @Override
    public List<CacheTunnelEquipFault> getTunnelEquipFaults() {
        List<CacheTunnelEquipFault> rtnList = new ArrayList<>();

        Map<String, CacheTunnelEquipFault> equipFaultMap = RedisCacheConvertUtils.getCacheToMap(CacheTunnelEquipFault.class);
        Map<String, CacheTunnel> baseTunnelMap = RedisCacheConvertUtils.getCacheToMap(CacheTunnel.class);
        Map<String, CacheTunnelThird> thirdTunnelMap = RedisCacheConvertUtils.getCacheToMap(CacheTunnelThird.class);

        // 权限过滤
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String[] sectionCodes = permissionInfo.getSectionCode().split(",");
        List<String> list = Arrays.asList(sectionCodes);

        equipFaultMap.forEach((k,v) -> {
            CacheTunnel baseTunnel = baseTunnelMap.get(k);
            if(baseTunnel != null){
                String sectionCode = baseTunnel.getSectionCode();
                if(list.contains(sectionCode)){
                    v.setSectionCode(sectionCode);
                    v.setOrgName(baseTunnel.getOrgName());
                    CacheTunnelThird thirdTunnel = thirdTunnelMap.get(k);
                    if(thirdTunnel != null){
                        v.setUrl(thirdTunnel.getUrl());
                    }
                    rtnList.add(v);
                }
            }
        });

        rtnList.sort((e1, e2) -> {
            DateTime dateTime1 = DateUtil.parse(e1.getReportTime(), "yyyy-MM-dd HH:mm:ss");
            DateTime dateTime2 = DateUtil.parse(e2.getReportTime(), "yyyy-MM-dd HH:mm:ss");
            return dateTime2.compareTo(dateTime1);
        });

        return rtnList;
    }

    /**
     * 获取请求头
     * @param methodName
     * @return
     */
    private TreeMap<String, String> getHeader(String methodName){
        TreeMap<String, String> header = new TreeMap<>();
        header.put("appcode", "zhdn");
        header.put("secretKey", "EFDCBBAD65972D32937B93B51181CD79");
        header.put("methodName", methodName);
        return header;
    }
}