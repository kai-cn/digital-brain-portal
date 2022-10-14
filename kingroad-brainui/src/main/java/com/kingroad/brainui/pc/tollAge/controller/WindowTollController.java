package com.kingroad.brainui.pc.tollAge.controller;

import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.constant.LaneTypeConstant;
import com.kingroad.brainui.pc.cacheEntity.basics.TollCongestionCache;
import com.kingroad.brainui.pc.cacheEntity.toll.CacheTollCarFlowWeek;
import com.kingroad.brainui.pc.cacheEntity.toll.CacheTollInAndOutFlowRank;
import com.kingroad.brainui.pc.cacheEntity.toll.CacheTollInfo;
import com.kingroad.brainui.pc.cacheEntity.toll.CacheTollYesterdayFee;
import com.kingroad.brainui.pc.cacheEntity.toll.gy.GYCacheTollInAndOutFlowRank;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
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

    @Autowired
    private PermissionService permissionService;

    @GetMapping("/stableData")
    @ApiOperation("获取固定的数据")
    public JsonResult<TollStableDto> stableData(String tollCode) {
        TollStableDto tollStableDto = new TollStableDto();
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        // 缓存中获取不到权限中路段的信息
        if(null == permissionInfo){
            return JsonResult.ok(tollStableDto);
        }

        // 所管辖路段编号
        String sectionCode = permissionInfo.getSectionCode();
        if(StrUtil.isEmpty(sectionCode)){
            return JsonResult.ok(tollStableDto);
        }
        //通过传进来的收费站编码拿到收费站的昨日收费信息（拿到了）
        CacheTollYesterdayFee tollYesterdayFee = RedisCacheConvertUtils.getCacheByKey(tollCode, CacheTollYesterdayFee.class);
        //通过传进来的收费站编码拿到前一周客货车车流量（拿到了）
        CacheTollCarFlowWeek tollCarFlowWeek = RedisCacheConvertUtils.getCacheByKey(tollCode, CacheTollCarFlowWeek.class);
        //通用收费站编码拿到该收费站的信息
        CacheTollInfo cacheTollInfo = RedisCacheConvertUtils.getCacheByKey(tollCode, CacheTollInfo.class);

        // 设置排名
        if(ElectromechanicalConstantPC.PERMISSION_LW.equals(permissionInfo.getOrgLevel())
                || ElectromechanicalConstantPC.PERMISSION_JT.equals(permissionInfo.getOrgLevel())){
            tollYesterdayFee.setRank(tollYesterdayFee.getRankJT());
        } else if (ElectromechanicalConstantPC.PERMISSION_GY.equals(permissionInfo.getOrgLevel())){
            tollYesterdayFee.setRank(tollYesterdayFee.getRankGY());
        } else {
            tollYesterdayFee.setRank(tollYesterdayFee.getRankZX());
        }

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
        TollOftenFlushDataDto tollOftenFlushDataDto = new TollOftenFlushDataDto();
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        // 缓存中获取不到权限中路段的信息
        if(null == permissionInfo){
            return JsonResult.ok(tollOftenFlushDataDto);
        }
        // 所管辖路段编号
        String sectionCode = permissionInfo.getSectionCode();
        if(StrUtil.isEmpty(sectionCode)){
            log.info("机构编码:{}", permissionInfo.getOrgCode());
            return JsonResult.ok(tollOftenFlushDataDto);
        }

        //获取收费站车道车流量
        JSONObject jsonByHash = cacheUtil.getJsonByHash("CACHE_TOLL_LANE_FLOW" + new SimpleDateFormat("yyyyMMdd").format(new Date()) + ":CACHE_TOLL_LANE_FLOW_" + tollCode);
        Map laneMap = jsonByHash.toJavaObject(Map.class);
        //获取收费站车道信息
        List<TollLaneDto> fixLanes = RedisCacheConvertUtils.getCacheListByKey(tollCode, TollLaneDto.class);
        //获取收费站详细信息
        CacheTollInfo tollInfo = RedisCacheConvertUtils.getCacheByKey(tollCode, CacheTollInfo.class);
        // 获取收费站排名
        GYCacheTollInAndOutFlowRank cache = RedisCacheConvertUtils.getCacheByKey(tollCode, GYCacheTollInAndOutFlowRank.class);
        CacheTollInAndOutFlowRank carFlowRankCache = this.getTollInAndOutFlowRank(permissionInfo.getOrgLevel(), cache);

        //获取收费站拥堵信息
//        Map<String, TollYdBdCache> ydBdCacheMap = RedisCacheConvertUtils.getCacheToMap(TollYdBdCache.class);
        Map<String, TollCongestionCache> ydBdCacheMap = RedisCacheConvertUtils.getCacheToMap(TollCongestionCache.class);
        //获取收费站当日出入口车流量
        JSONObject dayFlow = cacheUtil.getJsonByHash("CACHE_TOLL_ACTUAL_INANDOUT_FLOW" + new SimpleDateFormat("yyyyMMdd").format(new Date()) + ":CACHE_TOLL_ACTUAL_INANDOUT_FLOW_" + tollCode);
        TollDayFlowDto tollDayFlowDto = dayFlow.toJavaObject(TollDayFlowDto.class);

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
        tollOftenFlushDataDto.setInLaneOpenNumber(Integer.parseInt(tollInfo.getInLaneOpenNumber()) );
        tollOftenFlushDataDto.setInLaneCloseNumber(Integer.parseInt(tollInfo.getInLaneCloseNumber()));
        tollOftenFlushDataDto.setOutLaneOpenNumber(Integer.parseInt(tollInfo.getOutLaneOpenNumber()) );
        tollOftenFlushDataDto.setOutLaneCloseNumber(Integer.parseInt(tollInfo.getOutLaneCloseNumber()));
        tollOftenFlushDataDto.setEtcLaneNumber(ETCNumber);
        tollOftenFlushDataDto.setMixtureLaneNumber(mixNumber);
        tollOftenFlushDataDto.setMtcLaneNumber(MTCNumber);
        tollOftenFlushDataDto.setInFlow(Integer.parseInt(Optional.ofNullable(tollDayFlowDto.getInCarFlow()).orElse("0")));
        tollOftenFlushDataDto.setOutFlow(Integer.parseInt(Optional.ofNullable(tollDayFlowDto.getOutCarFlow()).orElse("0")));
        tollOftenFlushDataDto.setInFlowRank(Optional.ofNullable(carFlowRankCache.getInCarFlowRank()).orElse("292"));
        tollOftenFlushDataDto.setOutFlowRank(Optional.ofNullable(carFlowRankCache.getOutCarFlowRank()).orElse("292"));
        //设置拥堵类型，根据缓存中的拥堵指数进行判断
        if (ydBdCacheMap.size() != 0) {
            for (String key : ydBdCacheMap.keySet()) {
                if (ydBdCacheMap.get(key).getTollCode().equals(tollCode)) {
                    /*double congestIndex = Double.parseDouble(ydBdCacheMap.get(key).getCongestIndex());
                    if (congestIndex < 1.5) {
                        tollOftenFlushDataDto.setYdType("1");
                    } else if (congestIndex >= 1.5 && congestIndex < 2) {
                        tollOftenFlushDataDto.setYdType("2");
                    } else if (congestIndex >= 2 && congestIndex < 3) {
                        tollOftenFlushDataDto.setYdType("3");
                    } else {
                        tollOftenFlushDataDto.setYdType("4");
                    }*/
                    if("1".equals(ydBdCacheMap.get(key).getState())){
                        tollOftenFlushDataDto.setYdType("1");
                    }else if("2".equals(ydBdCacheMap.get(key).getState())){
                        tollOftenFlushDataDto.setYdType("2");
                    }else if("3".equals(ydBdCacheMap.get(key).getState())) {
                        tollOftenFlushDataDto.setYdType("3");
                    }else if("4".equals(ydBdCacheMap.get(key).getState()) || "5".equals(ydBdCacheMap.get(key).getState())) {
                        tollOftenFlushDataDto.setYdType("4");
                    }
//                    tollOftenFlushDataDto.setDirection(ydBdCacheMap.get(key).getDirectionName());
                    tollOftenFlushDataDto.setDirection(ydBdCacheMap.get(key).getDirectionDesc());
//                    tollOftenFlushDataDto.setDuration(ydBdCacheMap.get(key).getDuration());
                    tollOftenFlushDataDto.setDuration(ydBdCacheMap.get(key).getCongestDuration());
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


    /**
     * 获取收费站出入口流量
     * @param orgLevel 层级
     */
    private CacheTollInAndOutFlowRank getTollInAndOutFlowRank(String orgLevel, GYCacheTollInAndOutFlowRank carFlowRankCache){
        CacheTollInAndOutFlowRank carFlowRank = new CacheTollInAndOutFlowRank();
        switch (orgLevel){
            case ElectromechanicalConstantPC.PERMISSION_LW:
            case ElectromechanicalConstantPC.PERMISSION_JT:
                carFlowRank.setOutCarFlowRank(Optional.ofNullable(carFlowRankCache.getOutCarFlowRankJT()).orElse("292"));
                carFlowRank.setInCarFlowRank(Optional.ofNullable(carFlowRankCache.getInCarFlowRankJT()).orElse("292"));
                break;
            case ElectromechanicalConstantPC.PERMISSION_GY:
                carFlowRank.setOutCarFlowRank(Optional.ofNullable(carFlowRankCache.getOutCarFlowRankGY()).orElse("292"));
                carFlowRank.setInCarFlowRank(Optional.ofNullable(carFlowRankCache.getInCarFlowRankGY()).orElse("292"));
                break;
            case ElectromechanicalConstantPC.PERMISSION_GLZX:
                carFlowRank.setOutCarFlowRank(Optional.ofNullable(carFlowRankCache.getOutCarFlowRankZX()).orElse("292"));
                carFlowRank.setInCarFlowRank(Optional.ofNullable(carFlowRankCache.getInCarFlowRankZX()).orElse("292"));
                break;
            default:
                carFlowRank.setInCarFlowRank("292");
                carFlowRank.setOutCarFlowRank("292");
        }
        return carFlowRank;
    }
}
