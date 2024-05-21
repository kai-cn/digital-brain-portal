package com.kingroad.brainui.pc.tollAge.controller;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.google.common.base.Objects;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.pc.cacheentity.basics.TollCongestionCache;
import com.kingroad.brainui.pc.cacheentity.basics.TollStateCache;
import com.kingroad.brainui.pc.cacheentity.toll.*;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.pc.tollAge.dto.*;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import com.kingroad.brainui.web.flow.client.TrafficFlowService;
import com.kingroad.brainui.web.video.util.CameraSignUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.DateFormatUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Slf4j
@Api(tags = "主屏收费站")
@RestController
@RequestMapping("pc/screenToll")
public class ScreenTollController {

    @Autowired
    private CacheUtil cacheUtil;

    @Autowired
    private PermissionService permissionService;

    @Resource
    private TrafficFlowService trafficFlowService;

    @GetMapping("/tollScreenData")
    @ApiOperation("收费站屏幕数据")
    public JsonResult<TollScreenDataDto> selectScreenTollData(@ApiParam(value = "app端调用参数:phone") String callType) {
        TollScreenDataDto tollScreenDataDto = new TollScreenDataDto();
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        // 缓存中获取不到权限中路段的信息
        if(null == permissionInfo){
            log.info("缓存中不存在信息！！");
            return JsonResult.ok(tollScreenDataDto);
        }
        String orgLevel = permissionInfo.getOrgLevel();
        // 所管辖路段编号
        String sectionCode = permissionInfo.getSectionCode();
        String orgCode = permissionInfo.getOrgCode();
        if(StrUtil.isEmpty(sectionCode)){
            log.info("管辖路段编码不存在！");
            return JsonResult.ok(tollScreenDataDto);
        }

        //收费站封闭信息，用作统计收费站属于正常；出入口封闭；出口封闭入口封闭(有了)
        Map<String, CacheTollageCloseTotal> tollageCloseMap = RedisCacheConvertUtils.getCacheToMap(CacheTollageCloseTotal.class);
        //收费站车道关闭统计信息,用作计算车道管控率（有了）
        Map<String, CacheTollLane> tollLaneMap = RedisCacheConvertUtils.getCacheToMap(CacheTollLane.class);
        //收费站具体信息（有了）
        Map<String, CacheTollInfo> tollInfoMap = RedisCacheConvertUtils.getCacheToMap(CacheTollInfo.class);
        //收费站基础信息（有了）
        Map<String, TollStateCache> cacheToMap = RedisCacheConvertUtils.getCacheToMap(TollStateCache.class);
        Map<String, TollCache> cacheToMap2 = RedisCacheConvertUtils.getCacheToMap(TollCache.class);
        // 将收费站数据根据路段编号权限过滤
        cacheToMap = cacheToMap.entrySet().stream().filter(v -> {
            TollStateCache tollStateCache = v.getValue();
            String[] split = sectionCode.split(",");
            boolean flag = false;
            for (String code : split) {
                //赣粤角色特殊处理
                if(ElectromechanicalConstantPC.PERMISSION_GY.equals(orgLevel) && "马回岭收费站".equals(tollStateCache.getTollName())){
                    flag = true;
                    break;
                }
                //抚州管理中心特殊处理(加上南昌东收费站)
                if("030000006".equals(orgCode) && "南昌东收费站".equals(tollStateCache.getTollName())){
                    flag = true;
                    break;
                }
                //南昌东管理中心特殊处理(去除南昌东收费站)
                if("020110017".equals(orgCode) && "南昌东收费站".equals(tollStateCache.getTollName())){
                    break;
                }
                //路段过滤
                if (code.equals(tollStateCache.getSectionCode())) {
                    flag = true;
                    break;
                }
            }
            return flag;
        }).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

        //收费站拥堵信息(有了)
        //Map<String, TollYdBdCache> YDMap = RedisCacheConvertUtils.getCacheToMap(TollYdBdCache.class);
        Map<String, TollCongestionCache> YDMap = RedisCacheConvertUtils.getCacheToMap(TollCongestionCache.class);

        //收费站流量（有了），用作计算每个收费站车流量排名
        Map<String, CacheTollDayFlow> tollFlow = RedisCacheConvertUtils.getCacheToMap(CacheTollDayFlow.class);

        Map<String, List<TollLaneDto>> tollLaneListMap = RedisCacheConvertUtils.getCacheListToMap(TollLaneDto.class);
        //收费站昨日收费金额，拿到收费站收费排名
        Map<String, CacheTollYesterdayFee> yesterdayFee = RedisCacheConvertUtils.getCacheToMap(CacheTollYesterdayFee.class);
        cacheToMap.values().forEach(v -> {
            if(ElectromechanicalConstantPC.PERMISSION_GY.equals(orgLevel) && "马回岭收费站".equals(v.getTollName())){
                yesterdayFee.put(v.getTollCode(),yesterdayFee.get(v.getTollCode()));
            }
        });

        //春运保障收费站缓存
        JSONObject jsonByHash = cacheUtil.getJsonByHash(ElectromechanicalConstantPC.TOLL_FOCUS_CACHE);
        Map focusToll = jsonByHash.toJavaObject(Map.class);

        List<TollScreenInfoDto> list = new ArrayList<>();
        //设置收费站关闭类型，以及计算收费站关闭收费站个数，除了正常都记录
        int closeCount = 0;
        double laneTotalCount = 0;
        for (String key : cacheToMap.keySet()) {
            TollScreenInfoDto tollScreenInfoDto = new TollScreenInfoDto();
            TollStateCache tollCache = cacheToMap.get(key);
            //“11”为正常，正常关闭个数加0，其余加1
            if (tollageCloseMap.get(cacheToMap.get(key).getTollCode()) != null) {
//                tollScreenInfoDto.setCloseType(tollageCloseMap.get(key).getCloseType());
                String tollCloseType = tollCloseType(tollInfoMap, cacheToMap.get(key).getTollCode(), tollLaneListMap);
                tollScreenInfoDto.setCloseType(tollCloseType);
                if (!tollCloseType.equals("11")) {
                    closeCount++;
                }
            } else {
                tollScreenInfoDto.setCloseType("11");
            }


            //设置收费站的拥堵类型
            String tollCode = tollCache.getTollCode();
            if (YDMap.size() == 0) {
                tollScreenInfoDto.setYdType("0");
            } else {
                for (String s : YDMap.keySet()) {
                    TollCongestionCache tollCongestionCache = YDMap.get(s);
                    if (Objects.equal(tollCongestionCache.getTollCode(), tollCode)) {
                        /*double congestIndex = Double.parseDouble(YDMap.get(S).getCongestIndex());
                        if (congestIndex < 1.5) {
                            tollScreenInfoDto.setYdType("1");
                        } else if (congestIndex >= 1.5 && congestIndex < 2) {
                            tollScreenInfoDto.setYdType("2");
                        } else if (congestIndex >= 2 && congestIndex < 3) {
                            tollScreenInfoDto.setYdType("3");
                        } else {
                            tollScreenInfoDto.setYdType("4");
                        }
                        break;*/
                        //根据新缓存state字段设置
//                        if("1".equals(YDMap.get(S).getState())){
//                            tollScreenInfoDto.setYdType("1");
//                        }else if("2".equals(YDMap.get(S).getState())){
//                            tollScreenInfoDto.setYdType("2");
//                        }else if("3".equals(YDMap.get(S).getState())) {
//                            tollScreenInfoDto.setYdType("3");
//                        }else if("4".equals(YDMap.get(S).getState()) || "5".equals(YDMap.get(S).getState())) {
//                            tollScreenInfoDto.setYdType("4");
//                        }
                        tollScreenInfoDto.setYdType(tollCongestionCache.getState());
                        break;
                    } else {
                        tollScreenInfoDto.setYdType("0");
                    }
                }
            }

            //设置收费站管控状态,拿到车道开启数量加上土建车道数量(土建车道默认为开启)除以总数量,土建车道默认管控状态为1（laneCount的数量为0）
            CacheTollInfo cacheTollInfo = tollInfoMap.get(cacheToMap.get(key).getTollCode());
            if(null != cacheTollInfo)
            {
                double laneCount = Double.parseDouble(cacheTollInfo.getLaneCount());
                double inOpenLaneCount = Double.parseDouble(cacheTollInfo.getInLaneOpenNumber());
                double outOpenLaneCount = Double.parseDouble(cacheTollInfo.getOutLaneOpenNumber());
                double TJLaneCount = Double.parseDouble(cacheTollInfo.getOutLaneTJNumber() == null ? "0" : cacheTollInfo.getOutLaneTJNumber())
                        + Double.parseDouble(cacheTollInfo.getInLaneTJNumber() == null ? "0" : cacheTollInfo.getInLaneTJNumber());
                if ((inOpenLaneCount + outOpenLaneCount + TJLaneCount) / laneCount == 1 || (inOpenLaneCount + outOpenLaneCount) / laneCount == 0) {
                    tollScreenInfoDto.setGkType("1");
                } else if ((inOpenLaneCount + outOpenLaneCount + TJLaneCount) / laneCount > 0.7) {
                    tollScreenInfoDto.setGkType("2");
                } else if ((inOpenLaneCount + outOpenLaneCount + TJLaneCount) / laneCount > 0.4) {
                    tollScreenInfoDto.setGkType("3");
                } else {
                    tollScreenInfoDto.setGkType("4");
                }
                // 获取车道总数
                laneTotalCount = laneTotalCount + laneCount;
            }else
            {
                log.info(String.valueOf(cacheToMap.get(key)));
            }

            //从收费站车流量缓存中拿到收费站排名
            if(CollectionUtil.isNotEmpty(tollFlow)){
                CacheTollDayFlow cacheTollDayFlow = tollFlow.get(cacheToMap.get(key).getTollCode());
                CacheTollDayFlow tollDayFlow = tollFlow.get(cacheToMap.get(key).getTollCode());
                if(cacheTollDayFlow != null){
                    tollScreenInfoDto.setTollFlowRank(cacheTollDayFlow.getFlowRank());
                }
                if(tollDayFlow != null){
                    tollScreenInfoDto.setFlow(tollDayFlow.getFlow());
                }
            }
            tollScreenInfoDto.setLongitude(tollCache.getLongitude());
            tollScreenInfoDto.setLatitude(tollCache.getLatitude());
            tollScreenInfoDto.setTollCode(tollCache.getTollCode());
            tollScreenInfoDto.setTollName(tollCache.getTollName());
            tollScreenInfoDto.setTollCodeMerge(tollCache.getTollCodeMerge());

            //从收费站昨日收费缓存中拿到收费金额排名并设置
            if(ElectromechanicalConstantPC.PERMISSION_LW.equals(orgLevel)
                    || ElectromechanicalConstantPC.PERMISSION_JT.equals(orgLevel)){
                tollScreenInfoDto.setTollFeeRank(yesterdayFee.get(cacheToMap.get(key).getTollCode()).getRankJT());
            } else if (ElectromechanicalConstantPC.PERMISSION_GY.equals(orgLevel)){
                String rankGY = yesterdayFee.get(cacheToMap.get(key).getTollCode()).getRankGY();
                tollScreenInfoDto.setTollFeeRank(yesterdayFee.get(cacheToMap.get(key).getTollCode()).getRankGY());
                //马回岭
                Map<String, TollStateCache> finalCacheToMap = cacheToMap;
                yesterdayFee.values().forEach(v -> {
                    finalCacheToMap.values().forEach(o -> {
                        if("马回岭收费站".equals(o.getTollName())){
                            tollScreenInfoDto.setTollFeeRank(yesterdayFee.get(finalCacheToMap.get(key).getTollCode()).getRankJT());
                        }
                    });
                });
            } else {
                tollScreenInfoDto.setTollFeeRank(yesterdayFee.get(cacheToMap.get(key).getTollCode()).getRankZX());
            }

            //判断收费站是否为春运保障收费站，从春运保障中拿到则为是，反之为否
            if (focusToll.containsKey(cacheToMap.get(key).getTollCode())) {
                tollScreenInfoDto.setFocusToll("1");
            }

            list.add(tollScreenInfoDto);
        }

        JSONObject cacheRealTimeEvent = RedisCacheConvertUtils.getCacheJsonObject("CACHE_REAL_TIME_EVENT");
        Map<String, JSONObject> closeToll = new HashMap<>();
        if(null != cacheRealTimeEvent)
        {
            JSONArray sealing = cacheRealTimeEvent.getJSONArray("sealing");
            if(!sealing.isEmpty())
            {
                for (int i = 0; i < sealing.size(); i++) {
                    JSONObject json = sealing.getJSONObject(i);
                    String name = json.getString("name");
                    if(!name.contains("收费站") && name.contains("站")) {
                        name = name.replaceAll("站", "") + "收费站";
                    }
                    closeToll.put(name, json);
                }
            }
        }

        // 将收费站数量
        long totalToll = list.stream().map(TollScreenInfoDto::getTollCodeMerge).distinct().count() - 3;
        if(ElectromechanicalConstantPC.PERMISSION_GLZX.equals(orgLevel) ||
                ElectromechanicalConstantPC.PERMISSION_GY.equals(orgLevel))
        {
            totalToll += 3;
        }
        long tollLaneCount = tollLaneMap.size();
        // 赣粤与管理中心收费站流量进行动态排序
        if(ElectromechanicalConstantPC.PERMISSION_GY.equals(orgLevel) ||
                ElectromechanicalConstantPC.PERMISSION_GLZX.equals(orgLevel) )
        {
            list.sort((o1, o2) -> Integer.parseInt(o2.getFlow()) - Integer.parseInt(o1.getFlow()));
            AtomicLong atomicInteger = new AtomicLong(1);
            long finalTotalToll = totalToll;
            list.forEach(v ->{
                if(atomicInteger.get() >= finalTotalToll){
                    v.setTollFlowRank(finalTotalToll + "");
                } else {
                    v.setTollFlowRank(atomicInteger.get() + "");
                }
                if(finalTotalToll < Long.parseLong(v.getTollFeeRank())){
                    v.setTollFeeRank(finalTotalToll + "");
                }

                atomicInteger.incrementAndGet();
            });
            // 过滤重复的收费站，用于计算车道管控数量
            List<String> tollCodeList = list.stream().map(TollScreenInfoDto::getTollCode).distinct().collect(Collectors.toList());
            // 获取key
            tollLaneCount = tollLaneMap.keySet().stream().filter(key -> {
                String substring = key.substring(0, key.indexOf("_"));
                return tollCodeList.contains(substring);
            }).count();
        }
        //收费站关闭数量
        closeCount = 0;
        for (TollScreenInfoDto v : list) {
            String tollName = v.getTollName();
            JSONObject json = closeToll.get(tollName);
            if(null != json)
            {
                v.setCloseType("00");
                v.setRampType(json.getString("rampType"));
                closeCount += 1;
            }else {
                v.setCloseType("11");
            }
        }
        // app端合并严重拥堵为拥堵
        if("phone".equals(callType)){
            for (TollScreenInfoDto dto : list) {
                if("4".equals(dto.getYdType())){
                    dto.setYdType("3");
                }
            }
        }
        // 当前用户按路段编码过滤拥堵缓存
        List<TollCongestionCache> currentYDList = YDMap.values().stream()
                .filter(e -> {
                    boolean flag = false;
                    String tollCode = e.getTollCode();
                    TollCache tollCache = cacheToMap2.get(tollCode);
                    if(tollCache != null){
                        flag = sectionCode.contains(tollCache.getSectionCode());
                    }
                    return flag;
                })
                .collect(Collectors.toList());

        tollScreenDataDto.setTollList(list);

        tollScreenDataDto.setCloseNumber(String.valueOf(closeCount));
        tollScreenDataDto.setYdNumber(String.valueOf(currentYDList.size()));
        //计算车道管控数量，直接用车道管控缓存的size
        tollScreenDataDto.setControlRate(String.valueOf(Optional.ofNullable(tollLaneCount).orElse(0L)));
        tollScreenDataDto.setTotalToll(totalToll);
        tollScreenDataDto.setLaneTotalCount(laneTotalCount);
        return JsonResult.ok(tollScreenDataDto);
    }

