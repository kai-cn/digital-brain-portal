package com.kingroad.brainui.pc.tollAge.controller;

import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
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

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Slf4j
@Api(tags = "主屏收费站")
@RestController
@RequestMapping("pc/screenToll")
public class ScreenTollController {


    @GetMapping("/tollScreenData")
    @ApiOperation("收费站屏幕数据")
    public JsonResult<TollScreenDataDto> selectScreenTollData() {


        //收费站封闭信息，用作统计收费站属于正常；出入口封闭；出口封闭入口封闭(有了)
        Map<String, CacheTollageCloseTotal> tollageCloseMap = RedisCacheConvertUtils.getCacheToMap(CacheTollageCloseTotal.class);
        //收费站车道关闭统计信息,用作计算车道管控率（有了）
        Map<String, CacheTollLane> tollLaneMap = RedisCacheConvertUtils.getCacheToMap(CacheTollLane.class);
        //收费站具体信息
        Map<String, CacheTollInfo> tollInfoMap = RedisCacheConvertUtils.getCacheToMap(CacheTollInfo.class);
        //收费站基础信息（有了）
        Map<String, TollCache> cacheToMap = RedisCacheConvertUtils.getCacheToMap(TollCache.class);
        //收费站拥堵信息
        Map<String, TollYdBdCache> YDMap = RedisCacheConvertUtils.getCacheToMap(TollYdBdCache.class);
        //收费站流量
        Map<String, CacheTollDayFlow> tollFlow = RedisCacheConvertUtils.getCacheToMap(CacheTollDayFlow.class);

        List<TollScreenInfoDto> list = new ArrayList<>();
        int i = 1;
        for (String key : cacheToMap.keySet()) {
            TollScreenInfoDto tollScreenInfoDto = new TollScreenInfoDto();
            TollCache tollCache = cacheToMap.get(key);

            if (tollageCloseMap.get(key) != null){
                tollScreenInfoDto.setCloseType(tollageCloseMap.get(key).getCloseType());
            }else {
                tollScreenInfoDto.setCloseType("11");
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

            if (150 < i && i < 170) {
                tollScreenInfoDto.setGkType("2");
            } else if (170 < i && i < 180){
                tollScreenInfoDto.setGkType("3");
            }else if (180 < i && i < 190){
                tollScreenInfoDto.setGkType("4");
            }else {
                tollScreenInfoDto.setGkType("1");
            }
            tollScreenInfoDto.setTollFlowRank("" + i);
            tollScreenInfoDto.setLongitude(tollCache.getLongitude());
            tollScreenInfoDto.setLatitude(tollCache.getLatitude());
            tollScreenInfoDto.setTollCode(tollCache.getTollCode());
            tollScreenInfoDto.setTollName(tollCache.getTollName());

            list.add(tollScreenInfoDto);
            i++;
        }

        TollScreenDataDto tollScreenDataDto = new TollScreenDataDto();
        tollScreenDataDto.setTollList(list);
        tollScreenDataDto.setCloseNumber("11");
        tollScreenDataDto.setYdNumber("0");
        tollScreenDataDto.setControlRate(String.valueOf((double)tollLaneMap.size()/ (double) ElectromechanicalConstantPC.TOLL_LANE_NUMBER));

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
        NowCongestDto nowCongestDto = new NowCongestDto();
        nowCongestDto.setYdNumber("4");
        nowCongestDto.setYdDuration("460");
        TollRight tollRight = new TollRight();
        tollRight.setCarTruckFlowDto(carTruckFlowDto);
        tollRight.setCloseTotalDto(closeTotalDto);
        tollRight.setCongestTotalDto(congestTotalDto);
        tollRight.setNowCongestDto(nowCongestDto);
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
        String car = (decimalFormat.format((double) carFlow * 10 / (double) flow));
        String truck = (decimalFormat.format((double) truckFlow * 10 / (double) flow));
        carTruckFlowDto.setProportion(car + ":" + truck);

        return carTruckFlowDto;
    }

    /**
     * 从CACHE_TOLL_YD_STATISTIC缓存中拿到当日拥堵统计信息
     * 处理数据之后返回CongestTotalDto实体类
     */
//    @GetMapping("/congestTotal")
//    @ApiOperation("拥堵统计")
    public CongestTotalDto congestTotal() {
        Map<String, List<CacheTollYDStatistic>> ydStatisticMap = RedisCacheConvertUtils.getCacheListToMap(CacheTollYDStatistic.class);

        //初始化CongestTotalDto对象，并赋默认值，缓存中没有数据则返回赋有默认值的对象
        CongestTotalDto congestTotalDto = new CongestTotalDto();
        congestTotalDto.setCongestCount(0);
        congestTotalDto.setCongestLengthCount(0);
        congestTotalDto.setCongestTime("0");
        if (ydStatisticMap.size() == 0) {
            return congestTotalDto;
        }

        //缓存中拿到的数据的每个收费站是一个list集合，如果某个收费站当日发生两次拥堵则size为2，
        // 拥堵长度取最长，拥堵时间则相加
        int congestLengthCount = 0;
        BigDecimal congestTime = new BigDecimal("0.0");
        for (String key : ydStatisticMap.keySet()) {
            //遍历每个收费站的list，如果有某次拥堵事件拥堵长度超过0.5km则++后break
            for (CacheTollYDStatistic yd : ydStatisticMap.get(key)) {
                if (yd.getCongestLength().compareTo(new BigDecimal("0.5")) == 1) {
                    congestLengthCount++;
                }
                break;
            }
            //拥堵时间每次事件的时间累加
            for (CacheTollYDStatistic yd : ydStatisticMap.get(key)) {
                congestTime = congestTime.add(yd.getCloseDuration());
            }

        }
        congestTotalDto.setCongestCount(ydStatisticMap.size());
        congestTotalDto.setCongestLengthCount(congestLengthCount);
        congestTotalDto.setCongestTime(congestTime.toString());
        return congestTotalDto;
    }

    //    @GetMapping("/closeTotal")
    //@ApiOperation("封闭统计")
    public CloseTotalDto closeTotal() {

        Map<String, CacheTollageCloseTotal> closeStatisticMap = RedisCacheConvertUtils.getCacheToMap(CacheTollageCloseTotal.class);

        CacheTollageCloseTotal cacheTollageCloseTotal = new CacheTollageCloseTotal();
        CacheTollageCloseTotal cacheTollageCloseTotal1 = new CacheTollageCloseTotal();

        cacheTollageCloseTotal.setCloseTime("20");
        cacheTollageCloseTotal1.setCloseTime("220");
        closeStatisticMap.put("G1234567", cacheTollageCloseTotal);
        closeStatisticMap.put("G1234568", cacheTollageCloseTotal1);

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
        CacheTollFee cache = RedisCacheConvertUtils.getCache(CacheTollFee.class);

        TollFeeDto tollFeeDto = new TollFeeDto();
        tollFeeDto.setYesterdayFee(cache.getYesterdayFee().toString());
        tollFeeDto.setTollTop1(cache.getTollTop1());
        tollFeeDto.setTollTop1Fee(cache.getTollTop1Fee().toString());
        tollFeeDto.setSectionTop1(cache.getSectionTop1());
        tollFeeDto.setSectionTop1Fee(cache.getSectionTop1Fee().toString());
        tollFeeDto.setEtcFee(cache.getEtcFee().toString());
        tollFeeDto.setOtherFee(cache.getOtherFee().toString());
        tollFeeDto.setUpOrDown(cache.getUpOrDown().toString());

        return JsonResult.ok(tollFeeDto);
    }

}
