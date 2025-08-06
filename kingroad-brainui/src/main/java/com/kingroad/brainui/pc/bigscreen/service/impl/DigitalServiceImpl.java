package com.kingroad.brainui.pc.bigscreen.service.impl;

import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.pc.bigscreen.client.IDigitalApi;
import com.kingroad.brainui.pc.bigscreen.service.IDigitalService;
import com.kingroad.brainui.tool.cache.util.RedisUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * DigitalServiceImpl Description
 *
 * @author Alec
 * @date 2025-07-15 09:56
 */
@Slf4j
@Service
public class DigitalServiceImpl implements IDigitalService {

    @Resource
    private RedisUtil redisUtil;

    @Resource
    private IDigitalApi digitalApi;

    @Override
    public String getDigitalToken() {
        Object tokenObject = redisUtil.get(ElectromechanicalConstant.CACHE_DIGITAL_TOKEN);
        if (ObjectUtils.isEmpty(tokenObject)) {
            JSONObject apiToken = digitalApi.getToken();
            if (apiToken != null && StringUtils.isNotEmpty(apiToken.getString(ElectromechanicalConstant.ACCESS_TOKEN))) {
                String token = apiToken.getString(ElectromechanicalConstant.ACCESS_TOKEN);
                int expires = apiToken.getIntValue(ElectromechanicalConstant.EXPIRES_IN) - 10;
                if (expires <= 0) {
                    expires = 290;
                }
                redisUtil.set(ElectromechanicalConstant.CACHE_DIGITAL_TOKEN, token, expires);
                return token;
            }
            return "";
        } else {
            return tokenObject.toString();
        }
    }

}
