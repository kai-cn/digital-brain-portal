package com.kingroad.brainui.pc.tollAge.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUnit;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.support.ExcelTypeEnum;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.dtflys.forest.exceptions.ForestRuntimeException;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageInfo;
import com.google.common.collect.Lists;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.constant.LaneTypeConstant;
import com.kingroad.brainui.pc.cacheentity.basics.OrgTollGantryCountCache;
import com.kingroad.brainui.pc.cacheentity.basics.TollCongestionCache;
import com.kingroad.brainui.pc.cacheentity.toll.CacheTollInAndOutFlowRank;
import com.kingroad.brainui.pc.cacheentity.toll.CacheTollInfo;
import com.kingroad.brainui.pc.cacheentity.toll.gy.GYCacheTollInAndOutFlowRank;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.pc.tollAge.dto.*;
import com.kingroad.brainui.pc.tollAge.enums.CeCfEnum;
import com.kingroad.brainui.pc.tollAge.excel.Custemhandler;
import com.kingroad.brainui.pc.tollAge.service.TollageService;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import com.kingroad.brainui.web.flow.client.TrafficFlowService;
import com.kingroad.brainui.web.video.util.CameraSignUtils;
import com.kuiren.dicts.domain.TXtDict;
import com.kuiren.dicts.serivce.DictService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.DateFormatUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Service
@Slf4j
public class TollageServiceImpl implements TollageService {

    @Autowired
    private CacheUtil cacheUtil;
    @Resource
    private TrafficFlowService trafficFlowService;
    @Resource
    private PermissionService permissionService;
    @Resource
    private DictService dictService;

    @Override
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