    //关闭类型（00：出入口关闭，01：入口关闭；10：出口关闭；11：正常）
    private String tollCloseType(Map<String, CacheTollInfo> tollInfoMap, String key, Map<String, List<TollLaneDto>> cacheListMap) {
        List<TollLaneDto> tollLaneList = cacheListMap.get(key);
        int count = 0;
        if (tollLaneList != null) {
            for (TollLaneDto t : tollLaneList) {
                if (t.getLaneStatus().equals("土建车道"))
                    count++;
            }
        }
        if (tollLaneList.size() == count || tollLaneList.size() == 0) {
            return "11";
        }

        CacheTollInfo cacheTollInfo = tollInfoMap.get(key);
        //入口开放车道数量
        BigDecimal inLaneOpenNumber = new BigDecimal(cacheTollInfo.getInLaneOpenNumber() == null ? "0" : cacheTollInfo.getInLaneOpenNumber());
        //出口开放车道数量
        BigDecimal outLaneOpenNumber = new BigDecimal(cacheTollInfo.getOutLaneOpenNumber() == null ? "0" : cacheTollInfo.getOutLaneOpenNumber());
        BigDecimal inTJ = new BigDecimal(cacheTollInfo.getInLaneTJNumber() == null ? "0" : cacheTollInfo.getInLaneTJNumber());
        BigDecimal outTJ = new BigDecimal(cacheTollInfo.getOutLaneTJNumber() == null ? "0" : cacheTollInfo.getOutLaneTJNumber());
        BigDecimal laneCount = new BigDecimal(cacheTollInfo.getLaneCount() == null ? "0" : cacheTollInfo.getLaneCount());

        BigDecimal bigDecimal = new BigDecimal("0");

        if (inTJ.add(outTJ).compareTo(laneCount) == 0) {
            return "11";
        } else if (inLaneOpenNumber.add(outLaneOpenNumber).compareTo(bigDecimal) == 0) {
            return "00";
        } else if (outLaneOpenNumber.compareTo(bigDecimal) == 0) {
            return "10";
        } else if (inLaneOpenNumber.compareTo(bigDecimal) == 0) {
            return "01";
        } else {
            return "11";
        }
    }


