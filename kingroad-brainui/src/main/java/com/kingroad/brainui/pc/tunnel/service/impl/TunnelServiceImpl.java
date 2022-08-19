package com.kingroad.brainui.pc.tunnel.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.fastjson.JSONObject;
import com.dtflys.forest.exceptions.ForestRuntimeException;
import com.kingroad.brainui.pc.tunnel.client.ITunnelApi;
import com.kingroad.brainui.pc.tunnel.service.TunnelService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

@Slf4j
@Service
public class TunnelServiceImpl implements TunnelService {

    @Resource
    ITunnelApi tunnelApi;

    @Override
    public JSONObject getDeviceOnlineData(String[] tunnelCodes) {
        JSONObject rtnJson = new JSONObject();

        // 发送请求
        try {
            TreeMap<String, String> header = getHeader("getTunnelEquipStatus");
            Map<String, Object> body = new HashMap<>();
            body.put("tunnelCodes", tunnelCodes);
            JSONObject resource = tunnelApi.getTunnelEquipStatus(header, body);
            if(CollectionUtil.isNotEmpty(resource)){
                rtnJson = resource.getJSONObject("data");
            }
        } catch (ForestRuntimeException e) {
            log.error("隧道设备在线率及数量接口请求失败", e);
        }
        return rtnJson;
    }

    /**
     * 设置请求头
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