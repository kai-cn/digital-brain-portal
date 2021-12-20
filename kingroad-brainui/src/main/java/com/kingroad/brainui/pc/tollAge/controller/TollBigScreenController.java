package com.kingroad.brainui.pc.tollAge.controller;

import com.kingroad.brainui.pc.cacheEntity.section.BoundaryCityFlowRankCache;
import com.kingroad.brainui.pc.cacheEntity.section.inside.BoundaryCityInsideDto;
import com.kingroad.brainui.pc.cacheEntity.toll.CacheTollDayFlow;
import com.kingroad.brainui.pc.cacheEntity.toll.CacheTollInAndOutFlow;
import com.kingroad.brainui.pc.tollAge.dto.BigScreenLeftFlowDataDto;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.text.DecimalFormat;
import java.util.List;
import java.util.Map;

@Slf4j
@Api(tags = "大屏收费站")
@RestController
@RequestMapping("pc/bigScreenToll")
public class TollBigScreenController {


    @GetMapping("/leftFlowData")
    @ApiOperation("获取大屏左侧车流量数据")
    public JsonResult<BigScreenLeftFlowDataDto> getBigScreenLeftFlowData(){

//        获取省界车流量缓存
//        BoundaryCityFlowRankCache boundaryCityFlowRankCache = RedisCacheConvertUtils.getCache(BoundaryCityFlowRankCache.class);
//        List<BoundaryCityInsideDto> boundaryFlowList = boundaryCityFlowRankCache.getBoundaryFlowList();
//        int flowIn = boundaryFlowList.stream().mapToInt(dto -> Integer.parseInt(dto.getFlowIn())).sum();
//        int flowOut = boundaryFlowList.stream().mapToInt(dto -> Integer.parseInt(dto.getFlowOut())).sum();
////
//        RedisCacheConvertUtils.getCacheWithSuffix(() ->BoundaryCityFlowRankCache.class,"123");
//        //获取收费站客车货车车流量缓存
//        Map<String, CacheTollDayFlow> carFlowMap = RedisCacheConvertUtils.getCacheToMap(CacheTollDayFlow.class);
//        //获取收费站出入口车流量缓存
//        Map<String, CacheTollInAndOutFlow> inAndOutFlowMap = RedisCacheConvertUtils.getCacheToMap(CacheTollInAndOutFlow.class);



        int carFlow = 2987776;
        int truckFlow = 1324335;
        int flow = 4312111;
        DecimalFormat decimalFormat = new DecimalFormat("0.0");
        String car = (decimalFormat.format((double) carFlow*10 / (double) flow));
        String truck = (decimalFormat.format((double) truckFlow*10 / (double) flow));
        BigScreenLeftFlowDataDto bigScreenLeftFlowDataDtoTest = new BigScreenLeftFlowDataDto();
        bigScreenLeftFlowDataDtoTest.setCarFlow(String.valueOf(carFlow));
        bigScreenLeftFlowDataDtoTest.setTruckFlow(String.valueOf(truckFlow));
        bigScreenLeftFlowDataDtoTest.setProportion(car+":"+truck);
        bigScreenLeftFlowDataDtoTest.setInProvince("234325");
        bigScreenLeftFlowDataDtoTest.setOutProvince("126854");
        bigScreenLeftFlowDataDtoTest.setEtcFlow("2608976");
        bigScreenLeftFlowDataDtoTest.setMtcFlow("1632423");
        bigScreenLeftFlowDataDtoTest.setTollInFlow("3908276");
        bigScreenLeftFlowDataDtoTest.setTollOutFlow("2342544");

        return JsonResult.ok(bigScreenLeftFlowDataDtoTest);
    }

}
