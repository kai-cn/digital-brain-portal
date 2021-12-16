package com.kingroad.brainui.pc.tollAge.controller;

import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.pc.tollAge.dto.*;
import com.kingroad.brainui.resultutils.JsonResult;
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

    @Autowired
    private CacheUtil cache;


    @GetMapping("/tollsList")
    @ApiOperation("获取所有收费站")
    public JsonResult<List<ScreenTollDto>> sectionMonitorList() {

        JSONObject toll = cache.getJsonByHash(ElectromechanicalConstantPC.TOLL_CACHE);
        if (toll == null || toll.isEmpty()) {
            return JsonResult.error("无收费站数据");
        }
        List<ScreenTollDto> result = new ArrayList<>();

        for (String key : toll.keySet()) {
            ScreenTollDto screenTollDto = new ScreenTollDto();
            screenTollDto.setTollCode(toll.getJSONObject(key).getString("tollCode"));
            screenTollDto.setTollName(toll.getJSONObject(key).getString("tollName"));
            screenTollDto.setLongitude(toll.getJSONObject(key).getString("longitude"));
            screenTollDto.setLatitude(toll.getJSONObject(key).getString("latitude"));
            result.add(screenTollDto);
        }
        return JsonResult.ok(result);
    }

    @GetMapping("/tollClose")
    @ApiOperation("收费站封闭")
    public JsonResult<Map<String, List<ScreenTollDto>>> selectTollClose() {
        JSONObject closeTolls = cache.getJsonByHash(ElectromechanicalConstantPC.CACHE_TOLL_CLOSE_STATISTIC);
        if (closeTolls == null || closeTolls.isEmpty()) {
            return JsonResult.error("无收费站信息数据");
        }
        JSONObject tolls = cache.getJsonByHash(ElectromechanicalConstantPC.TOLL_CACHE);
        if (tolls == null || tolls.isEmpty()) {
            return JsonResult.error("无收费站数据");
        }

        Map<String, List<ScreenTollDto>> closeMap = new HashMap<>();
        closeMap.put("正常", new ArrayList<>());
        closeMap.put("入口封闭", new ArrayList<>());
        closeMap.put("出口封闭", new ArrayList<>());
        closeMap.put("出入口封闭", new ArrayList<>());
        for (String key : closeTolls.keySet()) {
            String type = closeTolls.getJSONObject(key).getString("closeType");
            ScreenTollDto screenTollDto = new ScreenTollDto();
            switch (type) {
                case "00":
                    screenTollDto.setTollCode(tolls.getJSONObject(key).getString("tollCode"));
                    screenTollDto.setTollName(tolls.getJSONObject(key).getString("tollName"));
                    screenTollDto.setLongitude(tolls.getJSONObject(key).getString("longitude"));
                    screenTollDto.setLatitude(tolls.getJSONObject(key).getString("latitude"));
                    closeMap.get("出入口封闭").add(screenTollDto);
                    break;
                case "01":
                    screenTollDto.setTollCode(tolls.getJSONObject(key).getString("tollCode"));
                    screenTollDto.setTollName(tolls.getJSONObject(key).getString("tollName"));
                    screenTollDto.setLongitude(tolls.getJSONObject(key).getString("longitude"));
                    screenTollDto.setLatitude(tolls.getJSONObject(key).getString("latitude"));
                    closeMap.get("入口关闭").add(screenTollDto);
                    break;
                case "10":
                    screenTollDto.setTollCode(tolls.getJSONObject(key).getString("tollCode"));
                    screenTollDto.setTollName(tolls.getJSONObject(key).getString("tollName"));
                    screenTollDto.setLongitude(tolls.getJSONObject(key).getString("longitude"));
                    screenTollDto.setLatitude(tolls.getJSONObject(key).getString("latitude"));
                    closeMap.get("出口关闭").add(screenTollDto);
                    break;
                default:
                    screenTollDto.setTollCode(tolls.getJSONObject(key).getString("tollCode"));
                    screenTollDto.setTollName(tolls.getJSONObject(key).getString("tollName"));
                    screenTollDto.setLongitude(tolls.getJSONObject(key).getString("longitude"));
                    screenTollDto.setLatitude(tolls.getJSONObject(key).getString("latitude"));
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
        JSONObject tollsFlow = cache.getJsonByHash(ElectromechanicalConstantPC.CACHE_TOLLAGE_DAY_FLOW);

        Map<String, Map<String, String>> map = new HashMap<>();
        Map<String, String> map1 = new HashMap<>();
        map1.put("carFlow", "15000");
        map1.put("truckFlow", "25000");
        map1.put("flow", "40000");
        map1.put("flowRank", "237");
        map.put("G1234567", map1);
        Map<String, String> map2 = new HashMap<>();
        map2.put("carFlow", "22000");
        map2.put("truckFlow", "29000");
        map2.put("flow", "51000");
        map2.put("flowRank", "137");
        map.put("G1234568", map2);
        tollsFlow.putAll(map);
        CarTruckFlowDto carTruckFlowDto = new CarTruckFlowDto();
        carTruckFlowDto.setCarFlow(0);
        carTruckFlowDto.setTruckFlo(0);
        carTruckFlowDto.setFlow(0);
        if (tollsFlow == null || tollsFlow.isEmpty()) {
            return carTruckFlowDto;
        }

        int carFlow = 0;//货车总流量
        int truckFlow = 0;//货车总流量
        int flow = 0;//客车加货车总流量
        for (String key : tollsFlow.keySet()) {
            carFlow += Integer.parseInt(tollsFlow.getJSONObject(key).getString("carFlow"));
            flow += Integer.parseInt(tollsFlow.getJSONObject(key).getString("carFlow"));
            truckFlow += Integer.parseInt(tollsFlow.getJSONObject(key).getString("truckFlow"));
            flow += Integer.parseInt(tollsFlow.getJSONObject(key).getString("truckFlow"));
        }
        carTruckFlowDto.setCarFlow(carFlow);
        carTruckFlowDto.setTruckFlo(truckFlow);
        carTruckFlowDto.setFlow(flow);

        return carTruckFlowDto;
    }

    //    @GetMapping("/congestTotal")
    //@ApiOperation("拥堵统计")
    public CongestTotalDto congestTotal() {
        JSONObject YDTotal = cache.getJsonByHash(ElectromechanicalConstantPC.CACHE_TOLLAGE_YD_TOATL);

        Map<String, Map<String, String>> map = new HashMap<>();
        Map<String, String> map1 = new HashMap<>();
        map1.put("congestLength", "1000");
        map1.put("closeDuration", "80");
        map.put("G1234567", map1);
        Map<String, String> map2 = new HashMap<>();
        map2.put("congestLength", "400");
        map2.put("closeDuration", "40");
        map.put("G1234568", map2);
        YDTotal.putAll(map);
        CongestTotalDto congestTotalDto = new CongestTotalDto();
        congestTotalDto.setCongestCount(0);
        congestTotalDto.setCongestLengthCount(0);
        congestTotalDto.setCongestTime(0);
        if (YDTotal == null || YDTotal.isEmpty()) {
            return congestTotalDto;
        }

        int congestLengthCount = 0;
        int congestTime = 0;
        for (String key : YDTotal.keySet()) {
            if (Integer.parseInt(YDTotal.getJSONObject(key).getString("congestLength")) > 500) {
                congestLengthCount++;
            }
            congestTime += Integer.parseInt(YDTotal.getJSONObject(key).getString("closeDuration"));
        }
        congestTotalDto.setCongestCount(YDTotal.size());
        congestTotalDto.setCongestLengthCount(congestLengthCount);
        congestTotalDto.setCongestTime(congestTime);
        return congestTotalDto;
    }

    //    @GetMapping("/closeTotal")
    //@ApiOperation("封闭统计")
    public CloseTotalDto closeTotal() {
        JSONObject closeTotal = cache.getJsonByHash(ElectromechanicalConstantPC.CACHE_TOLLAGE_CLOSE_TOTAL);

        Map<String, Map<String, String>> map = new HashMap<>();
        Map<String, String> map1 = new HashMap<>();
        map1.put("closeTime", "20");
        map.put("G1234567", map1);
        Map<String, String> map2 = new HashMap<>();
        map2.put("closeTime", "220");
        map.put("G1234568", map2);
        closeTotal.putAll(map);
        CloseTotalDto closeTotalDto = new CloseTotalDto();
        closeTotalDto.setCloseCount(0);
        closeTotalDto.setCloseTime(0);
        if (closeTotal == null || closeTotal.isEmpty()) {
            return closeTotalDto;
        }

        int congestTime = 0;
        for (String key : closeTotal.keySet()) {
            congestTime += Integer.parseInt(closeTotal.getJSONObject(key).getString("closeDuration"));
        }
        closeTotalDto.setCloseCount(closeTotal.size());
        closeTotalDto.setCloseTime(congestTime);
        return closeTotalDto;
    }


    @GetMapping("/tollBusiness")
    @ApiOperation("收费业务")
    public JsonResult<TollFeeDto> tollBusiness() {
        JSONObject tollFee = cache.getJsonByHash(ElectromechanicalConstantPC.CACHE_TOLL_FEE);

        Map<String,String> map = new HashMap<>();
        map.put("yesterdayFee","12000000");
        map.put("tollTop1","南昌西站");
        map.put("sectionTop1","景鹰鹰瑞段");
        map.put("ETCFee","300000000");
        map.put("otherFee","5000000");
        map.put("upOrDown","-2.6%");
        tollFee.putAll(map);
        TollFeeDto tollFeeDto = new TollFeeDto();
        tollFeeDto.setYesterdayFee("0");
        tollFeeDto.setTollTop1("");
        tollFeeDto.setSectionTop1("");
        tollFeeDto.setETCFee("0");
        tollFeeDto.setSectionTop1("0");
        tollFeeDto.setUpOrDown("0%");

        if (tollFee == null || tollFee.isEmpty()) {
            return JsonResult.ok(tollFeeDto);
        }

        tollFeeDto.setYesterdayFee(tollFee.getString("yesterdayFee"));
        tollFeeDto.setTollTop1(tollFee.getString("tollTop1"));
        tollFeeDto.setSectionTop1(tollFee.getString("sectionTop1"));
        tollFeeDto.setETCFee(tollFee.getString("ETCFee"));
        tollFeeDto.setOtherFee(tollFee.getString("otherFee"));
        tollFeeDto.setUpOrDown(tollFee.getString("upOrDown"));

        return JsonResult.ok(tollFeeDto);
    }

}