    @GetMapping("/rightBoard")
    @ApiOperation("收费站右侧面板")
    public JsonResult<TollRight> tollRightJsonResult() {
        CarTruckFlowDto carTruckFlowDto = carTruckProportion();
        CongestTotalDto congestTotalDto = congestTotal();
        CloseTotalDto closeTotalDto = closeTotal();

        Map<String, CacheTollYdTime> tollYdTimeMap = RedisCacheConvertUtils.getCacheToMap(CacheTollYdTime.class);
        List<SubCongestDto> subCongestDtos = new ArrayList<>();
        for (int i = 0; i < 48; i++) {
            SubCongestDto subCongestDto = new SubCongestDto();
            subCongestDto.setYdDuration(tollYdTimeMap.get(String.valueOf(i)).getTotalDuration());
            subCongestDto.setYdNumber(tollYdTimeMap.get(String.valueOf(i)).getTollCount());
            subCongestDto.setYdType(tollYdTimeMap.get(String.valueOf(i)).getStatus());
            subCongestDtos.add(subCongestDto);
        }

        TollRight tollRight = new TollRight();
        tollRight.setCarTruckFlowDto(carTruckFlowDto);
        tollRight.setCloseTotalDto(closeTotalDto);
        tollRight.setCongestTotalDto(congestTotalDto);
        tollRight.setSubCongestDto(subCongestDtos);
        return JsonResult.ok(tollRight);
    }


