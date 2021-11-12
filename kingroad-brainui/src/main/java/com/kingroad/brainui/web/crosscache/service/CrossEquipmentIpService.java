package com.kingroad.brainui.web.crosscache.service;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import shz.ToMap;
import shz.p.Validator;
import shz.p.coder.DefaultEncryptManager;
import shz.p.coder.EncryptManager;
import shz.p.coder.EncryptParam;
import com.kingroad.brainui.web.crosscache.client.CrossEquipmentIpClient;
import com.kingroad.brainui.web.crosscache.dto.CrossInfoDto;

import java.util.List;
import java.util.Locale;
import java.util.Map;

@Service
public class CrossEquipmentIpService {
    static final EncryptManager encryptManager = new DefaultEncryptManager() {
        @Override
        public String sign(String signKey, Object data) {
            return super.sign(signKey, data).toUpperCase(Locale.ENGLISH);
        }

        @Override
        public EncryptParam getEncryptParam(String s) {
            return null;
        }
    };

    @Value("${cross-monitor.secret-key}")
    String secretKey;
    @Autowired
    CrossEquipmentIpClient client;

    /**
     * 获取卡口设备状态(只要存在一个ip异常则返回false)
     */
    public List<CrossInfoDto.StateInfo> state(List<String> crossCodes) {
        Map<String, Object> map = ToMap.get(2).put("crossCodes", crossCodes).build();
        map.put("sign", encryptManager.sign(secretKey, map));

        JSONObject jsonObject = client.state(map);
        check(jsonObject);

        return JSON.parseArray(jsonObject.getString("payload"), CrossInfoDto.StateInfo.class);
    }

    private void check(JSONObject jsonObject) {
        Validator.requireNon(jsonObject.getInteger("code") != 200, jsonObject.getString("msg"));
    }

    /**
     * 获取卡口设备状态及抓拍信息
     */
    public List<CrossInfoDto.IpInfo> stateAndTakeInfo(String crossCode) {
        Map<String, Object> map = ToMap.get(2).put("crossCode", crossCode).build();
        map.put("sign", encryptManager.sign(secretKey, map));

        JSONObject jsonObject = client.stateAndTakeInfo(map);
        check(jsonObject);

        return JSON.parseArray(jsonObject.getString("payload"), CrossInfoDto.IpInfo.class);
    }
}
