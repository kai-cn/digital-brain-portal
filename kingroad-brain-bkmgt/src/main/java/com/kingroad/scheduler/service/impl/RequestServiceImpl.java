package com.kingroad.scheduler.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.kingroad.scheduler.service.IRequestService;
import com.kingroad.util.SignatureUtility;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.*;

@Service
public class RequestServiceImpl implements IRequestService {
    @Value("${data-sync.clientId}")
    private String clientId;

    @Value("${data-sync.secretKey}")
    private String secretKey;

    @Override
    public Map<String, Object> getSyncMap(String syncTable, String syncNum) {
        Map<String, Object> rtnMap = new HashMap<>();
        //设置请求体
        Map<String, Object> params = new LinkedHashMap<>();
        SimpleDateFormat format = new SimpleDateFormat("yyyyMMddHHmmss");
        Calendar calendar = Calendar.getInstance();
        String timestamp = format.format(new Date());
        String nonce = String.valueOf(calendar.getTimeInMillis());
        params.put("clientId", clientId);
        params.put("syncPageSize", "");
        params.put("syncTable", syncTable);
        params.put("syncNum", syncNum);
        String jsonStr = JSONObject.toJSONString(params);
        //设置请求头
        Map<String, String> header = new LinkedHashMap<>();
        header.put("clientId", clientId);
        header.put("nonce", nonce);
        header.put("timestamp", timestamp);
        String signature = SignatureUtility.createSignature(header, secretKey, jsonStr);
        header.put("signature", signature);

        rtnMap.put("header",header);
        rtnMap.put("body",params);
        return rtnMap;
    }

    @Override
    public Map<String, String> getTokenMap() {
        Map<String,String> header = new LinkedHashMap<>();
        String authorization = "Basic " + new String(Base64.getEncoder().encode((clientId + ":" + secretKey)
                .getBytes(StandardCharsets.UTF_8)));
        header.put("Authorization",authorization);
        return header;
    }

}
