package com.kingroad.brainui.web.brief.controller;

import com.alibaba.fastjson.JSONObject;
import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.kingroad.brainui.commons.CacheUtil;

import java.util.Set;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/10/27 11:27
 */
@Slf4j
@Api(tags = "缓存测试")
@RestController
@RequestMapping("pc/cacheTest")
public class TestCache {
    @Autowired
    private CacheUtil cache;

    @GetMapping("/getListKey")
    public Set<String> getDeviceId(@Validated String cacheHash) {
        JSONObject json = cache.getJsonByHash(cacheHash);
        Set<String> keySet = json.keySet();
        return keySet;
    }

    @GetMapping("/getListByHash")
    public JSONObject testCacheByHash(@Validated String cacheHash) {
        JSONObject json = cache.getJsonByHash(cacheHash);
        return json;
    }

    @GetMapping("/getCountByHash")
    public String testCountByHash(@Validated String cacheHash) {
        int count = cache.getCountForHashCache(cacheHash);
        return count+"";
    }

}
