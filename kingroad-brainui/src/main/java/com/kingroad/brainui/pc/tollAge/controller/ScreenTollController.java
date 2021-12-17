package com.kingroad.brainui.pc.tollAge.controller;

import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.pc.cacheEntity.toll.*;
import com.kingroad.brainui.pc.tollAge.dto.*;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Api(tags = "主屏收费站")
@RestController
@RequestMapping("pc/screenToll")
public class ScreenTollController {

//    @GetMapping("/tollsList")
//    @ApiOperation("获取所有收费站")
//    public JsonResult<List<ScreenTollDto>> sectionMonitorList() {
//        Map<String, TollCache> cacheToMap = RedisCacheConvertUtils.getCacheToMap(TollCache.class);
//        List<ScreenTollDto> result = new ArrayList<>();
//        if (cacheToMap.isEmpty()) {
//            return JsonResult.ok(result);
//        }
//
//        for (String key : cacheToMap.keySet()) {
//            ScreenTollDto screenTollDto = new ScreenTollDto();
//            screenTollDto.setTollCode(key);
//            screenTollDto.setTollName(cacheToMap.get(key).getTollName());
//            screenTollDto.setLongitude(cacheToMap.get(key).getLongitude());
//            screenTollDto.setLatitude(cacheToMap.get(key).getLatitude());
//            result.add(screenTollDto);
//        }
//        return JsonResult.ok(result);
//    }

    @GetMapping("/tollClose")
    @ApiOperation("收费站封闭")
    public JsonResult<Map<String, List<ScreenTollDto>>> selectTollClose() {
        Map<String, CacheTollCloseStatistic> map = RedisCacheConvertUtils.getCacheToMap(CacheTollCloseStatistic.class);
        Map<String, TollCache> cacheToMap = RedisCacheConvertUtils.getCacheToMap(TollCache.class);
        Map<String, List<ScreenTollDto>> closeMap = new HashMap<>();
        closeMap.put("正常", new ArrayList<>());
        closeMap.put("入口封闭", new ArrayList<>());
        closeMap.put("出口封闭", new ArrayList<>());
        closeMap.put("出入口封闭", new ArrayList<>());
        if (map.isEmpty() || cacheToMap.isEmpty()) {
            return JsonResult.ok(closeMap);
        }

        for (String key : map.keySet()) {
            String type = map.get(key).getCloseType();
            ScreenTollDto screenTollDto = new ScreenTollDto();
            switch (type) {
                case "00":
                    screenTollDto.setTollCode(cacheToMap.get(key).getTollCode());
                    screenTollDto.setTollName(cacheToMap.get(key).getTollName());
                    screenTollDto.setLongitude(cacheToMap.get(key).getLongitude());
                    screenTollDto.setLatitude(cacheToMap.get(key).getLatitude());
                    closeMap.get("出入口封闭").add(screenTollDto);
                    break;
                case "01":
                    screenTollDto.setTollCode(cacheToMap.get(key).getTollCode());
                    screenTollDto.setTollName(cacheToMap.get(key).getTollName());
                    screenTollDto.setLongitude(cacheToMap.get(key).getLongitude());
                    screenTollDto.setLatitude(cacheToMap.get(key).getLatitude());
                    closeMap.get("入口关闭").add(screenTollDto);
                    break;
                case "10":
                    screenTollDto.setTollCode(cacheToMap.get(key).getTollCode());
                    screenTollDto.setTollName(cacheToMap.get(key).getTollName());
                    screenTollDto.setLongitude(cacheToMap.get(key).getLongitude());
                    screenTollDto.setLatitude(cacheToMap.get(key).getLatitude());
                    closeMap.get("出口关闭").add(screenTollDto);
                    break;
                default:
                    screenTollDto.setTollCode(cacheToMap.get(key).getTollCode());
                    screenTollDto.setTollName(cacheToMap.get(key).getTollName());
                    screenTollDto.setLongitude(cacheToMap.get(key).getLongitude());
                    screenTollDto.setLatitude(cacheToMap.get(key).getLatitude());
                    closeMap.get("正常").add(screenTollDto);
                    break;
            }
        }
        return JsonResult.ok(closeMap);
    }