        CacheTollInfo cacheTollInfo = RedisCacheConvertUtils.getCacheByKey(tollCode, CacheTollInfo.class);
        JSONObject cacheRealTimeEvent = RedisCacheConvertUtils.getCacheJsonObject("CACHE_REAL_TIME_EVENT");
        JSONObject closeJson = null;
        if(null != cacheRealTimeEvent)
        {
            JSONArray sealing = cacheRealTimeEvent.getJSONArray("sealing");
            if(!sealing.isEmpty())
            {
                for (int i = 0; i < sealing.size(); i++) {
                    JSONObject json = sealing.getJSONObject(i);
                    String name = json.getString("name");
                    if(cacheTollInfo.getTollgateName().equals(name))
                    {
                        closeJson = json;
                        break;
                    }
                }
            }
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
        if(null == closeJson)
        {
            tollOftenFlushDataDto.setCloseType("1");
        }else {
            tollOftenFlushDataDto.setCloseType(closeJson.getString("rampType"));
            tollOftenFlushDataDto.setCloseTime(closeJson.getString("foundTime"));
            tollOftenFlushDataDto.setCloseDirect(closeJson.getString("direction"));
            tollOftenFlushDataDto.setSecReport(closeJson.getString("detail"));
        }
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
//                    if("1".equals(ydBdCacheMap.get(key).getState())){
//                        tollOftenFlushDataDto.setYdType("1");
//                    }else if("2".equals(ydBdCacheMap.get(key).getState())){
//                        tollOftenFlushDataDto.setYdType("2");
//                    }else if("3".equals(ydBdCacheMap.get(key).getState())) {
//                        tollOftenFlushDataDto.setYdType("3");
//                    }else if("4".equals(ydBdCacheMap.get(key).getState()) || "5".equals(ydBdCacheMap.get(key).getState())) {
//                        tollOftenFlushDataDto.setYdType("4");
//                    }
                    tollOftenFlushDataDto.setYdType(ydBdCacheMap.get(key).getState());
//                    tollOftenFlushDataDto.setDirection(ydBdCacheMap.get(key).getDirectionName());
                    tollOftenFlushDataDto.setDirection(ydBdCacheMap.get(key).getInOut());
//                    tollOftenFlushDataDto.setDuration(ydBdCacheMap.get(key).getDuration());
                    tollOftenFlushDataDto.setDuration(ydBdCacheMap.get(key).getCongestDuration());
                    tollOftenFlushDataDto.setLength(ydBdCacheMap.get(key).getCongestLength());
                    break;
                } else {
                    tollOftenFlushDataDto.setYdType("0");
                    tollOftenFlushDataDto.setDirection("");
                    tollOftenFlushDataDto.setDuration("");
                    tollOftenFlushDataDto.setLength("");
                }
            }
        } else {
            tollOftenFlushDataDto.setYdType("0");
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

    @Override
    public JsonResult<JSONObject> queryFlowFormData(PermissionDto permissionInfo, FlowQueryDto dto, Integer pageSize, Integer pageNum) {
        TreeMap<String, String> header = getSignHeader();
        TreeMap<String, Object> param = new TreeMap<>();
        param.put("isGantry", StrUtil.isEmpty(dto.getIsGantry()) ? "1":dto.getIsGantry());
        param.put("orgCode", permissionInfo.getOrgCode());
        String inOut = StrUtil.isEmpty(dto.getInout()) ? "":dto.getInout();
        if("2".equals(inOut)){
            inOut = "";
        }
        param.put("inOut", inOut);
        param.put("orderBy", StrUtil.isEmpty(dto.getOrderBy()) ? "desc":dto.getOrderBy());
        String startTime = StrUtil.isEmpty(dto.getStartTime()) ? LocalDate.now().minusDays(1).toString():dto.getStartTime();
        String endTime = StrUtil.isEmpty(dto.getEndTime()) ? LocalDate.now().toString():dto.getEndTime();
        param.put("timeMin", startTime.concat(" 00:00:00"));
        param.put("timeMax", endTime.concat(" 23:59:59"));
        String flowType = dto.getFlowType();
        flowType = StrUtil.isEmpty(flowType) ? "0" : flowType;
        flowType = "1".equals(flowType) ? "1" : ("2".equals(flowType) ? "2":"0");
        param.put("type", flowType);
        param.put("exType", dto.getExType() == null ? "0" : dto.getExType());

        JSONObject jsonObject = new JSONObject();
        PageInfo<TrafficFlowFormDto> pageInfo = new PageInfo<>();

        // 加入签名
        CameraSignUtils.sign(header, param);
        try {
            // 发送请求
            JSONObject resource = trafficFlowService.get(header, param);

            if(!resource.getInteger("code").equals(JsonResult.STATUS_CODE_OK)) return JsonResult.error(resource.getString("msg"));
            JSONObject obj = resource.getJSONObject("obj");
            // 合计数据
            TrafficFlowFormDto countDto = new TrafficFlowFormDto();
            countDto.setZps(obj.getString("brainCount"));
            countDto.setLss(obj.getString("lwsfCount"));
            countDto.setDiffVal(obj.getString("zce"));
            countDto.setDiffRate(obj.getString("zcf"));
            countDto.setPreDiffRate(obj.getString("prezcf"));
            countDto.setHbzf(obj.getString("hbzf"));

            JSONArray list = obj.getJSONArray("list");

            if(CollectionUtil.isNotEmpty(list)){
                List<TrafficFlowFormDto> tempList = list.stream().map(item -> {
                    TrafficFlowFormDto formDto = new TrafficFlowFormDto();
                    JSONObject json = JSONObject.parseObject(String.valueOf(item));
                    formDto.setOrgName(json.getString("org_name"));
                    formDto.setSectionName(json.getString("section_name"));
                    formDto.setCrossName(json.getString("crossName"));
                    formDto.setZps(json.getString("zps"));
                    formDto.setLss(json.getString("lss"));
                    formDto.setDiffVal(json.getString("ce"));
                    formDto.setDiffRate(json.getString("cf"));
                    formDto.setPreDiffRate(json.getString("precf"));
                    formDto.setHbzf(json.getString("prece"));
                    formDto.setDateStr(json.getString("statistics_date"));
                    formDto.setInout(json.getString("in_out"));
                    return formDto;
                }).collect(Collectors.toList());

                pageInfo = this.startPage(tempList, pageNum, pageSize);
                jsonObject = JSONObject.parseObject(JSON.toJSONString(pageInfo));
            }
            else{
                List<TrafficFlowFormDto> dtos = new ArrayList<>();
                pageInfo = this.startPage(dtos, pageNum, pageSize);
                jsonObject = JSONObject.parseObject(JSON.toJSONString(pageInfo));
            }
            jsonObject.put("statistics",countDto);
        } catch (ForestRuntimeException e) {
            log.error("省界/收费站/门架数据请求失败！", e);
            return JsonResult.error(e.getMessage());
        }
        return JsonResult.ok(jsonObject);
    }

    @Override
    public void exportExcel(PermissionDto permissionInfo, FlowQueryDto dto, HttpServletResponse response) {
        TreeMap<String, String> header = getSignHeader();
        TreeMap<String, Object> param = new TreeMap<>();
        param.put("isGantry", StrUtil.isEmpty(dto.getIsGantry()) ? "1":dto.getIsGantry());
        param.put("orgCode", permissionInfo.getOrgCode());
        String inOut = StrUtil.isEmpty(dto.getInout()) ? "":dto.getInout();
        if("2".equals(inOut)){
            inOut = "";
        }
        param.put("inOut", inOut);
        param.put("orderBy", StrUtil.isEmpty(dto.getOrderBy()) ? "desc":dto.getOrderBy());
        String startTime = StrUtil.isEmpty(dto.getStartTime()) ? LocalDate.now().minusDays(1).toString():dto.getStartTime();
        String endTime = StrUtil.isEmpty(dto.getEndTime()) ? LocalDate.now().toString():dto.getEndTime();
        param.put("timeMin", startTime.concat(" 00:00:00"));
        param.put("timeMax", endTime.concat(" 23:59:59"));
        String flowType = dto.getFlowType();
        flowType = StrUtil.isEmpty(flowType) ? "0" : flowType;
        flowType = "1".equals(flowType) ? "1" : ("2".equals(flowType) ? "2":"0");
        param.put("type", flowType);
        param.put("exType", dto.getExType() == null ? "0" : dto.getExType());

        List<List<String>> rtnList = new ArrayList<>();
        // 加入签名
        CameraSignUtils.sign(header, param);
        try {
            // 发送请求
            JSONObject resource = trafficFlowService.get(header, param);

            if(!resource.getInteger("code").equals(JsonResult.STATUS_CODE_OK)){
                response.resetBuffer();
                response.setContentType("application/json");
                response.setCharacterEncoding("utf-8");
                Map<String, String> map = new HashMap<String, String>();
                map.put("status", "failure");
                map.put("message", "省界/收费站/门架数据请求失败");
                try {
                    response.getWriter().println(JSON.toJSONString(map));
                } catch (IOException e1) {
                    e1.printStackTrace();
                }
            };
            JSONObject obj = resource.getJSONObject("obj");
            // 合计数据
            List<String> countDto = new ArrayList<>();
//            TrafficFlowFormDto countDto = new TrafficFlowFormDto();
//            countDto.setZps(obj.getString("brainCount"));
//            countDto.setLss(obj.getString("lwsfCount"));
//            countDto.setDiffVal(obj.getString("zce"));
//            countDto.setDiffRate(obj.getString("zcf"));
//            countDto.setPreDiffRate(obj.getString("prezcf"));
//            countDto.setHbzf(obj.getString("hbzf"));

            countDto.add("");
            countDto.add("");
            countDto.add("");
            countDto.add(obj.getString("brainCount"));
            countDto.add(obj.getString("lwsfCount"));
            countDto.add(obj.getString("zce"));
            countDto.add(obj.getString("zcf"));
            if("0".equals(dto.getExType())) {
                countDto.add(obj.getString("prezcf"));
                countDto.add(obj.getString("hbzf"));
            }else{
                countDto.add("");
                countDto.add("");
            }

            JSONArray list = obj.getJSONArray("list");

            if(CollectionUtil.isNotEmpty(list)){
                List<List<String>> tempList = list.stream().map(item -> {
                    JSONObject json = JSONObject.parseObject(String.valueOf(item));
                    List<String> map = new ArrayList<>();
//                    TrafficFlowFormDto formDto = new TrafficFlowFormDto();
//                    formDto.setOrgName(json.getString("org_name"));
//                    formDto.setSectionName(json.getString("section_name"));
//                    formDto.setCrossName(json.getString("crossName"));
//                    formDto.setZps(json.getString("zps"));
//                    formDto.setLss(json.getString("lss"));
//                    formDto.setDiffVal(json.getString("ce"));
//                    formDto.setDiffRate(json.getString("cf"));
//                    formDto.setPreDiffRate(json.getString("precf"));
//                    formDto.setHbzf(json.getString("prece"));

                    map.add(json.getString("org_name"));
                    map.add(json.getString("section_name"));
                    map.add(json.getString("crossName"));
                    map.add(json.getString("zps"));
                    map.add(json.getString("lss"));
                    map.add(json.getString("ce"));
                    map.add(json.getString("cf"));
                    if("0".equals(dto.getExType())) {
                        map.add(json.getString("precf"));
                        map.add(json.getString("prece"));
                    }else{
                        map.add(json.getString("statistics_date"));
                        if("1".equals(dto.getIsGantry()))
                        {
                            map.add(json.getString("in_out").equals("0") ? "入省" : "出省");
                        }else if("3".equals(dto.getIsGantry()))
                        {
                            map.add(json.getString("in_out").equals("0") ? "上行" : "下行");
                        }else{
                            map.add(json.getString("in_out").equals("0") ? "入口" : "出口");
                        }
                    }
                    return map;
                }).collect(Collectors.toList());
                rtnList = tempList;
                rtnList.add(0, countDto);
            }
            else{
                rtnList = new ArrayList<>();
            }
        } catch (ForestRuntimeException e) {
            log.error("省界/收费站/门架数据请求失败！", e);

            response.resetBuffer();
            response.setContentType("application/json");
            response.setCharacterEncoding("utf-8");
            Map<String, String> map = new HashMap<String, String>();
            map.put("status", "failure");
            map.put("message", "省界/收费站/门架数据请求失败");
            try {
                response.getWriter().println(JSON.toJSONString(map));
            } catch (IOException e1) {
                e1.printStackTrace();
            }
        }

        String crossName = "0".equals(dto.getIsGantry()) ? "收费站" : ("1".equals(dto.getIsGantry()) ? "省界" : "门架");
        String startStr = dto.getStartTime();
        String endStr = dto.getEndTime();
        startStr = StrUtil.isEmpty(dto.getStartTime()) ? LocalDate.now().minusDays(1).toString() : startStr;
        endStr = StrUtil.isEmpty(dto.getEndTime()) ? LocalDate.now().toString() : endStr;
        int diff = (int) DateUtil.between(DateUtil.parseDate(startStr), DateUtil.parseDate(endStr), DateUnit.DAY) + 1;
        DateTime parse = DateUtil.parse(startStr, "yyyy-MM-dd");
        String offsetStart = DateUtil.format(DateUtil.offsetDay(parse, -(diff)), "yyyy-MM-dd");
        String offsetEnd = DateUtil.format(DateUtil.offsetDay(parse, -1), "yyyy-MM-dd");
        String preDiffRate = "前" + diff + "天偏差率 \r\n" +
                offsetStart + "~" + offsetEnd + "偏差率";

        try {
            response.setCharacterEncoding("UTF-8");
            response.setHeader("content-Type", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode("flowData" + ExcelTypeEnum.XLSX.getValue(), "UTF-8"));
            EasyExcel.write(response.getOutputStream())
                    .sheet("flowData")
                    .head(head(crossName, preDiffRate, dto.getExType(), dto.getIsGantry()))
                    .registerWriteHandler(new Custemhandler())
                    .doWrite(rtnList);
        } catch (Exception e) {
            response.resetBuffer();
            response.setContentType("application/json");
            response.setCharacterEncoding("utf-8");
            Map<String, String> map = new HashMap<String, String>();
            map.put("status", "failure");
            map.put("message", "下载文件失败" + e.getMessage());
            try {
                response.getWriter().println(JSON.toJSONString(map));
            } catch (IOException e1) {
                e1.printStackTrace();
            }
        }
    }

    @Override
    public JsonResult<TrafficFlowOrg> queryOrgData(FlowQueryDto dto) {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();

        TreeMap<String, String> header = getSignHeader();
        TreeMap<String, Object> param = new TreeMap<>();

        boolean isFilter = false;
        String condition = "";
        String dictTypeCode = dto.getDictTypeCode();
        String[] values = dto.getValues();
        if(StringUtils.isNotEmpty(dictTypeCode) && values.length>0){
            List<String> valueList = Arrays.asList(dto.getValues());
            // sql条件拼接
            isFilter = true;
            String czCode = CeCfEnum.CZ.getCode();
            String gtrStr = "";
            if(dictTypeCode.equals(czCode)){
                gtrStr = "gtr." + CeCfEnum.CZ.getStr();
            }else{
                gtrStr = "gtr." + CeCfEnum.CF.getStr();
            }
            for (String val : valueList) {
                condition += gtrStr + val + " or ";
            }
            String substring = condition.substring(0, condition.lastIndexOf(" or "));
            condition = "(" + substring + ")";
        }

        String isGantry = StrUtil.isEmpty(dto.getIsGantry()) ? "1" : dto.getIsGantry();
        String isGantryParam = null;
        if("4".equals(isGantry)){ //管理中心-收费站
            isGantryParam = "0";
        }else if("5".equals(isGantry)){ //管理中心-门架
            isGantryParam = "3";
        }
        param.put("isGantry", isGantryParam);
        param.put("orgCode", permissionInfo.getOrgCode());
        String inOut = StrUtil.isEmpty(dto.getInout()) ? "":dto.getInout();
        if("2".equals(inOut)){
            inOut = "";
        }
        param.put("inOut", inOut);
        String startTime = StrUtil.isEmpty(dto.getStartTime()) ? LocalDate.now().minusDays(1).toString():dto.getStartTime();
        String endTime = StrUtil.isEmpty(dto.getEndTime()) ? LocalDate.now().toString():dto.getEndTime();
        param.put("timeMin", startTime.concat(" 00:00:00"));
        param.put("timeMax", endTime.concat(" 23:59:59"));
        param.put("gtrStr", isFilter ? condition:"");

        TrafficFlowOrg trafficFlowOrg = new TrafficFlowOrg();

        List<String> countList = new ArrayList<>();
        List<String> abnormal = new ArrayList<>();

        List<AbnormalDto> dtos = new ArrayList<>();
        // 加入签名
        CameraSignUtils.sign(header, param);
        try {
            JSONObject resource = trafficFlowService.getOrg(header, param);

            if(!resource.getInteger("code").equals(JsonResult.STATUS_CODE_OK)) return JsonResult.error(resource.getString("msg"));
            JSONObject obj = resource.getJSONObject("obj");
            JSONArray list = obj.getJSONArray("list");

            if(CollectionUtil.isNotEmpty(list)){
                Map<String, OrgTollGantryCountCache> countCacheMap = RedisCacheConvertUtils.getCacheToMap(OrgTollGantryCountCache.class);
                countCacheMap.remove("null");

                if(ElectromechanicalConstantPC.PERMISSION_GLZX.equals(permissionInfo.getOrgLevel())){
                    //管理中心车道/门架数
                    OrgTollGantryCountCache orgCrossCount = RedisCacheConvertUtils.getCacheByKey(permissionInfo.getOrgCode(), OrgTollGantryCountCache.class);
                    if("4".equals(isGantry)){
                        countList.add(orgCrossCount.getTollCount());
                    }else{
                        countList.add(orgCrossCount.getGantryCount());
                    }
                }else{
                    // 集团|路网: 汇总所有管理中心车道/门架数
                    countCacheMap.forEach((k,v) -> {
                        if("4".equals(isGantry)){
                            countList.add(v.getTollCount());
                        }else{
                            countList.add(v.getGantryCount());
                        }
                    });
                }
                // 按管理中心分组
                Map<String, List<Object>> orgMap = list.stream().collect(Collectors.groupingBy(item -> JSONObject.parseObject(String.valueOf(item)).getString("orgCode")));

                // 统计天数
                long period = getDaySub(startTime, endTime);

                for (Map.Entry<String, List<Object>> entry : orgMap.entrySet()) {
                    AbnormalDto tempDto = new AbnormalDto();

                    String k = entry.getKey();
                    List<Object> v = entry.getValue();
                    Integer reduce = v.stream().map(item -> {
                        JSONObject json = JSONObject.parseObject(String.valueOf(item));
                        return json.getInteger("gzs");
                    }).reduce(0, Integer::sum);
                    abnormal.add(String.valueOf(reduce)); //异常
                    tempDto.setAbnormal(String.valueOf(reduce));
                    // 日均故障数: 异常/统计天数
                    BigDecimal failure = new BigDecimal(reduce).divide(new BigDecimal(period), 2, BigDecimal.ROUND_HALF_UP);
                    tempDto.setDailyFailure(failure.toPlainString());
                    // 日均合格率: 1-日均故障数/门架（车道）数量
                    String totalCount;
                    if ("4".equals(isGantry)) { //收费站
                        totalCount = countCacheMap.get(k).getTollCount();
                    } else {
                        totalCount = countCacheMap.get(k).getGantryCount();
                    }

                    BigDecimal qualified = new BigDecimal("100").multiply(BigDecimal.ONE.subtract(new BigDecimal(reduce).divide(new BigDecimal(totalCount).multiply(new BigDecimal(period)), 4, BigDecimal.ROUND_HALF_UP))).setScale(2);
                    tempDto.setDailyQualified(qualified.toPlainString());
                    tempDto.setOrgName(countCacheMap.get(k).getOrgName());
                    dtos.add(tempDto);
                }

                // 补充接口遗漏管理中心数据
                List<String> orgNameList = dtos.stream().map(AbnormalDto::getOrgName).collect(Collectors.toList());
                List<String> missOrgNameList = new ArrayList<>();
                countCacheMap.forEach((k,v) -> {
                    String orgName = v.getOrgName();
                    if(!orgNameList.contains(orgName)){
                        missOrgNameList.add(orgName);
                    }
                });
                for (String name : missOrgNameList) {
                    AbnormalDto orgDto = new AbnormalDto();
                    orgDto.setOrgName(name);
                    orgDto.setAbnormal("0");
                    orgDto.setDailyFailure("0.0");
                    orgDto.setDailyQualified("100");
                    dtos.add(orgDto);
                }

                // 按合格率排序
                String orderBy = dto.getOrderBy();
                if("desc".equals(orderBy)){
                    dtos.sort(((o1, o2) -> {
                        BigDecimal bd1 = new BigDecimal(o1.getDailyQualified());
                        BigDecimal bd2 = new BigDecimal(o2.getDailyQualified());
                        return bd1.compareTo(bd2);
                    }));
                }else{
                    dtos.sort(((o1, o2) -> {
                        BigDecimal bd1 = new BigDecimal(o1.getDailyQualified());
                        BigDecimal bd2 = new BigDecimal(o2.getDailyQualified());
                        return bd2.compareTo(bd1);
                    }));
                }

                // 总车道数
                Integer reduce = countList.stream().map(Integer::parseInt).reduce(0, Integer::sum);
                // 总异常数
                Integer totalAbnormal = abnormal.stream().map(Integer::parseInt).reduce(0, Integer::sum);
                // 总日均故障数
                BigDecimal totalFailure = new BigDecimal(totalAbnormal).divide(new BigDecimal(period), 2, BigDecimal.ROUND_HALF_UP);
                // 总日均合格率
                BigDecimal totalQualified = new BigDecimal("100").multiply(BigDecimal.ONE.subtract(new BigDecimal(totalAbnormal).divide(new BigDecimal(reduce).multiply(new BigDecimal(period)), 4, BigDecimal.ROUND_HALF_UP))).setScale(2);

                trafficFlowOrg.setCrossTotal(String.valueOf(reduce));
                trafficFlowOrg.setAbnormalTotal(String.valueOf(totalAbnormal));
                trafficFlowOrg.setDailyFailureTotal(String.valueOf(totalFailure));
                trafficFlowOrg.setDailyQualifiedTotal(String.valueOf(totalQualified));
                trafficFlowOrg.setDtos(dtos);
            }

        } catch (ForestRuntimeException e) {
            log.error("管理中心-收费站/门架接口请求失败！", e);
            return JsonResult.error("管理中心-收费站/门架接口调用异常");
        }
        return JsonResult.ok(trafficFlowOrg);
    }

    @Override
    public JsonResult<List<TrafficFlowOrgForm>> queryOrgFormData(FlowQueryDto dto) {
        List<TrafficFlowOrgForm> rtnList = new ArrayList<>();

        PermissionDto permissionInfo = permissionService.getPermissionInfo();

        TreeMap<String, String> header = getSignHeader();
        TreeMap<String, Object> param = new TreeMap<>();

        boolean isFilter = false;
        String condition = "";
        String dictTypeCode = dto.getDictTypeCode();
        String[] values = dto.getValues();
        if(StringUtils.isNotEmpty(dictTypeCode) && values.length>0){
            List<String> valueList = Arrays.asList(dto.getValues());
            // sql条件拼接
            isFilter = true;
            String czCode = CeCfEnum.CZ.getCode();
            String gtrStr = "";
            if(dictTypeCode.equals(czCode)){
                gtrStr = "gtr." + CeCfEnum.CZ.getStr();
            }else{
                gtrStr = "gtr." + CeCfEnum.CF.getStr();
            }
            for (String val : valueList) {
                condition += gtrStr + val + " or ";
            }
            String substring = condition.substring(0, condition.lastIndexOf(" or "));
            condition = "(" + substring + ")";
        }
        String isGantry = StrUtil.isEmpty(dto.getIsGantry()) ? "1" : dto.getIsGantry();
        String isGantryParam = null;
        if("4".equals(isGantry)){ //管理中心-收费站
            isGantryParam = "0";
        }else if("5".equals(isGantry)){ //管理中心-门架
            isGantryParam = "3";
        }
        param.put("isGantry", isGantryParam);
        param.put("orgCode", permissionInfo.getOrgCode());
        String inOut = StrUtil.isEmpty(dto.getInout()) ? "":dto.getInout();
        if("2".equals(inOut)){
            inOut = "";
        }
        param.put("inOut", inOut);
        String startTime = StrUtil.isEmpty(dto.getStartTime()) ? LocalDate.now().minusDays(1).toString():dto.getStartTime();
        String endTime = StrUtil.isEmpty(dto.getEndTime()) ? LocalDate.now().toString():dto.getEndTime();
        param.put("timeMin", startTime.concat(" 00:00:00"));
        param.put("timeMax", endTime.concat(" 23:59:59"));
        param.put("gtrStr", isFilter ? condition:"");

        List<String> statisticsDates = new LinkedList<>();

        DateTime startDate = DateUtil.parse(dto.getStartTime());
        DateTime endDate = DateUtil.parse(dto.getEndTime());
        while(endDate.compareTo(startDate)>=0){
            statisticsDates.add(DateUtil.formatDate(startDate));
            startDate = DateUtil.offsetDay(startDate, 1);
        }

        // 加入签名
        CameraSignUtils.sign(header, param);
        try {
            // 发送请求
            JSONObject resource = trafficFlowService.getOrg(header, param);

            JSONObject resource2 = new JSONObject();
            if("4".equals(dto.getIsGantry())){
                // 收费站车道逻辑
                param.put("inOut", "0"); //入口
                resource = trafficFlowService.getOrg(header, param);

                param.put("inOut", "1"); //出口
                resource2 = trafficFlowService.getOrg(header, param);

                if(!resource.getInteger("code").equals(JsonResult.STATUS_CODE_OK)) return JsonResult.error(resource.getString("msg"));
                JSONObject obj = resource.getJSONObject("obj");
                JSONArray list = obj.getJSONArray("list");

                HashMap<String, Object> orgDateMap = new HashMap<>();
                HashMap<String, Object> orgDateMap2 = new HashMap<>();
                Set<String> orgCodes = new HashSet<>();


                for (int i = 0; i < list.size(); i++) {
                    JSONObject json = list.getJSONObject(i);
                    String orgCode = json.getString("orgCode");
                    String statisticsDate = json.getString("statisticsDate");
                    orgDateMap.put(orgCode + "_" + statisticsDate, json);
                    orgCodes.add(orgCode);
                }

                if(resource2 != null && resource2.size()>0){

                    if(!resource2.getInteger("code").equals(JsonResult.STATUS_CODE_OK)) return JsonResult.error(resource.getString("msg"));
                    JSONObject obj2 = resource2.getJSONObject("obj");
                    JSONArray list2 = obj2.getJSONArray("list");

                    for (int i = 0; i < list2.size(); i++) {
                        JSONObject json = list2.getJSONObject(i);
                        String orgCode = json.getString("orgCode");
                        String statisticsDate = json.getString("statisticsDate");
                        orgDateMap2.put(orgCode + "_" + statisticsDate, json);
                        orgCodes.add(orgCode);
                    }
                }

                // 管理中心收费站/门架统计缓存
                Map<String, OrgTollGantryCountCache> countCacheMap = RedisCacheConvertUtils.getCacheToMap(OrgTollGantryCountCache.class);

                // 合计数据
                TrafficFlowOrgForm totalForm = new TrafficFlowOrgForm();
                int totalAbnormal = 0;
                List<String> countList = new ArrayList<>();

                // 汇总所有管理中心车道/门架数
                countCacheMap.forEach((k,v) -> {
                    if("4".equals(isGantry)){
                        countList.add(v.getTollCount());
                    }else{
                        countList.add(v.getGantryCount());
                    }
                });

                LinkedHashMap<String, JSONObject> inLinkedHashMap = new LinkedHashMap<>();
                LinkedHashMap<String, JSONObject> outLinkedHashMap = new LinkedHashMap<>();

                for (String orgCode : orgCodes) {
                    TrafficFlowOrgForm orgForm = new TrafficFlowOrgForm();

                    JSONArray dailyInAbnormal = new JSONArray();
                    JSONArray dailyOutAbnormal = new JSONArray();

                    Integer dailyFailureTotal = 0;


                    for (String currentDay : statisticsDates) {
                        String key = orgCode + "_" + currentDay;
                        JSONObject jsonObject = JSONObject.parseObject(JSON.toJSONString(orgDateMap.get(key)));
                        JSONObject jsonObject2 = JSONObject.parseObject(JSON.toJSONString(orgDateMap2.get(key)));
                        int in = 0;
                        int out = 0;
                        if(jsonObject != null){
                            in = jsonObject.getInteger("gzs");
                            dailyFailureTotal += in;
                        }else{
                            jsonObject = new JSONObject();
                            jsonObject.put("statisticsDate", currentDay);
                            jsonObject.put("gzs", "0");
                        }
                        dailyInAbnormal.add(jsonObject);

                        if(jsonObject2 != null){
                            out = jsonObject2.getInteger("gzs");
                            dailyFailureTotal += out;
                        }else{
                            jsonObject2 = new JSONObject();
                            jsonObject2.put("statisticsDate", currentDay);
                            jsonObject2.put("gzs", "0");
                        }
                        dailyOutAbnormal.add(jsonObject2);

                        JSONObject temp = inLinkedHashMap.get(currentDay);
                        if(null != temp){
                            Integer gzs = temp.getInteger("gzs");
                            gzs += in;
                            temp.put("gzs", gzs);
                        }else {
                            JSONObject copyJson = new JSONObject();
                            BeanUtil.copyProperties(jsonObject, copyJson);
                            inLinkedHashMap.put(currentDay, copyJson);
                        }

                        JSONObject temp2 = outLinkedHashMap.get(currentDay);
                        if(null != temp2){
                            Integer gzs = temp2.getInteger("gzs");
                            gzs += out;
                            temp2.put("gzs", gzs);
                        }else {
                            JSONObject copyJson = new JSONObject();
                            BeanUtil.copyProperties(jsonObject2,copyJson);
                            outLinkedHashMap.put(currentDay, copyJson);
                        }
                    }

                    // 车道数
                    Integer tollCount = Integer.parseInt(countCacheMap.get(orgCode).getTollCount());
                    // 日均故障数
                    BigDecimal dailyFailure = new BigDecimal(dailyFailureTotal).divide(new BigDecimal(statisticsDates.size()), 2, BigDecimal.ROUND_HALF_UP);
                    // 日均合格率: 1-日均故障数/门架（车道）数量
                    // BigDecimal qualified = new BigDecimal("100").multiply(BigDecimal.ONE.subtract(dailyFailure.divide(new BigDecimal(tollCount), 4, BigDecimal.ROUND_HALF_UP))).setScale(2);
                    BigDecimal qualified = new BigDecimal("100").multiply(BigDecimal.ONE.subtract(new BigDecimal(dailyFailureTotal).divide(new BigDecimal(tollCount).multiply(new BigDecimal(statisticsDates.size())), 4, BigDecimal.ROUND_HALF_UP))).setScale(2);

                    orgForm.setOrgName(countCacheMap.get(orgCode).getOrgName());
                    orgForm.setOrgCode(orgCode);
                    orgForm.setCrossTotal(String.valueOf(tollCount));
                    orgForm.setAbnormal(String.valueOf(dailyFailureTotal));
                    orgForm.setDailyFailure(dailyFailure.toPlainString());
                    orgForm.setDailyQualified(qualified.toPlainString());
                    orgForm.setDailyInAbnormal(dailyInAbnormal);
                    orgForm.setDailyOutAbnormal(dailyOutAbnormal);
                    orgForm.setDailyAbnormal(new JSONArray());

                    rtnList.add(orgForm);
                    // 总异常
                    totalAbnormal += dailyFailureTotal;
                    //totalCrossCount += tollCount;
                }
                // 补充接口遗漏管理中心数据
                List<String> orgCodeList = rtnList.stream().map(TrafficFlowOrgForm::getOrgCode).collect(Collectors.toList());
                List<String> missOrgCodeList = new ArrayList<>();
                countCacheMap.forEach((k,v) -> {
                    if(!orgCodeList.contains(k)){
                        missOrgCodeList.add(k);
                    }
                });
                for (String code : missOrgCodeList) {
                    JSONArray tempArray = new JSONArray();
                    for (String currentDay : statisticsDates) {
                        JSONObject temp = new JSONObject();
                        temp.put("statisticsDate", currentDay);
                        temp.put("gzs", "0");
                        tempArray.add(temp);
                    }
                    TrafficFlowOrgForm orgForm = new TrafficFlowOrgForm();
                    orgForm.setOrgName(countCacheMap.get(code).getOrgName());
                    orgForm.setCrossTotal(countCacheMap.get(code).getTollCount());
                    orgForm.setAbnormal("0");
                    orgForm.setDailyFailure("0.00");
                    orgForm.setDailyQualified("100");
                    orgForm.setDailyInAbnormal(tempArray);
                    orgForm.setDailyOutAbnormal(tempArray);
                    orgForm.setDailyAbnormal(new JSONArray());
                    rtnList.add(orgForm);
                }

                // 总车道数
                Integer lineCount = countList.stream().map(Integer::parseInt).reduce(0, Integer::sum);
                // 总日均故障数
                BigDecimal dailyFailure = new BigDecimal(totalAbnormal).divide(new BigDecimal(statisticsDates.size()), 2, BigDecimal.ROUND_HALF_UP);
                // 日均合格率: 1-日均故障数/门架（车道）数量
                BigDecimal qualified;
                if(lineCount != 0){
                    qualified = new BigDecimal("100").multiply(BigDecimal.ONE.subtract(new BigDecimal(totalAbnormal).divide(new BigDecimal(lineCount).multiply(new BigDecimal(statisticsDates.size())), 4, BigDecimal.ROUND_HALF_UP))).setScale(2);
                }else{
                    qualified = new BigDecimal("0.00");
                }

                JSONArray inArrayTotal = new JSONArray();
                JSONArray outArrayTotal = new JSONArray();
                inLinkedHashMap.forEach((k,v) -> {
                    inArrayTotal.add(v);
                });
                outLinkedHashMap.forEach((k,v) -> {
                    outArrayTotal.add(v);
                });

                //获取区间日期
                DateTime start = DateUtil.parseDate(startTime);
                DateTime end = DateUtil.parseDate(endTime);
                List<String> dateList = new ArrayList<>();
                dateList.add(startTime);
                while (start.compareTo(end) < 0){
                    start = DateUtil.offsetDay(start, 1);
                    dateList.add(DateUtil.formatDate(start));
                }

                if(inArrayTotal.size() == 0){
                    for (int i = 0; i < dateList.size(); i++) {
                        JSONObject json = new JSONObject();
                        json.put("statisticsDate", dateList.get(i));
                        json.put("gzs", "0");
                        inArrayTotal.add(json);
                    }
                }

                if(outArrayTotal.size() == 0){
                    for (int i = 0; i < dateList.size(); i++) {
                        JSONObject json = new JSONObject();
                        json.put("statisticsDate", dateList.get(i));
                        json.put("gzs", "0");
                        outArrayTotal.add(json);
                    }
                }

                totalForm.setOrgName("合计");
                totalForm.setCrossTotal(String.valueOf(lineCount));
                totalForm.setAbnormal(String.valueOf(totalAbnormal));
                totalForm.setDailyFailure(dailyFailure.toPlainString());
                totalForm.setDailyQualified(qualified.toPlainString());
                totalForm.setDailyInAbnormal(inArrayTotal);
                totalForm.setDailyOutAbnormal(outArrayTotal);
                totalForm.setDailyAbnormal(new JSONArray());

                // 合格率排序
                if("desc".equals(dto.getOrderBy())){
                    rtnList.sort((Comparator.comparing(o -> new BigDecimal(o.getDailyQualified()))));
                }else {
                    rtnList.sort(((o1, o2) -> new BigDecimal(o2.getDailyQualified()).compareTo(new BigDecimal(o1.getDailyQualified()))));
                }

                rtnList.add(0, totalForm);
            }else{
                // 门架逻辑
                if(!resource.getInteger("code").equals(JsonResult.STATUS_CODE_OK)) return JsonResult.error(resource.getString("msg"));
                JSONObject obj = resource.getJSONObject("obj");
                JSONArray list = obj.getJSONArray("list");

                // 合计数据
                TrafficFlowOrgForm totalForm = new TrafficFlowOrgForm();
                int totalAbnormal = 0;
                int totalCrossCount = 0;

                if(CollectionUtil.isNotEmpty(list)){

                    HashMap<String, Object> orgDateMap = new HashMap<>();
                    Set<String> orgCodes = new HashSet<>();

                    for (int i = 0; i < list.size(); i++) {
                        JSONObject json = list.getJSONObject(i);
                        String orgCode = json.getString("orgCode");
                        String statisticsDate = json.getString("statisticsDate");
                        orgDateMap.put(orgCode + "_" + statisticsDate, json);
                        orgCodes.add(orgCode);
                    }

                    Map<String, OrgTollGantryCountCache> countCacheMap = RedisCacheConvertUtils.getCacheToMap(OrgTollGantryCountCache.class);

                    List<String> countList = new ArrayList<>();

                    // 汇总所有管理中心车道/门架数
                    countCacheMap.forEach((k,v) -> {
                        if("4".equals(isGantry)){
                            countList.add(v.getTollCount());
                        }else{
                            countList.add(v.getGantryCount());
                        }
                    });

                    // 按管理中心分组
                    Map<String, List<Object>> orgMap = list.stream().collect(Collectors.groupingBy(item -> JSONObject.parseObject(JSON.toJSONString(item)).getString("orgCode")));

                    LinkedHashMap<String, JSONObject> totalLinkedHashMap = new LinkedHashMap<>();

                    for (String orgCode : orgCodes) {
                        TrafficFlowOrgForm orgForm = new TrafficFlowOrgForm();
                        TrafficFlowOrgForm summerForm = new TrafficFlowOrgForm();
                        JSONArray dailyAbnormal = new JSONArray();

                        Integer dailyFailureTotal = 0;

                        for (String currentDay : statisticsDates) {
                            String key = orgCode + "_" + currentDay;
                            JSONObject jsonObject = JSONObject.parseObject(JSON.toJSONString(orgDateMap.get(key)));
                            int total = 0;
                            if(jsonObject != null){
                                total = jsonObject.getInteger("gzs");
                                dailyFailureTotal += total;
                            }else{
                                jsonObject = new JSONObject();
                                jsonObject.put("statisticsDate", currentDay);
                                jsonObject.put("gzs", "0");
                            }
                            dailyAbnormal.add(jsonObject);


                            JSONObject temp = totalLinkedHashMap.get(currentDay);
                            if(null != temp){
                                Integer gzs = temp.getInteger("gzs");
                                gzs += total;
                                temp.put("gzs", gzs);
                            }else {
                                JSONObject jsonObject1 = new JSONObject();
                                BeanUtil.copyProperties(jsonObject, jsonObject1);
                                totalLinkedHashMap.put(currentDay, jsonObject1);
                            }
                        }
                        // 门架数
                        Integer tollCount = Integer.parseInt(countCacheMap.get(orgCode).getGantryCount());
                        // 日均故障数
                        BigDecimal dailyFailure = new BigDecimal(dailyFailureTotal).divide(new BigDecimal(statisticsDates.size()), 2, BigDecimal.ROUND_HALF_UP);
                        // 日均合格率: 1-日均故障数/门架（车道）数量
                        BigDecimal qualified;
                        if(tollCount == 0){
                            qualified = new BigDecimal("0.00");
                        }else{
                            qualified = new BigDecimal("100").multiply(BigDecimal.ONE.subtract(new BigDecimal(dailyFailureTotal).divide(new BigDecimal(tollCount).multiply(new BigDecimal(statisticsDates.size())), 4, BigDecimal.ROUND_HALF_UP))).setScale(2);
                        }

                        orgForm.setOrgCode(orgCode);
                        orgForm.setOrgName(countCacheMap.get(orgCode).getOrgName());
                        orgForm.setCrossTotal(String.valueOf(tollCount));
                        orgForm.setAbnormal(String.valueOf(dailyFailureTotal));
                        orgForm.setDailyFailure(dailyFailure.toPlainString());
                        orgForm.setDailyQualified(qualified.toPlainString());
                        orgForm.setDailyAbnormal(dailyAbnormal);
                        orgForm.setDailyInAbnormal(new JSONArray());
                        orgForm.setDailyOutAbnormal(new JSONArray());

                        rtnList.add(orgForm);

                        // 总异常
                        totalAbnormal += dailyFailureTotal;
                        //totalCrossCount += tollCount;
                    }
                    // 补充接口遗漏管理中心数据
                    List<String> orgCodeList = rtnList.stream().map(TrafficFlowOrgForm::getOrgCode).collect(Collectors.toList());
                    List<String> missOrgCodeList = new ArrayList<>();
                    countCacheMap.forEach((k,v) -> {
                        if(!orgCodeList.contains(k)){
                            missOrgCodeList.add(k);
                        }
                    });
                    for (String code : missOrgCodeList) {
                        JSONArray tempArray = new JSONArray();
                        for (String currentDay : statisticsDates) {
                            JSONObject temp = new JSONObject();
                            temp.put("statisticsDate", currentDay);
                            temp.put("gzs", "0");
                            tempArray.add(temp);
                        }
                        TrafficFlowOrgForm orgForm = new TrafficFlowOrgForm();
                        orgForm.setOrgName(countCacheMap.get(code).getOrgName());
                        orgForm.setCrossTotal(countCacheMap.get(code).getGantryCount());
                        orgForm.setAbnormal("0");
                        orgForm.setDailyFailure("0.00");
                        orgForm.setDailyQualified("100");
                        orgForm.setDailyAbnormal(tempArray);
                        orgForm.setDailyInAbnormal(new JSONArray());
                        orgForm.setDailyOutAbnormal(new JSONArray());
                        rtnList.add(orgForm);
                    }

                    // 总门架数
                    Integer gantryCount = countList.stream().map(Integer::parseInt).reduce(0, Integer::sum);
                    // 总日均故障数
                    BigDecimal dailyFailure = new BigDecimal(totalAbnormal).divide(new BigDecimal(statisticsDates.size()), 2, BigDecimal.ROUND_HALF_UP);
                    // 日均合格率: 1-日均故障数/门架（车道）数量
                    BigDecimal qualified = new BigDecimal("100").multiply(BigDecimal.ONE.subtract(new BigDecimal(totalAbnormal).divide(new BigDecimal(gantryCount).multiply(new BigDecimal(statisticsDates.size())), 4, BigDecimal.ROUND_HALF_UP))).setScale(2);

                    JSONArray totalArrayTotal = new JSONArray();

                    totalLinkedHashMap.forEach((k,v) -> {
                        totalArrayTotal.add(v);
                    });

                    //获取区间日期
                    DateTime start = DateUtil.parseDate(startTime);
                    DateTime end = DateUtil.parseDate(endTime);
                    List<String> dateList = new ArrayList<>();
                    dateList.add(startTime);
                    while (start.compareTo(end) < 0){
                        start = DateUtil.offsetDay(start, 1);
                        dateList.add(DateUtil.formatDate(start));
                    }

                    if(totalArrayTotal.size() == 0){
                        for (int i = 0; i < dateList.size(); i++) {
                            JSONObject json = new JSONObject();
                            json.put("statisticsDate", dateList.get(i));
                            json.put("gzs", "0");
                            totalArrayTotal.add(json);
                        }
                    }

                    totalForm.setOrgName("合计");
                    totalForm.setCrossTotal(String.valueOf(gantryCount));
                    totalForm.setAbnormal(String.valueOf(totalAbnormal));
                    totalForm.setDailyFailure(dailyFailure.toPlainString());
                    totalForm.setDailyQualified(qualified.toPlainString());
                    totalForm.setDailyInAbnormal(new JSONArray());
                    totalForm.setDailyOutAbnormal(new JSONArray());
                    totalForm.setDailyAbnormal(totalArrayTotal);

                    // 合格率排序
                    if("desc".equals(dto.getOrderBy())){
                        rtnList.sort((Comparator.comparing(o -> new BigDecimal(o.getDailyQualified()))));
                    }else {
                        rtnList.sort(((o1, o2) -> new BigDecimal(o2.getDailyQualified()).compareTo(new BigDecimal(o1.getDailyQualified()))));
                    }
                }
                if(BeanUtil.isEmpty(totalForm)){
                    totalForm.setOrgName("合计");
                    totalForm.setCrossTotal("0");
                    totalForm.setAbnormal("0");
                    totalForm.setDailyFailure("0.0");
                    totalForm.setDailyQualified("0.00");
                    totalForm.setDailyInAbnormal(new JSONArray());
                    totalForm.setDailyOutAbnormal(new JSONArray());

                    //获取区间日期
                    DateTime start = DateUtil.parseDate(startTime);
                    DateTime end = DateUtil.parseDate(endTime);
                    List<String> dateList = new ArrayList<>();
                    dateList.add(startTime);
                    while (start.compareTo(end) < 0){
                        start = DateUtil.offsetDay(start, 1);
                        dateList.add(DateUtil.formatDate(start));
                    }
                    JSONArray array = new JSONArray();
                    dateList.forEach(e -> {
                        JSONObject temp = new JSONObject();
                        temp.put("statisticsDate", e);
                        temp.put("gzs", "0");
                    });
                    totalForm.setDailyAbnormal(array);
                }
                rtnList.add(0, totalForm);
            }

        } catch (ForestRuntimeException e) {
            log.error("管理中心 - 收费站/门架数据请求失败！", e);
            return JsonResult.error("管理中心 - 收费站/门架数据请求失败");
        }
        return JsonResult.ok(rtnList);
    }

    @Override
    public void exportOrgExcel(FlowQueryDto dto, HttpServletResponse response) {
        JsonResult<List<TrafficFlowOrgForm>> jsonResult = this.queryOrgFormData(dto);
        if(jsonResult.getCode() == JsonResult.STATUS_CODE_OK){
            boolean flag = "4".equals(dto.getIsGantry());

            List<TrafficFlowOrgForm> resource = jsonResult.getData();
            JSONArray array;
            if(flag){
                array = resource.get(0).getDailyInAbnormal();
            }else {
                array = resource.get(0).getDailyAbnormal();
            }
            String startDay = dto.getStartTime().substring(5);

            List<List<String>> rtnList = new ArrayList<>();

            for (TrafficFlowOrgForm form : resource) {
                List<String> lineList = new ArrayList<>();
                lineList.add(form.getOrgName());
                lineList.add(form.getCrossTotal());
                lineList.add(form.getDailyFailure());
                lineList.add(form.getDailyQualified());
                lineList.add(form.getAbnormal());
                if(flag){
                    JSONArray dailyInAbnormal = form.getDailyInAbnormal();
                    JSONArray dailyOutAbnormal = form.getDailyOutAbnormal();
                    for (int i = 0; i < dailyInAbnormal.size(); i++) {
                        JSONObject tempIn = dailyInAbnormal.getJSONObject(i);
                        JSONObject tempOut = dailyOutAbnormal.getJSONObject(i);
                        if(tempIn != null){
                            lineList.add(tempIn.getString("gzs"));
                        }else{
                            lineList.add("0");
                        }
                        if(tempOut != null){
                            lineList.add(tempOut.getString("gzs"));
                        }else{
                            lineList.add("0");
                        }
                    }
                }else{
                    JSONArray abnormalArray = form.getDailyAbnormal();
                    for (int j = 0; j < abnormalArray.size(); j++) {
                        JSONObject temp = abnormalArray.getJSONObject(j);
                        if(temp != null){
                            lineList.add(temp.getString("gzs"));
                        }else{
                            lineList.add("0");
                        }
                    }
                }
                rtnList.add(lineList);
            }

            String crossName = flag ? "收费站" : "门架";
            try {
                response.setCharacterEncoding("UTF-8");
                response.setHeader("content-Type", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
                response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode("abnormalData" + ExcelTypeEnum.XLSX.getValue(), "UTF-8"));
                EasyExcel.write(response.getOutputStream())
                        .sheet("abnormalData")
                        .head(flag ? orgTollHead(startDay, crossName, array.size()) : orgGantryHead(startDay, crossName, array.size()))
                        .registerWriteHandler(new Custemhandler())
                        .doWrite(rtnList);
            } catch (Exception e) {
                response.resetBuffer();
                response.setContentType("application/json");
                response.setCharacterEncoding("utf-8");
                Map<String, String> map = new HashMap<String, String>();
                map.put("status", "failure");
                map.put("message", "下载文件失败" + e.getMessage());
                try {
                    response.getWriter().println(JSON.toJSONString(map));
                } catch (IOException e1) {
                    e1.printStackTrace();
                }
            }
        }
    }

    @Override
    public JSONArray queryDict() {
        JSONArray jsonArray = new JSONArray();
        List<TXtDict> tempList = new ArrayList<>();
        String czType = CeCfEnum.CZ.getCode();
        String zfType = CeCfEnum.CF.getCode();
        List<TXtDict> czList = dictService.findDictByType(czType);
        List<TXtDict> cFList = dictService.findDictByType(zfType);

        tempList.addAll(czList);
        tempList.addAll(cFList);

        // 字典类型id分组
        Map<String, List<TXtDict>> collect = tempList.stream().collect(Collectors.groupingBy(TXtDict::getDictTypeId));
        Set<String> smallMarks = tempList.stream().map(e -> e.getSmallMark()).collect(Collectors.toSet());

        for (Map.Entry<String, List<TXtDict>> entry : collect.entrySet()) {
            List<TXtDict> value = entry.getValue();
            boolean flag = false;
            if(czType.equals(entry.getKey())){
                flag = true;
            }

            JSONObject jsonObject = new JSONObject();
            JSONArray smallGroupArray = new JSONArray();

            // 小分类分组
            Map<String, List<TXtDict>> smallGroupMap = value.stream().collect(Collectors.groupingBy(TXtDict::getSmallMark));
            for (String smallMark : smallMarks) {
                List<TXtDict> smallGroupDtos = smallGroupMap.get(smallMark);
                if(CollectionUtil.isNotEmpty(smallGroupDtos)){
                    JSONArray infoArray = new JSONArray();
                    for (TXtDict dto : smallGroupDtos) {
                        JSONObject info = new JSONObject();
                        info.put("name",dto.getName());
                        info.put("val",dto.getVals());
                        infoArray.add(info);
                    }
                    JSONObject smallJson = new JSONObject();
                    smallJson.put("name", smallMark);
                    smallJson.put("group", infoArray);
                    smallGroupArray.add(smallJson);

                    jsonObject.put("code", flag ? czType : zfType);
                    jsonObject.put("name", flag ? "差值":"差幅");
                    jsonObject.put("subType", smallGroupArray);
                }
            }
            jsonArray.add(jsonObject);
        }
        return jsonArray;
    }

    @Override
    public JSONObject queryTopFlowAndDate(String monthDate) {
        JsonResult<MonthTollFlowDetailDto> resJson = this.queryMonthTollFlowDetail(monthDate);
        String topFlow = "";
        String topDate = "";
        if(resJson.getCode() == JsonResult.STATUS_CODE_OK){
            MonthTollFlowDetailDto data = resJson.getData();
            List<Integer> currentMonthTollFlow = data.getCurrentMonthTollFlow();
            //空元素处理
            List<Integer> collect = currentMonthTollFlow.stream().map(e -> {
                if (e == null) {
                    e = 0;
                }
                return e;
            }).collect(Collectors.toList());
            List<String> dataTime = data.getTime();
            //最高车流
            Integer max = Collections.max(collect);
            topFlow = String.valueOf(max);
            int i = currentMonthTollFlow.indexOf(max);
            String time = dataTime.get(i);
            //日期为个位数则补零
            time = time.length()==1 ? "0"+time:time;
            //最高车流对应年月日 yyyy-MM-dd
            topDate = monthDate + "-" + time;
        }

        JSONObject rtnJson = new JSONObject();
        rtnJson.put("topFlow",topFlow);
        rtnJson.put("topDate",topDate);
        return rtnJson;
    }

    @Override
    public String queryDayFlow(String dayTime) {
        DateTime dateTime = DateUtil.parse(dayTime,"yyyy-MM-dd");
        String format = DateUtil.format(dateTime, "yyyy-MM");
        JsonResult<MonthTollFlowDetailDto> resJson = this.queryMonthTollFlowDetail(format);
        String flow = "";
        if(resJson.getCode() == JsonResult.STATUS_CODE_OK){
            MonthTollFlowDetailDto data = resJson.getData();
            List<Integer> currentMonthTollFlow = data.getCurrentMonthTollFlow();
            List<String> time = data.getTime();

            String substring = dayTime.substring(dayTime.lastIndexOf("-") + 1);
            String target = String.valueOf(Integer.parseInt(substring));
            int i = time.indexOf(target);
            flow = String.valueOf(currentMonthTollFlow.get(i));
        }
        return flow;
    }

    @Override
    public JsonResult<MonthTollFlowDetailDto> queryMonthTollFlowDetail(String historyMonth) {
        MonthTollFlowDetailDto result = new MonthTollFlowDetailDto();
        List<Integer> currentMonthTollFlow = Lists.newArrayList();
        List<Integer> lastMonthTollFlow = Lists.newArrayList();
        List<Integer> lastYearOfMonthTollFlow = Lists.newArrayList();
        List<Integer> netChargeFlows = Lists.newArrayList();
        List<String> compareLastMonth = Lists.newArrayList();
        List<String> compareLastYear = Lists.newArrayList();

        // 获取用户权限信息
        PermissionDto permissionInfo = null;
        try {
            permissionInfo = permissionService.getPermissionInfo();
            if(null == permissionInfo){
                return JsonResult.ok(result);
            }
        } catch (Exception e) {
            permissionInfo = new PermissionDto();
            permissionInfo.setOrgCode("A01");
            permissionInfo.setOrgLevel("JT");
            permissionInfo.setOrgName("江西省交通投资集团");
            permissionInfo.setSectionCode("200R500450642000,200R50069360642000,200R500600636000,200R50042360804000,200R50047360804000,200R500350695000,200R503210741000,200R560210741000,200R500A6360741000,200R50029360752000,200R50033360804000,200R500350729000,200R500700657000,200R560010657000,200R560110793000,200R560210671000,200R50043360840000,200R50046360791000,200R50046360756000,200R500700853000,200R500350729001,200R500450649000,200R500760733000,200R500760712000,200R500760756000,200R50086360804000,200R50041360804000,200R50041360804001,200R500450697001,200R500600657000,200R50081360804000,200R50081360780000,200R50089360780000,200R50038360793000,200R00363600000852000,200R500560683000,200R503210683000,200R503210756000,200R560210683000,200R500450697000,200R50030360741000,200R50032360804000,200R50038360793001,200R500720729000,200R500720756000,200R515170804000,200R515170829000,200R515170729000,200R515170663000,200R515170757000,200R560110793001,200R50061360829000,200R500A5360663000,200R560010590000,200R500600576000,200R560010576000,200R560210744000,200R560210745000,200R50049360576000,200R50059360576000,200R500A7360744000,200R500560611000,200R500A2360611000,200R50020360729000,200R00223600000611000,200R500560553000,200R500700553000,200R560010553000,200R50049360553000,200R500A1360588000,200R500A8360684000,200R50022360804000,200R50037360780000,200R00560000000553000,200R500890767100,200R500350695001,200R500450697002,200R50041360804011,200R50991360804022");
        }

        List<String> time = Lists.newArrayList();
        for (int i=1; i<=31; i++){
            time.add(i+"");
        }

        boolean isHistoryMonth = false;
        JSONObject monthlyCache;
        if(StringUtils.isNotEmpty(historyMonth)){
            // 选定月日期
            DateTime selectedMonth = DateUtil.parse(historyMonth, "yyyy-MM");
            // 当月日期
            DateTime thisMonth = DateUtil.parse(DateUtil.today(), "yyyy-MM");
            if(thisMonth.compareTo(selectedMonth) <= 0){
                monthlyCache = Optional.ofNullable(cacheUtil.getJsonByHashCache(ElectromechanicalConstant.FLOW_CACHE + "_" + permissionInfo.getOrgCode(), "MONTHLY_CACHE")).orElse(new JSONObject());
            }else{
                // 历史月
                isHistoryMonth = true;
                TreeMap<String, String> header = getSignHeader();
                TreeMap<String, Object> param = new TreeMap<>();
                param.put("orgCode", permissionInfo.getOrgCode());
                param.put("orgLevel", permissionInfo.getOrgLevel());
                param.put("inOut", "");
                param.put("timeMonth", historyMonth);

                CameraSignUtils.sign(header, param);
                try {
                    JSONObject resource = trafficFlowService.getHistoryMonth(header, param);
                    if(!resource.getInteger("code").equals(JsonResult.STATUS_CODE_OK)) return JsonResult.error("历史月车流量数据请求失败");
                    monthlyCache = resource.getJSONObject("obj");
                } catch (ForestRuntimeException e) {
                    log.error("历史月车流量数据请求失败！", e);
                    return JsonResult.error("历史月车流量数据请求失败！");
                }
            }
        }else{
            monthlyCache = Optional.ofNullable(cacheUtil.getJsonByHashCache(ElectromechanicalConstant.FLOW_CACHE + "_" + permissionInfo.getOrgCode(), "MONTHLY_CACHE")).orElse(new JSONObject());
        }


        String monthTotalPercent = monthlyCache.getString("monthTotalPercent");
        Integer lastMonthTotal = monthlyCache.getInteger("lastMonthTotal");
        String monthAverage = monthlyCache.getString("monthAverage");
        String yearAverage = monthlyCache.getString("yearAverage");
        JSONArray jsonArray = monthlyCache.getJSONArray("dayFlows");

        // 获取上月总天数
        int lastMonthDays = StringUtils.isEmpty(historyMonth) ? getDayOfMonth(-1):getLastSelectMonth(historyMonth);
        if(null != jsonArray){
            boolean finalIsHistoryMonth = isHistoryMonth;
            AtomicInteger i = new AtomicInteger(1);
            jsonArray.stream().forEach(item -> {
                i.getAndIncrement();
                // 本月
                Integer currentMonthTollFlowByTime = JSONObject.parseObject(JSON.toJSONString(item)).getInteger("currentFlow");
                Integer currentMonthTollFlowByTime1 = currentMonthTollFlowByTime;
                /*if(currentMonthTollFlowByTime==0){
                    currentMonthTollFlowByTime=null;
                }*/
                // 上月
                Integer lastMonthTollFlowByTime = JSONObject.parseObject(JSON.toJSONString(item)).getInteger("lastFlow");
                Integer lastMonthTollFlowByTime1 = lastMonthTollFlowByTime;
                /*if(lastMonthTollFlowByTime==0){
                    lastMonthTollFlowByTime=null;
                }*/
                // 去年本月
                Integer lastYearOfMonthTollFlowByTime = JSONObject.parseObject(JSON.toJSONString(item)).getInteger("lastYearFlow");
                Integer lastYearOfMonthTollFlowByTime1 = lastYearOfMonthTollFlowByTime;
                /*if(lastYearOfMonthTollFlowByTime==0){
                    lastYearOfMonthTollFlowByTime=null;
                }*/
                // 联网收费
                Integer netChargeFlowsByTime = JSONObject.parseObject(JSON.toJSONString(item)).getInteger(finalIsHistoryMonth ? "currentLwsfFlow" : "netChargeFlows");
                /*if(netChargeFlowsByTime==0){
                    netChargeFlowsByTime=null;
                }*/
                String day = JSONObject.parseObject(JSON.toJSONString(item)).getString("day");
                if(finalIsHistoryMonth){
                    currentMonthTollFlow.add(currentMonthTollFlowByTime);
                }else{
                    int dayOfMonth = LocalDate.now().getDayOfMonth();
                    // 判断缓存数据是否超出当前月日期
                    if(dayOfMonth>=i.get()){
                        currentMonthTollFlow.add(currentMonthTollFlowByTime);
                    }else{
                        currentMonthTollFlow.add(null);
                    }
                }

                if(finalIsHistoryMonth){
                    lastMonthTollFlow.add(lastMonthTollFlowByTime);
                }else if(lastMonthTollFlow.size() < lastMonthDays){
                    lastMonthTollFlow.add(lastMonthTollFlowByTime);
                }
                lastYearOfMonthTollFlow.add(lastYearOfMonthTollFlowByTime);
                netChargeFlows.add(netChargeFlowsByTime);
                /*环比*/
                compareLastMonth.add(getCompare(currentMonthTollFlowByTime1, lastMonthTollFlowByTime1));
                /*同比*/
                compareLastYear.add(getCompare(currentMonthTollFlowByTime1, lastYearOfMonthTollFlowByTime1));
            });
        }

        lastMonthTotal = lastMonthTotal == null ? 0 : lastMonthTotal;
        //上月日均: 上月总流量(万辆)/上月天数
        String lastMonthAverage = new BigDecimal(lastMonthTotal).divide(new BigDecimal("10000")).divide(new BigDecimal(lastMonthDays), 2, BigDecimal.ROUND_HALF_UP).toPlainString();
        //环比: (本月日均-上月日均)/上月日均
        String compare;
        BigDecimal cur = new BigDecimal(monthAverage).divide(new BigDecimal("10000"), 2, BigDecimal.ROUND_HALF_UP);
        BigDecimal subtract = cur.subtract(new BigDecimal(lastMonthAverage));
        if(BigDecimal.ZERO.compareTo(subtract)==0 || BigDecimal.ZERO.compareTo(new BigDecimal(lastMonthAverage))==0){
            compare = "0";
        }else{
            BigDecimal bigDecimal = subtract.multiply(new BigDecimal("100")).divide(new BigDecimal(lastMonthAverage),2,BigDecimal.ROUND_HALF_UP);
            compare = bigDecimal.toPlainString();
        }

        result.setCurrentMonthTollFlow(currentMonthTollFlow);
        result.setLastMonthTollFlow(lastMonthTollFlow);
        result.setLastYearOfMonthTollFlow(lastYearOfMonthTollFlow);
        result.setNetChargeFlows(netChargeFlows);
        result.setCompareLastMonth(compareLastMonth);
        result.setCompareLastYear(compareLastYear);
        result.setTime(time);
        result.setLastMonthTotal(lastMonthTotal);
        result.setLastMonthAverage(lastMonthAverage);
        result.setCompare(compare);
        if("NaN".equals(monthTotalPercent)){
            monthAverage = "0";
        }
        result.setMonthTotalPercent(monthTotalPercent == null ? "0" : monthTotalPercent);
        if("NaN".equals(monthAverage)){
            monthAverage = "0";
        }
        result.setMonthAverage(new DecimalFormat("#######0.00").format(new BigDecimal(monthAverage).divide(new BigDecimal(10000))));
        if("NaN".equals(yearAverage)){
            yearAverage = "0";
        }
        result.setYearAverage(new DecimalFormat("#######0.00").format(new BigDecimal(yearAverage).divide(new BigDecimal(10000))));
        return JsonResult.ok(result);
    }

    private List<List<String>> head(String crossName, String preDiffRate, String exType, String isGantry){
        List<List<String>> list = new ArrayList<List<String>>();
        List<String> head0 = new ArrayList<String>();
        head0.add("中心");
        List<String> head1 = new ArrayList<String>();
        head1.add("路段");
        List<String> head2 = new ArrayList<String>();
        head2.add(crossName);
        List<String> head3 = new ArrayList<String>();
        head3.add("数字大脑抓拍数");
        List<String> head4 = new ArrayList<String>();
        head4.add("收费系统流水数");
        List<String> head5 = new ArrayList<String>();
        head5.add("车流量差值");
        List<String> head6 = new ArrayList<String>();
        head6.add("车流量偏差率");
        List<String> head7 = new ArrayList<String>();
        if("0".equals(exType)) {
            head7.add(preDiffRate);
        }else{
            head7.add("日期");
        }
        List<String> head8 = new ArrayList<String>();
        if("0".equals(exType)) {
            head8.add("环比增幅");
        }else{
            if("1".equals(isGantry)){
                head8.add("出/入省");
            }
            else if("3".equals(isGantry)){
                head8.add("上/下行");
            }
            else{
                head8.add("出/入口");;
            }

        }
        list.add(head0);
        list.add(head1);
        list.add(head2);
        list.add(head3);
        list.add(head4);
        list.add(head5);
        list.add(head6);
        list.add(head7);
        list.add(head8);
        return list;
    }

    private List<List<String>> orgTollHead(String startDay, String crossName, int length){
        List<List<String>> list = new ArrayList<List<String>>();
        // 固定列
        List<String> head0 = new ArrayList<String>();
        head0.add("中心");
        head0.add("中心");
        List<String> head1 = new ArrayList<String>();
        head1.add("车道数量 \t\n " +
                "(已安装物联网控制器数量)");
        head1.add("车道数量 \t\n " +
                "(已安装物联网控制器数量)");
        List<String> head2 = new ArrayList<String>();
        head2.add("日均故障数(次)");
        head2.add("日均故障数(次)");
        List<String> head3 = new ArrayList<String>();
        head3.add("日均合格率");
        head3.add("日均合格率");
        List<String> head4 = new ArrayList<String>();
        head4.add("异常小计(次)");
        head4.add("异常小计(次)");
        list.add(head0);
        list.add(head1);
        list.add(head2);
        list.add(head3);
        list.add(head4);

        // 动态列
        if(length>=1){
            int dynamic = length*2;

            for (int i = 0; i < dynamic; i++) {
                DateTime parse = DateUtil.parse(startDay, "MM-dd");
                int offSet = 0;
                if(i%2 == 0){
                    offSet = i/2;
                }else{
                    offSet = (i-1)/2;
                }
                DateTime offset = parse.offset(DateField.DAY_OF_MONTH, offSet);
                String format = DateUtil.format(offset, "M.d");

                List<String> headTemp = new ArrayList<>();
                headTemp.add(format + "异常流水" + crossName + "数量");
                headTemp.add(i%2 == 0 ? "入口":"出口");
                list.add(headTemp);
            }
        }
        return list;
    }

    private List<List<String>> orgGantryHead(String startDay, String crossName, int length){
        List<List<String>> list = new ArrayList<List<String>>();
        // 固定列
        List<String> head0 = new ArrayList<String>();
        head0.add("中心");
        List<String> head1 = new ArrayList<String>();
        head1.add("门架数量");
        List<String> head2 = new ArrayList<String>();
        head2.add("日均故障数(次)");
        List<String> head3 = new ArrayList<String>();
        head3.add("日均合格率");
        List<String> head4 = new ArrayList<String>();
        head4.add("异常小计(次)");
        list.add(head0);
        list.add(head1);
        list.add(head2);
        list.add(head3);
        list.add(head4);

        // 动态列
        if(length>=1){
            int dynamic = length;

            for (int i = 0; i < dynamic; i++) {
                DateTime parse = DateUtil.parse(startDay, "MM-dd");
                DateTime offset = parse.offset(DateField.DAY_OF_MONTH, i);
                String format = DateUtil.format(offset, "M.d");

                List<String> headTemp = new ArrayList<>();
                headTemp.add(format + "异常流水" + crossName + "数量");
                list.add(headTemp);
            }
        }
        return list;
    }

    public <T> PageInfo<T> startPage(List<T> list, Integer pageNum, Integer pageSize) {
        PageInfo pageInfo;
        //创建Page类
        Page page = new Page(pageNum, pageSize);
        //为Page类中的total属性赋值
        page.setTotal(list.size());
        //计算当前需要显示的数据下标起始值
        int startIndex = (pageNum - 1) * pageSize;
        if(startIndex>page.getTotal()){
            return new PageInfo<>();
        }
        int endIndex = Math.min(startIndex + pageSize, list.size());
        if(endIndex > page.getTotal()){
            endIndex = (int)page.getTotal();
        }
        //从链表中截取需要显示的子链表，并加入到Page
        page.addAll(list.subList(startIndex,endIndex));
        //以Page创建PageInfo
        pageInfo = new PageInfo<>(page);
        return pageInfo;
    }

    /**
     * 获取两个日期时间间隔天数
     * @param beginDateStr
     * @param endDateStr
     * @return
     */
    public static long getDaySub(String beginDateStr, String endDateStr) {
        long day = 1;
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        Date beginDate;
        Date endDate;
        try {
            beginDate = format.parse(beginDateStr);
            endDate = format.parse(endDateStr);
            day = (endDate.getTime() - beginDate.getTime()) / (24 * 60 * 60 * 1000);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        System.out.println("day:" + day);

        return day + 1;
    }

    /**
     * 原：0 表示本月
     * 先: 1表示本月
     * 为不影响原调用方法，设置月份时 做 +1 操作
     * @param add 1表示本月
     * @return 最大天数
     */
    public int getDayOfMonth(int add){
        Calendar aCalendar = Calendar.getInstance();
        // 设置月份
        aCalendar.add(Calendar.MONTH, add + 1);
        //获取这个月的前一天,即上个月的最后一天.
        aCalendar.set(Calendar.DAY_OF_MONTH, 0);
        // 获取一个月最后一天的日期
        return aCalendar.getActualMaximum(Calendar.DAY_OF_MONTH);
    }

    /**
     * 获取选定历史月上一个月的总天数
     * @return
     */
    public int getLastSelectMonth(String month){
        DateTime parse = DateUtil.parse(month,"yyyy-MM");
        DateTime lastMonth = DateUtil.endOfMonth(DateUtil.offsetMonth(parse, -1));
        return lastMonth.getField(DateField.DAY_OF_MONTH);
    }

    public String getCompare(Integer now, Integer last){
        if (null==last || null==now || last == 0 || now == 0){
            return "-";
        }else {
            BigDecimal bigDecimal = new BigDecimal(now).subtract(new BigDecimal(last)).multiply(new BigDecimal("100")).divide(new BigDecimal(last),2,BigDecimal.ROUND_HALF_UP);
            return bigDecimal.toPlainString()+"%";
        }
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
