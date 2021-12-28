package com.kingroad.brainui.pc.tollAge.controller;

import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.LaneTypeConstant;
import com.kingroad.brainui.pc.cacheEntity.basics.TollYdBdCache;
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

import java.text.SimpleDateFormat;
import java.util.*;

@Slf4j
@Api(tags = "收费站弹窗")
@RestController
@RequestMapping("pc/windowToll")
public class WindowTollController {

    @Autowired
    private CacheUtil cacheUtil;

    @GetMapping("/stableData")
    @ApiOperation("获取固定的数据")
    public JsonResult<TollStableDto> stableData(String tollCode) {
        //通过传进来的收费站编码拿到收费站的昨日收费信息（拿到了）
        CacheTollYesterdayFee tollYesterdayFee = RedisCacheConvertUtils.getCacheByKey(tollCode, CacheTollYesterdayFee.class);
        //通过传进来的收费站编码拿到前一周客货车车流量（拿到了）
        CacheTollCarFlowWeek tollCarFlowWeek = RedisCacheConvertUtils.getCacheByKey(tollCode, CacheTollCarFlowWeek.class);
        //通用收费站编码拿到该收费站的信息
        CacheTollInfo cacheTollInfo = RedisCacheConvertUtils.getCacheByKey(tollCode, CacheTollInfo.class);

        TollStableDto tollStableDto = new TollStableDto();
        tollStableDto.setTollName(cacheTollInfo.getTollgateName());
        tollStableDto.setOrgName(cacheTollInfo.getOrgName());
        tollStableDto.setCacheTollYesterdayFee(tollYesterdayFee);
        tollStableDto.setLeftVideoUrl(cacheTollInfo.getLeftVideoUrl());
        tollStableDto.setRightVideoUrl(cacheTollInfo.getRightVideoUrl());
        List<DayFlowDto> carWeekFlow = Optional.ofNullable(tollCarFlowWeek.getCarWeekFlow()).orElse(new ArrayList<>());
        List<DayFlowDto> truckWeekFlow = Optional.ofNullable(tollCarFlowWeek.getTruckWeekFlow()).orElse(new ArrayList<>());

        //缓存中的数据结构和前端需要返回的数据结构不一致，所以需要重新组装数据并返回
        List<String> time = new ArrayList<>();
        List<String> carFlow = new ArrayList<>();
        List<String> truckFlow = new ArrayList<>();
        for (DayFlowDto dto : carWeekFlow) {
            time.add(dto.getDay());
            carFlow.add(dto.getFlow());
        }
        for (DayFlowDto dto : truckWeekFlow) {
            truckFlow.add(dto.getFlow());
        }
        tollStableDto.setTime(time);
        tollStableDto.setCarFlow(carFlow);
        tollStableDto.setTruckFlow(truckFlow);

        return JsonResult.ok(tollStableDto);
    }