    @GetMapping("/rightBoard")
    @ApiOperation("收费站右侧面板")
    public JsonResult<TollRight> tollRightJsonResult() {
        CarTruckFlowDto carTruckFlowDto = carTruckProportion();
        CongestTotalDto congestTotalDto = congestTotal();
        CloseTotalDto closeTotalDto = closeTotal();
        TollRight tollRight = new TollRight();
        tollRight.setCarTruckFlowDto(carTruckFlowDto);
        tollRight.setCloseTotalDto(closeTotalDto);
        tollRight.setCongestTotalDto(congestTotalDto);
        return JsonResult.ok(tollRight);
    }


    //    @GetMapping("/carTruckProportion")
    //@ApiOperation("客货比")
    public CarTruckFlowDto carTruckProportion() {
        Map<String, CacheTollDayFlow> flowMap = RedisCacheConvertUtils.getCacheToMap(CacheTollDayFlow.class);

        CacheTollDayFlow cacheTollDayFlow = new CacheTollDayFlow();
        cacheTollDayFlow.setCarFlow("15000");
        cacheTollDayFlow.setTruckFlow("25000");
        cacheTollDayFlow.setFlow("40000");
        cacheTollDayFlow.setFlowRank("237");
        flowMap.put("G1234567", cacheTollDayFlow);

        CacheTollDayFlow cacheTollDayFlow1 = new CacheTollDayFlow();
        cacheTollDayFlow1.setCarFlow("22000");
        cacheTollDayFlow1.setTruckFlow("29000");
        cacheTollDayFlow1.setFlow("51000");
        cacheTollDayFlow1.setFlowRank("137");
        flowMap.put("G1234568", cacheTollDayFlow1);


        CarTruckFlowDto carTruckFlowDto = new CarTruckFlowDto();
        carTruckFlowDto.setCarFlow(0);
        carTruckFlowDto.setTruckFlo(0);
        carTruckFlowDto.setFlow(0);
        if (flowMap.isEmpty()) {
            return carTruckFlowDto;
        }

        int carFlow = 0;//货车总流量
        int truckFlow = 0;//货车总流量
        int flow = 0;//客车加货车总流量
        for (String key : flowMap.keySet()) {
            carFlow += Integer.parseInt(flowMap.get(key).getCarFlow());
            flow += Integer.parseInt(flowMap.get(key).getCarFlow());
            truckFlow += Integer.parseInt(flowMap.get(key).getTruckFlow());
            flow += Integer.parseInt(flowMap.get(key).getTruckFlow());
        }
        carTruckFlowDto.setCarFlow(carFlow);
        carTruckFlowDto.setTruckFlo(truckFlow);
        carTruckFlowDto.setFlow(flow);

        return carTruckFlowDto;
    }

    //    @GetMapping("/congestTotal")
    //@ApiOperation("拥堵统计")
    public CongestTotalDto congestTotal() {
        Map<String, CacheTollYDStatistic> ydStatisticMap = RedisCacheConvertUtils.getCacheToMap(CacheTollYDStatistic.class);

        CacheTollYDStatistic cacheTollYDStatistic = new CacheTollYDStatistic();
        cacheTollYDStatistic.setCloseDuration("80");
        cacheTollYDStatistic.setCongestLength("1000");
        ydStatisticMap.put("G1234567", cacheTollYDStatistic);

        CacheTollYDStatistic cacheTollYDStatistic1 = new CacheTollYDStatistic();
        cacheTollYDStatistic1.setCloseDuration("40");
        cacheTollYDStatistic1.setCongestLength("400");
        ydStatisticMap.put("G1234568", cacheTollYDStatistic1);

        CongestTotalDto congestTotalDto = new CongestTotalDto();
        congestTotalDto.setCongestCount(0);
        congestTotalDto.setCongestLengthCount(0);
        congestTotalDto.setCongestTime(0);
        if (ydStatisticMap.isEmpty()) {
            return congestTotalDto;
        }

        int congestLengthCount = 0;
        int congestTime = 0;
        for (String key : ydStatisticMap.keySet()) {
            if (Integer.parseInt(ydStatisticMap.get(key).getCongestLength()) > 500) {
                congestLengthCount++;
            }
            congestTime += Integer.parseInt(ydStatisticMap.get(key).getCloseDuration());
        }
        congestTotalDto.setCongestCount(ydStatisticMap.size());
        congestTotalDto.setCongestLengthCount(congestLengthCount);
        congestTotalDto.setCongestTime(congestTime);
        return congestTotalDto;
    }

