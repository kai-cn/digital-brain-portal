package com.kingroad.brainui.pc.tollAge.controller;

import com.kingroad.brainui.pc.cacheEntity.basics.TollYdBdCache;
import com.kingroad.brainui.pc.cacheEntity.toll.*;
import com.kingroad.brainui.pc.tollAge.dto.*;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.text.DecimalFormat;
import java.util.ArrayList;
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

    @GetMapping("/tollScreenData")
    @ApiOperation("收费站屏幕数据")
    public JsonResult<TollScreenDataDto> selectScreenTollData() {

        //收费站信息
        Map<String, CacheTollInfo> tollInfoMap = RedisCacheConvertUtils.getCacheToMap(CacheTollInfo.class);
        //收费站基础信息
        Map<String, TollCache> cacheToMap = RedisCacheConvertUtils.getCacheToMap(TollCache.class);
        //收费站拥堵信息
        Map<String, TollYdBdCache> YDMap = RedisCacheConvertUtils.getCacheToMap(TollYdBdCache.class);
        //收费站流量
        Map<String, CacheTollDayFlow> tollFlow = RedisCacheConvertUtils.getCacheToMap(CacheTollDayFlow.class);

        //以下为测试数据
//        TollCache tollCache = new TollCache();
//        tollCache.setLaneMonitorResource("c78bfd8f9dc949b4b99bba8c0fbd1b2f,784e12c943af4fe298558426ff3d8df0,b3891c562cda43b4b69fea096a064530,037164e4367b43b6a8a7389ce23ed024,b5bb7329b67042928ef0fd4e5fd4809f,8d322e3e84c24963bbce3dddc1e55ad7,7193cdd14810412e8e987e36c587ca3c,6c25d5922cc44a0bb2979a1aa32d3f3e,45f563b358934e13a8a40169531e06fd,f5955f559225488ea1f996f5366b062f,45d593d20312427684ca62c3de46ef7e,69a59844611d4daf8fcfa5f08047cfc9,fc49b0b63bbf45a885f94fcd6c0f6f27,18500264090f42038e81bab4c033a249,d12a9f1a086e4ee9958e6b3e8f89cd63,e97283d0941141a89f63792011cb7a04,3686bbe992c54d9ca630095026ffb207,5c9a9bf7fd2a4383a19d5cd2c8c7c9d9,7e4e2ae0ff8f4cb59f5618d11ee4d429,d1a9419117f34669a801c604cece8054,0890694ad7f64b3d842b0a3cbd178779,c9a0d7e016864b74921f2cf934478053");
//        tollCache.setOrgName("南昌东管理中心");
//        tollCache.setSquareMonitorResource("8f93e8f444164558887305be771cf566,b6ad001e91964f838088dc0726dacfc3,c7f79366efc5473e93a5cee83dde873e");
//        tollCache.setIdCard("44L4458628500849000");
//        tollCache.setInMonitorResource("30d12b04af9c48e985d39575ca2c290d");
//        tollCache.setLatitude("28.497280518194785");
//        tollCache.setSectionCode("200R50047360804000");
//        tollCache.setTollAliasName(null);
//        tollCache.setPileNo("4.845290184020996");
//        tollCache.setRoadCode("S47");
//        tollCache.setTollCode("S47360121F0010");
//        tollCache.setHexCode("");
//        tollCache.setDynamicMonitorResource(null);
//        tollCache.setOrgCode("020110016");
//        tollCache.setTollName("南昌南收费站");
//        tollCache.setStateCode("G6011360600010");
//        tollCache.setId(507);
////        Timestamp t = new Timestamp(-2209190400000L);
//        tollCache.setOpenDate("-2209190400000");
//        tollCache.setLongitude("115.86053022190664");
//
//        CacheTollInfo cacheTollInfo = new CacheTollInfo();
//        cacheTollInfo.setSECTION_NAME("吉安管理中心");
//        cacheTollInfo.setTOLLGATE_CODE("S47360121F0010");
//        cacheTollInfo.setRIGHT_VIDEO_TYPE("1");
//        cacheTollInfo.setSTATION_CODE("3611804");
//        cacheTollInfo.setLANECOUNT("5");
//        cacheTollInfo.setOUT_LANE_CLOSE_NUMBER("0");
//        cacheTollInfo.setIN_LANE_OPEN_NUMBER("2");
//        cacheTollInfo.setOUT_LANE_OPEN_NUMBER("3");
//        cacheTollInfo.setLEFT_VIDEO_URL("c0df1925aa21421f9266de21dd192609");
//        cacheTollInfo.setTOLLGATE_NAME("拿山站");
//        cacheTollInfo.setRIGHT_VIDEO_URL("2e79ee57226d4af8ad8b598ad32a1212");
//        cacheTollInfo.setLEFT_VIDEO_TYPE("1");
//        cacheTollInfo.setIN_LANE_CLOSE_NUMBER("0");
//        cacheTollInfo.setORGCODE("020110016");
//        cacheTollInfo.setORGNAME("南昌东管理中心");
//        cacheTollInfo.setDURATION("40分钟");
//
//
//        cacheToMap.put("S47360121F0010",tollCache);
//        tollInfoMap.put("S47360121F0010",cacheTollInfo);
        //以上为测试数据

        List<TollScreenInfoDto> list = new ArrayList<>();
        int i = 1;
        for (String key : cacheToMap.keySet()) {
            TollScreenInfoDto tollScreenInfoDto = new TollScreenInfoDto();
            TollCache tollCache = cacheToMap.get(key);
            String closeType = null;
            if (i < 280) {
                closeType = "4";
            } else if (i < 285) {
                closeType = "3";
            } else if (i < 291) {
                closeType = "2";
            } else {
                closeType = "1";
            }
            String tollName = tollCache.getTollName();
            if (YDMap.size() == 0) {
                tollScreenInfoDto.setYdType("1");
            } else {
                for (String S : YDMap.keySet()) {
                    if (YDMap.get(S).getStationName().equals(tollName)) {
                        tollScreenInfoDto.setYdType("2");
                    } else {
                        tollScreenInfoDto.setYdType("1");
                    }
                }
            }

            if (150 < i && i < 190){
                tollScreenInfoDto.setGkType("2");
            }else {
                tollScreenInfoDto.setGkType("1");
            }
            tollScreenInfoDto.setTollFlowRank("" + i);
            tollScreenInfoDto.setLongitude(tollCache.getLongitude());
            tollScreenInfoDto.setLatitude(tollCache.getLatitude());
            tollScreenInfoDto.setTollCode(tollCache.getTollCode());
            tollScreenInfoDto.setTollName(tollCache.getTollName());
            tollScreenInfoDto.setCloseType(closeType);
            list.add(tollScreenInfoDto);
            i++;
        }

        TollScreenDataDto tollScreenDataDto = new TollScreenDataDto();
        tollScreenDataDto.setTollList(list);
        tollScreenDataDto.setCloseNumber("11");
        tollScreenDataDto.setYdNumber("0");
        tollScreenDataDto.setControlRate("8.3%");

//        TollScreenInfoDto tollScreenInfoDto = new TollScreenInfoDto();
//
//        for (String key : tollInfoMap.keySet()) {
//            CacheTollInfo info = tollInfoMap.get(key);
//
//            TollCache toll = cacheToMap.get(key);
//            if (info.getIN_LANE_OPEN_NUMBER().equals("0") && info.getOUT_LANE_OPEN_NUMBER().equals("0")){
//                tollScreenInfoDto.getInAndOutClose().add(toll);
//            }else if (!info.getIN_LANE_OPEN_NUMBER().equals("0") && info.getOUT_LANE_OPEN_NUMBER().equals("0")){
//                tollScreenInfoDto.getOutClose().add(toll);
//            }else if (info.getIN_LANE_OPEN_NUMBER().equals("0") && !info.getOUT_LANE_OPEN_NUMBER().equals("0")){
//                tollScreenInfoDto.getInClose().add(toll);
//            }else {
//                tollScreenInfoDto.getNormal().add(toll);
//            }
//        }
        return JsonResult.ok(tollScreenDataDto);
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

        DecimalFormat decimalFormat = new DecimalFormat("0.0");
        String car = (decimalFormat.format((double) carFlow*10 / (double) flow));
        String truck = (decimalFormat.format((double) truckFlow*10 / (double) flow));
        carTruckFlowDto.setProportion(car+":"+truck);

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
        cacheTollFee.setTollTop1Fee("4039221");
        cacheTollFee.setSectionTop1("景鹰鹰瑞段");
        cacheTollFee.setSectionTop1Fee("4203921");
        cacheTollFee.setETCFee("300000000");
        cacheTollFee.setOtherFee("5000000");
        cacheTollFee.setUpOrDown("-2.6%");
        tollFeeMap.put("statistics", cacheTollFee);

        TollFeeDto tollFeeDto = new TollFeeDto();
        tollFeeDto.setYesterdayFee("0");
        tollFeeDto.setTollTop1("");
        tollFeeDto.setTollTop1Fee("");
        tollFeeDto.setSectionTop1("");
        tollFeeDto.setSectionTop1Fee("");
        tollFeeDto.setEtcFee("0");
        tollFeeDto.setSectionTop1("0");
        tollFeeDto.setUpOrDown("0%");

        if (tollFeeMap.isEmpty()) {
            return JsonResult.ok(tollFeeDto);
        }

        for (String key : tollFeeMap.keySet()) {
            tollFeeDto.setYesterdayFee(tollFeeMap.get(key).getYesterdayFee());
            tollFeeDto.setTollTop1(tollFeeMap.get(key).getTollTop1());
            tollFeeDto.setTollTop1Fee(tollFeeMap.get(key).getTollTop1Fee());
            tollFeeDto.setSectionTop1(tollFeeMap.get(key).getSectionTop1());
            tollFeeDto.setSectionTop1Fee(tollFeeMap.get(key).getSectionTop1Fee());
            tollFeeDto.setEtcFee(tollFeeMap.get(key).getETCFee());
            tollFeeDto.setOtherFee(tollFeeMap.get(key).getOtherFee());
            tollFeeDto.setUpOrDown(tollFeeMap.get(key).getUpOrDown());
        }

        return JsonResult.ok(tollFeeDto);
    }

}