    //    @GetMapping("/carTruckProportion")
    //@ApiOperation("客货比")
    public CarTruckFlowDto carTruckProportion() {
        //获取每个收费站的客货车车流量，遍历计算总车流量之后算出客货比
        Map<String, CacheTollDayFlow> flowMap = RedisCacheConvertUtils.getCacheToMap(CacheTollDayFlow.class);

        //缓存中没有数据则返回默认值
        CarTruckFlowDto carTruckFlowDto = new CarTruckFlowDto();
        carTruckFlowDto.setCarFlow(0);
        carTruckFlowDto.setTruckFlo(0);
        carTruckFlowDto.setFlow(0);
        if (flowMap.size() == 0) {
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

        //计算客货比，以比例形式返回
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
        //从缓存中拿到每个收费站的封闭信息，遍历计算收费站的封闭情况
        Map<String, CacheTollageCloseTotal> closeStatisticMap = RedisCacheConvertUtils.getCacheToMap(CacheTollageCloseTotal.class);

        //如果缓存中没有数据则返回默认值
        CloseTotalDto closeTotalDto = new CloseTotalDto();
        closeTotalDto.setCloseCount(0);
        closeTotalDto.setCloseTime(0);
        if (closeStatisticMap.size() == 0) {
            return closeTotalDto;
        }

        //缓存中只有收费站此时是否封闭，所以需要看收费站封闭时间，封闭时间不为0则该收费站今天封闭过
        //计算所有收费站封闭总时长，并判断封闭时长不为0则封闭个数++
        int congestTime = 0;
        int closeCount = 0;
        for (String key : closeStatisticMap.keySet()) {
            if (closeStatisticMap.get(key).getCloseTime() == null) {
                congestTime += 0;
                closeCount += 0;
            } else {
                congestTime += Integer.parseInt(closeStatisticMap.get(key).getCloseTime());
                if (Integer.parseInt(closeStatisticMap.get(key).getCloseTime()) != 0) {
                    closeCount++;
                }
            }
        }
        closeTotalDto.setCloseCount(closeCount);
        closeTotalDto.setCloseTime(congestTime);
        return closeTotalDto;
    }

    @GetMapping("/detailsFee")
    @ApiOperation("收费业务详情")
    public JsonResult<DetailsFeeDto> getDetailsFee() {
        DetailsFeeDto detailsFeeDto = new DetailsFeeDto();
        // 获取权限数据
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        if(null == permissionInfo){
            return JsonResult.ok(detailsFeeDto);
        }

        CacheCurrentMonthActualCharge cacheCurrentMonthActualCharge = RedisCacheConvertUtils.getCacheWithSuffix(() -> RedisCacheConvertUtils.getCache(CacheCurrentMonthActualCharge.class), "_" + permissionInfo.getOrgCode());
        CacheCurrentYearActualCharge cacheCurrentYearActualCharge = RedisCacheConvertUtils.getCacheWithSuffix(() -> RedisCacheConvertUtils.getCache(CacheCurrentYearActualCharge.class), "_" + permissionInfo.getOrgCode());

        cacheCurrentMonthActualCharge.getLastYearMonthCharge()
                .sort((o1, o2) -> Integer.parseInt(o1.getDay().substring(0, o1.getDay().length() - 1)) - Integer.parseInt(o2.getDay().substring(0, o2.getDay().length() - 1)));

        cacheCurrentMonthActualCharge.getCurrentMonthCharge()
                .sort((o1, o2) -> Integer.parseInt(o1.getDay().substring(0, o1.getDay().length() - 1)) - Integer.parseInt(o2.getDay().substring(0, o2.getDay().length() - 1)));

        cacheCurrentMonthActualCharge.getCurrentYearLastMonthCharge().sort(Comparator.comparing(x -> Integer.valueOf(x.getDay().replace("日",""))));
        cacheCurrentMonthActualCharge.getLastYearLastMonthCharge().sort(Comparator.comparing(x -> Integer.valueOf(x.getDay().replace("日",""))));
        cacheCurrentMonthActualCharge.getLastYearNextMonthCharge().sort(Comparator.comparing(x -> Integer.valueOf(x.getDay().replace("日",""))));

        List<LastYearMonthChargeDto> currentYearLastMonthCharge = cacheCurrentMonthActualCharge.getCurrentYearLastMonthCharge();

        //分割本年上月数据
        List<List<LastYearMonthChargeDto>> lists = handleRecentlyData(currentYearLastMonthCharge);

        cacheCurrentMonthActualCharge.setCurrentYearLastMonthCharge(lists.get(0));//实线
        cacheCurrentMonthActualCharge.setCurrentYearLastMonthChargeNew(lists.get(1));//虚线(近十天)


        cacheCurrentYearActualCharge.getLastYearMonthCharge()
                .sort(Comparator.comparingInt(o -> Integer.parseInt(o.getMonth().substring(0, o.getMonth().length() - 1))));
        cacheCurrentYearActualCharge.getCurrentYearMonthCharge()
                .sort(Comparator.comparingInt(o -> Integer.parseInt(o.getMonth().substring(0, o.getMonth().length() - 1))));

        //更改为判断list长度和本月序号
        Calendar instance = Calendar.getInstance();
        int size = cacheCurrentYearActualCharge.getCurrentYearMonthCharge().size();
        if(instance.get(Calendar.MONTH)+1 == size){
            cacheCurrentYearActualCharge.getCurrentYearMonthCharge().remove(size-1);
        }

        /* 测试数据 */
        /*cacheCurrentMonthActualCharge.setCurrentYearLastMonthCharge(getList(-1));
        cacheCurrentMonthActualCharge.setLastYearLastMonthCharge(getList(-1));
        cacheCurrentMonthActualCharge.setLastYearNextMonthCharge(getList(1));*/

        detailsFeeDto.setCacheCurrentMonthActualCharge(cacheCurrentMonthActualCharge);
        detailsFeeDto.setCacheCurrentYearActualCharge(cacheCurrentYearActualCharge);
        return JsonResult.ok(detailsFeeDto);
    }

    /**
     * 分隔上月数据
     * @param currentYearLastMonthCharge 上月缓存数据集
     * @return 分隔后的数据集
     */
    private List<List<LastYearMonthChargeDto>> handleRecentlyData(List<LastYearMonthChargeDto> currentYearLastMonthCharge){
        List<List<LastYearMonthChargeDto>> rtnList = new ArrayList<>();
        List<LastYearMonthChargeDto> oldList = new ArrayList<>();//实线
        List<LastYearMonthChargeDto> newList = new ArrayList<>();//虚线(近十天)

        //上月总天数
        DateTime lastMonth = DateUtil.endOfMonth(DateUtil.lastMonth());
        int length = Integer.parseInt(DateUtil.format(lastMonth, "dd"));
        int size = currentYearLastMonthCharge.size();
        //判断参数集合是否缺失数据
        for (int i = 0; i < length; i++) {
            if(i < size)
            {
                LastYearMonthChargeDto dto = currentYearLastMonthCharge.get(i);
                //实际日期
                int actualDay = i+1;
                if(dto != null && StringUtils.isNotEmpty(dto.getDay())){
                    String day = dto.getDay();
                    String substring = day.substring(0, day.length()-1);
                    if(!substring.equals(String.valueOf(actualDay))){
                        currentYearLastMonthCharge.add(i, new LastYearMonthChargeDto(actualDay +"日",""));
                    }
                }else{
                    currentYearLastMonthCharge.add(i, new LastYearMonthChargeDto(actualDay +"日",""));
                }
            }
        }

        //当月日期数
        int nowDay = DateUtil.thisDayOfMonth();
        //偏移量
        int offNum = 11 - nowDay;
        if(offNum > 0){
            //计算分隔点日期: 月末日期 - 偏移量
            //画线起始点需要多一个点,多减去一天
            int splitDay = length - offNum - 1;
            for (int i = 0; i < length; i++) {
                if(i < size)
                {
                    LastYearMonthChargeDto dto = currentYearLastMonthCharge.get(i);
                    //当前日期
                    int dayInt = i+1;
                    if (i>=splitDay){
                        newList.add(dto);
                        if(i>splitDay){
                            oldList.add(new LastYearMonthChargeDto(dayInt +"日",""));
                        }else if(i==splitDay){
                            oldList.add(dto);
                        }
                    }else{
                        newList.add(new LastYearMonthChargeDto(dayInt +"日",""));
                        oldList.add(dto);
                    }
                }
            }
        }

        rtnList.add(oldList);
        rtnList.add(newList);
        return rtnList;
    }

    public List<LastYearMonthChargeDto> getList(int add){
        List<LastYearMonthChargeDto> list = new ArrayList<>();
        for (int i = 0; i < getDayOfMonth(add); i++) {
            LastYearMonthChargeDto lastYearMonthChargeDto = new LastYearMonthChargeDto();
            lastYearMonthChargeDto.setDay(i+1+"日");
            int random = (int) (4000 + Math.random() * 2000);
            lastYearMonthChargeDto.setMoney(random + "");
            list.add(lastYearMonthChargeDto);
        }
        return list;
    }

    @GetMapping("/overGovernanceToll")
    @ApiOperation("治超收费站列表")
    public JsonResult<List<OverGovernanceTollDto>> getOverGovernanceToll(){
        List<OverGovernanceTollDto> resultList = new ArrayList<>();

        TreeMap<String, String> header = getSignHeader();
        TreeMap<String, Object> param = new TreeMap<>();
        // 加入签名
        CameraSignUtils.sign(header, param);
        try {
            JSONObject resource = trafficFlowService.getTollList(header, param);
            if(!resource.getInteger("code").equals(JsonResult.STATUS_CODE_OK)) return JsonResult.error(resource.getString("msg"));
            JSONArray resArray = resource.getJSONArray("obj");

            if(CollectionUtil.isNotEmpty(resArray)){
                resultList = resArray.stream().map(item -> {
                    JSONObject json = JSONObject.parseObject(item.toString());
                    json.put("longitude", json.getString("lon"));
                    json.put("latitude", json.getString("lat"));
                    return json.toJavaObject(OverGovernanceTollDto.class);
                }).collect(Collectors.toList());
            }
        } catch (Exception e) {
            log.error("治超收费站列表接口请求失败！", e);
            return JsonResult.error("治超收费站列表接口请求失败!");
        }
        return JsonResult.ok(resultList);
    }

    @GetMapping("/overGovernanceVehicle/{tollCode}")
    @ApiOperation("治超车辆列表")
    public JsonResult<List<OverGovernanceVehicleDto>> getOverGovernanceVehicle(@PathVariable String tollCode){
        if(StrUtil.isEmpty(tollCode)){
            return JsonResult.error("服务区编码不能为空");
        }

        List<OverGovernanceVehicleDto> resultList = new ArrayList<>();
        // 测试数据
        /*OverGovernanceVehicleDto dto = new OverGovernanceVehicleDto();
        dto.setPlateNo("赣A8888");
        dto.setPlateType("1");
        dto.setTotalWeight("1234");
        dto.setOverloadRate("50%");
        dto.setWeighTime("2022-08-12");
        resultList.add(dto);*/

        TreeMap<String, String> header = getSignHeader();
        TreeMap<String, Object> param = new TreeMap<>();
        param.put("tollCode", tollCode);
        // 加入签名
        CameraSignUtils.sign(header, param);
        try {
            JSONObject resource = trafficFlowService.getVehicleList(header,tollCode);

            if(!resource.getInteger("code").equals(JsonResult.STATUS_CODE_OK)) return JsonResult.error(resource.getString("msg"));
            JSONArray resArray = resource.getJSONArray("obj");
            if(CollectionUtil.isNotEmpty(resArray)){
                resultList = resArray.stream().map(item -> {
                    JSONObject json = JSONObject.parseObject(item.toString());
                    return json.toJavaObject(OverGovernanceVehicleDto.class);
                }).collect(Collectors.toList());
            }

        } catch (Exception e) {
            log.error("治超车辆列表接口请求失败！", e);
            return JsonResult.error("治超车辆列表接口请求失败!");
        }
        return JsonResult.ok(resultList);
    }

    @GetMapping("/overGovernanceVehicleDetail/{id}")
    @ApiOperation("治超车辆详情")
    public JsonResult<OverGovernanceVehicleDetailDto> getOverGovernanceDetail(@PathVariable String id){
        if(StrUtil.isEmpty(id)){
            return JsonResult.error("id不能为空");
        }

        OverGovernanceVehicleDetailDto result = new OverGovernanceVehicleDetailDto();

        TreeMap<String, String> header = getSignHeader();
        TreeMap<String, Object> param = new TreeMap<>();
        param.put("id", id);

        // 加入签名
        CameraSignUtils.sign(header, param);
        try {
            JSONObject resource = trafficFlowService.getVehicleInfo(header,id);

            if(!resource.getInteger("code").equals(JsonResult.STATUS_CODE_OK)) return JsonResult.error(resource.getString("msg"));
            JSONObject resJson = resource.getJSONObject("obj");
            String videoUrl = resJson.getString("processVideo");
            resJson.put("videoUrl", videoUrl);
            if(CollectionUtil.isNotEmpty(resJson)){
                result = resJson.toJavaObject(OverGovernanceVehicleDetailDto.class);
            }

        } catch (Exception e) {
            log.error("治超车辆详情接口请求失败！", e);
            return JsonResult.error("治超车辆详情接口请求失败!");
        }
        return JsonResult.ok(result);
    }

    public int getDayOfMonth(int add){
        Calendar aCalendar = Calendar.getInstance(Locale.CHINA);
        aCalendar.set(Calendar.MONTH, aCalendar.get(Calendar.MONTH) + add);
        int day=aCalendar.getActualMaximum(Calendar.DAY_OF_MONTH);
        return day;
    }

    // 获取签名用头部
    private TreeMap<String, String> getSignHeader() {
        TreeMap<String, String> header = new TreeMap<>();
        header.put("appID", "APL");
        header.put("nonce", RandomStringUtils.randomAlphabetic(12));
        header.put("timestamp", DateFormatUtils.format(new Date(), "yyyyMMddHHmmss"));
        header.put("secretKey", "45d6a321-fcba-4d38-9595-c04ffe90a6c6");
        return header;
    }
}