    //    @GetMapping("/closeTotal")
    //@ApiOperation("封闭统计")
    public CloseTotalDto closeTotal() {

        Map<String, CacheTollCloseStatistic> closeStatisticMap = RedisCacheConvertUtils.getCacheToMap(CacheTollCloseStatistic.class);

        CacheTollCloseStatistic cacheTollCloseStatistic = new CacheTollCloseStatistic();
        CacheTollCloseStatistic cacheTollCloseStatistic1 = new CacheTollCloseStatistic();

        cacheTollCloseStatistic.setCloseTime("20");
        cacheTollCloseStatistic1.setCloseTime("220");
        closeStatisticMap.put("G1234567", cacheTollCloseStatistic);
        closeStatisticMap.put("G1234568", cacheTollCloseStatistic1);

        CloseTotalDto closeTotalDto = new CloseTotalDto();
        closeTotalDto.setCloseCount(0);
        closeTotalDto.setCloseTime(0);
        if (closeStatisticMap.isEmpty()) {
            return closeTotalDto;
        }

        int congestTime = 0;
        for (String key : closeStatisticMap.keySet()) {
            congestTime += Integer.parseInt(closeStatisticMap.get(key).getCloseTime());
        }
        closeTotalDto.setCloseCount(closeStatisticMap.size());
        closeTotalDto.setCloseTime(congestTime);
        return closeTotalDto;
    }


    @GetMapping("/tollBusiness")
    @ApiOperation("收费业务")
    public JsonResult<TollFeeDto> tollBusiness() {
        Map<String, CacheTollFee> tollFeeMap = RedisCacheConvertUtils.getCacheToMap(CacheTollFee.class);

        CacheTollFee cacheTollFee = new CacheTollFee();
        cacheTollFee.setYesterdayFee("12000000");
        cacheTollFee.setTollTop1("南昌西站");
        cacheTollFee.setSectionTop1("景鹰鹰瑞段");
        cacheTollFee.setETCFee("300000000");
        cacheTollFee.setOtherFee("5000000");
        cacheTollFee.setUpOrDown("-2.6%");
        tollFeeMap.put("statistics", cacheTollFee);

        TollFeeDto tollFeeDto = new TollFeeDto();
        tollFeeDto.setYesterdayFee("0");
        tollFeeDto.setTollTop1("");
        tollFeeDto.setSectionTop1("");
        tollFeeDto.setETCFee("0");
        tollFeeDto.setSectionTop1("0");
        tollFeeDto.setUpOrDown("0%");

        if (tollFeeMap.isEmpty()) {
            return JsonResult.ok(tollFeeDto);
        }

        for (String key : tollFeeMap.keySet()) {
            tollFeeDto.setYesterdayFee(tollFeeMap.get(key).getYesterdayFee());
            tollFeeDto.setTollTop1(tollFeeMap.get(key).getTollTop1());
            tollFeeDto.setSectionTop1(tollFeeMap.get(key).getSectionTop1());
            tollFeeDto.setETCFee(tollFeeMap.get(key).getETCFee());
            tollFeeDto.setOtherFee(tollFeeMap.get(key).getOtherFee());
            tollFeeDto.setUpOrDown(tollFeeMap.get(key).getUpOrDown());
        }

        return JsonResult.ok(tollFeeDto);
    }

}