    @GetMapping("/oftenFlushData")
    @ApiOperation("获取频繁刷新的数据")
    public JsonResult<TollOftenFlushDataDto> getTollOftenFlushData(String tollCode) {

        //获取收费站车道车流量
        JSONObject jsonByHash = cacheUtil.getJsonByHash("CACHE_TOLL_LANE_FLOW" + new SimpleDateFormat("yyyyMMdd").format(new Date()) + ":CACHE_TOLL_LANE_FLOW_" + tollCode);
        Map laneMap = jsonByHash.toJavaObject(Map.class);
        //获取收费站车道信息
        List<TollLaneDto> fixLanes = RedisCacheConvertUtils.getCacheListByKey(tollCode, TollLaneDto.class);
        //获取收费站详细信息
        CacheTollInfo tollInfo = RedisCacheConvertUtils.getCacheByKey(tollCode, CacheTollInfo.class);
        //获取收费站车流量排名
        CacheTollInAndOutFlowRank carFlowRank = RedisCacheConvertUtils.getCacheByKey(tollCode, CacheTollInAndOutFlowRank.class);
        //获取收费站拥堵信息
        Map<String, TollYdBdCache> ydBdCacheMap = RedisCacheConvertUtils.getCacheToMap(TollYdBdCache.class);
        //获取收费站当日出入口车流量

        JSONObject dayFlow = cacheUtil.getJsonByHash("CACHE_TOLL_ACTUAL_INANDOUT_FLOW" + new SimpleDateFormat("yyyyMMdd").format(new Date()) + ":CACHE_TOLL_ACTUAL_INANDOUT_FLOW_" + tollCode);
        TollDayFlowDto tollDayFlowDto = dayFlow.toJavaObject(TollDayFlowDto.class);


        TollOftenFlushDataDto tollOftenFlushDataDto = new TollOftenFlushDataDto();

        //缓存中土建车道为的车道状态为-1，但是土建车道的封闭状态默认为开启，用-1前端无法判断，我们需要手动给状态赋值
//        String[] arr = {"0", "1"};
//        for (TollLaneDto t : fixLanes) {
//            if (!Arrays.asList(arr).contains(t.getLaneStatus())) {
//                t.setLaneStatus("0");
//            }
//        }

        int ETCNumber = 0;
        int mixNumber = 0;
        int MTCNumber = 0;
        List<TollLaneDto> in = new ArrayList<>();
        List<TollLaneDto> out = new ArrayList<>();
        if (fixLanes.size() != 0) {
            for (TollLaneDto t : fixLanes) {
                t.setLaneFlow(String.valueOf(Optional.ofNullable(laneMap.get(t.getShowLaneCode())).orElse("0")));
                //由于缓存中没有数字类型的车道类型，所以需要人工判断并设置数字类型的车道类型
                switch (t.getLaneType()) {
                    case LaneTypeConstant.ETC_LANE:
                        t.setType("1");
                        ETCNumber++;
                        break;
                    case LaneTypeConstant.FIX_LANE:
                        t.setType("2");
                        mixNumber++;
                        break;
                    case LaneTypeConstant.MTC_LANE:
                        t.setType("3");
                        MTCNumber++;
                        break;
                    default:
                        t.setType("4");
                        t.setLaneStatus("0");
                }
                if (t.getShowLaneCode().startsWith("1")) {
                    out.add(t);
                } else {
                    in.add(t);
                }
            }
        }

        in.sort(Comparator.comparingInt(o -> Integer.parseInt(o.getShowLaneCode())));
        out.sort((o1, o2) -> Integer.parseInt(o2.getShowLaneCode()) - Integer.parseInt(o1.getShowLaneCode()));
        List<TollLaneDto> sortLane = new ArrayList<>();
        sortLane.addAll(in);
        sortLane.addAll(out);

        tollOftenFlushDataDto.setLanesList(sortLane);
        tollOftenFlushDataDto.setInLaneOpenNumber(Integer.parseInt(tollInfo.getInLaneOpenNumber()) + Integer.parseInt(tollInfo.getInLaneTJNumber()));
        tollOftenFlushDataDto.setInLaneCloseNumber(Integer.parseInt(tollInfo.getInLaneCloseNumber()));
        tollOftenFlushDataDto.setOutLaneOpenNumber(Integer.parseInt(tollInfo.getOutLaneOpenNumber()) + Integer.parseInt(tollInfo.getOutLaneTJNumber()));
        tollOftenFlushDataDto.setOutLaneCloseNumber(Integer.parseInt(tollInfo.getOutLaneCloseNumber()));
        tollOftenFlushDataDto.setEtcLaneNumber(ETCNumber);
        tollOftenFlushDataDto.setMixtureLaneNumber(mixNumber);
        tollOftenFlushDataDto.setMtcLaneNumber(MTCNumber);
        tollOftenFlushDataDto.setInFlow(Integer.parseInt(Optional.ofNullable(tollDayFlowDto.getInCarFlow()).orElse("0")));
        tollOftenFlushDataDto.setOutFlow(Integer.parseInt(Optional.ofNullable(tollDayFlowDto.getOutCarFlow()).orElse("0")));
        tollOftenFlushDataDto.setInFlowRank(Optional.ofNullable(carFlowRank.getInCarFlowRank()).orElse("292"));
        tollOftenFlushDataDto.setOutFlowRank(Optional.ofNullable(carFlowRank.getOutCarFlowRank()).orElse("292"));
        //设置拥堵类型，根据缓存中的拥堵指数进行判断
        if (ydBdCacheMap.size() != 0) {
            for (String key : ydBdCacheMap.keySet()) {
                if (ydBdCacheMap.get(key).getTollCode().equals(tollCode)) {
                    double congestIndex = Double.parseDouble(ydBdCacheMap.get(key).getCongestIndex());
                    if (congestIndex < 1.5) {
                        tollOftenFlushDataDto.setYdType("1");
                    } else if (congestIndex >= 1.5 && congestIndex < 2) {
                        tollOftenFlushDataDto.setYdType("2");
                    } else if (congestIndex >= 2 && congestIndex < 3) {
                        tollOftenFlushDataDto.setYdType("3");
                    } else {
                        tollOftenFlushDataDto.setYdType("4");
                    }
                    tollOftenFlushDataDto.setDirection(ydBdCacheMap.get(key).getDirectionName());
                    tollOftenFlushDataDto.setDuration(ydBdCacheMap.get(key).getDuration());
                    tollOftenFlushDataDto.setLength(ydBdCacheMap.get(key).getCongestLength());
                    break;
                } else {
                    tollOftenFlushDataDto.setYdType("1");
                    tollOftenFlushDataDto.setDirection("");
                    tollOftenFlushDataDto.setDuration("");
                    tollOftenFlushDataDto.setLength("");
                }
            }
        } else {
            tollOftenFlushDataDto.setYdType("1");
            tollOftenFlushDataDto.setDirection("");
            tollOftenFlushDataDto.setDuration("");
            tollOftenFlushDataDto.setLength("");
        }
        return JsonResult.ok(tollOftenFlushDataDto);
    }
}
