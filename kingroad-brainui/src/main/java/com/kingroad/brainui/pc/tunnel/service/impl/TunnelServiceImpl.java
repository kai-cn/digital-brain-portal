package com.kingroad.brainui.pc.tunnel.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.support.ExcelTypeEnum;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.dtflys.forest.exceptions.ForestRuntimeException;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.pc.tollage.excel.CustomCellWriteWeightConfig;
import com.kingroad.brainui.pc.tunnel.client.ITunnelAlarmApi;
import com.kingroad.brainui.pc.tunnel.client.ITunnelApi;
import com.kingroad.brainui.pc.tunnel.dto.*;
import com.kingroad.brainui.pc.tunnel.dto.inside.*;
import com.kingroad.brainui.pc.tunnel.excel.CustomMergeStrategy;
import com.kingroad.brainui.pc.tunnel.service.TunnelService;
import com.kingroad.brainui.pc.video.service.VideoService;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import com.kingroad.brainui.tool.cache.util.RedisUtil;
import com.kingroad.brainui.utils.EncryptUtils;
import com.kingroad.brainui.utils.VideoUrlChangeUtil;
import com.kingroad.brainui.web.video.dto.TunnelDetailDto;
import com.kingroad.brainui.web.video.dto.VideoCloudDataDto;
import com.kingroad.brainui.web.video.util.CameraSignUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Slf4j
@Service
public class TunnelServiceImpl implements TunnelService {

    @Resource
    ITunnelApi tunnelApi;

    @Resource
    ITunnelAlarmApi tunnelAlarmApi;

    @Resource
    private PermissionService permissionService;

    @Resource
    private CacheUtil cache;

    @Resource
    private VideoService videoService;

    @Resource
    private RedisUtil redisUtil;

    @Resource
    private VideoUrlChangeUtil videoUrlChangeUtil;

    @Override
    public JSONObject getDeviceOnlineData() {
        JSONObject rtnJson = new JSONObject();
        // 当前用户所属隧道
        List<String> tunnelCodes = new ArrayList<>();

        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        List<String> sectionCodeList = Arrays.asList(permissionInfo.getSectionCode().split(","));
        TunnelMapDto tunnelMapDto = this.getTunnelList();
        if(tunnelMapDto != null){
            List<CacheTunnel> tunnelList = tunnelMapDto.getTunnelList();
            if(CollectionUtil.isNotEmpty(tunnelList)){
                for (CacheTunnel t : tunnelList) {
                    if(sectionCodeList.contains(t.getSectionCode())){
                        tunnelCodes.add(t.getTunnelCode());
                    }
                }
            }
        }

        if(CollectionUtil.isNotEmpty(tunnelCodes)){
            // 发送请求
            try {
                TreeMap<String, String> header = getHeader("getTunnelEquipStatus");
                Map<String, Object> body = new HashMap<>();
                body.put("tunnelCodes", tunnelCodes.toArray());
                JSONObject resource = tunnelApi.getTunnelEquipStatus(header, body);
                if(CollectionUtil.isNotEmpty(resource)){
                    rtnJson = resource.getJSONObject("data");
                    if(rtnJson != null){
                        rtnJson.put("rate", rtnJson.getBigDecimal("rate").multiply(new BigDecimal("100")).setScale(0,BigDecimal.ROUND_DOWN).toString() + "%");
                    }
                }
            } catch (ForestRuntimeException e) {
                log.error("隧道设备在线率及数量接口请求失败", e);
            }
        }
        return rtnJson;
    }

    @Override
    public TunnelMapDto getTunnelList() {
        TunnelMapDto result = new TunnelMapDto();
        Integer alarmTotal = 0;
        List<CacheTunnel> rtnList = new ArrayList<>();

        Map<String, CacheTunnelThird> thirdTunnelMap = RedisCacheConvertUtils.getCacheToMap(CacheTunnelThird.class);
        Map<String, CacheTunnel> baseTunnelMap = RedisCacheConvertUtils.getCacheToMap(CacheTunnel.class);
        // 权限过滤
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String[] sectionCodes = permissionInfo.getSectionCode().split(",");
        List<String> list = Arrays.asList(sectionCodes);
        baseTunnelMap.forEach((k,v) -> {
            String sectionCode = v.getSectionCode();
            if(list.contains(sectionCode)){
                CacheTunnelThird tunnelThird = thirdTunnelMap.get(k);
                if(tunnelThird != null){
                    v.setUrl(tunnelThird.getUrl());
                    v.setIsAlarm(tunnelThird.getIsAlarm());
                }
                rtnList.add(v);
            }
        });

        for (CacheTunnel cacheTunnel : rtnList) {
            if("1".equals(cacheTunnel.getIsAlarm())){
                alarmTotal++;
            }
        }

        result.setAlarmTotal(alarmTotal);
        result.setTunnelList(rtnList);

        return result;
    }

    @Override
    public List<CacheTunnelAlarm> getTunnelAlarms() {
        List<CacheTunnelAlarm> rtnList = new ArrayList<>();

        Map<String, CacheTunnelAlarm> alarmMap = RedisCacheConvertUtils.getCacheToMap(CacheTunnelAlarm.class);
        Map<String, CacheTunnel> baseTunnelMap = RedisCacheConvertUtils.getCacheToMap(CacheTunnel.class);
        Map<String, CacheTunnelThird> thirdTunnelMap = RedisCacheConvertUtils.getCacheToMap(CacheTunnelThird.class);
        // 权限过滤
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String[] sectionCodes = permissionInfo.getSectionCode().split(",");
        List<String> list = Arrays.asList(sectionCodes);
        alarmMap.forEach((k,v) -> {
            CacheTunnel baseTunnel = baseTunnelMap.get(k);
            if(baseTunnel != null){
                String sectionCode = baseTunnel.getSectionCode();
                if(list.contains(sectionCode)){
                    v.setSectionCode(sectionCode);
                    v.setOrgName(baseTunnel.getOrgName());
                    CacheTunnelThird thirdTunnel = thirdTunnelMap.get(k);
                    if(thirdTunnel != null){
                        v.setUrl(thirdTunnel.getUrl());
                    }
                    rtnList.add(v);
                }
            }
        });

        rtnList.sort((e1, e2) -> {
            DateTime dateTime1 = DateUtil.parse(e1.getReportTime(), "yyyy-MM-dd HH:mm:ss");
            DateTime dateTime2 = DateUtil.parse(e2.getReportTime(), "yyyy-MM-dd HH:mm:ss");
            return dateTime2.compareTo(dateTime1);
        });

        return rtnList;
    }

    @Override
    public List<CacheTunnelEquipFault> getTunnelEquipFaults() {
        List<CacheTunnelEquipFault> rtnList = new ArrayList<>();

        Map<String, CacheTunnelEquipFault> equipFaultMap = RedisCacheConvertUtils.getCacheToMap(CacheTunnelEquipFault.class);
        Map<String, CacheTunnel> baseTunnelMap = RedisCacheConvertUtils.getCacheToMap(CacheTunnel.class);
        Map<String, CacheTunnelThird> thirdTunnelMap = RedisCacheConvertUtils.getCacheToMap(CacheTunnelThird.class);

        // 权限过滤
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String[] sectionCodes = permissionInfo.getSectionCode().split(",");
        List<String> list = Arrays.asList(sectionCodes);

        equipFaultMap.forEach((k,v) -> {
            CacheTunnel baseTunnel = baseTunnelMap.get(k);
            if(baseTunnel != null){
                String sectionCode = baseTunnel.getSectionCode();
                if(list.contains(sectionCode)){
                    v.setSectionCode(sectionCode);
                    v.setOrgName(baseTunnel.getOrgName());
                    CacheTunnelThird thirdTunnel = thirdTunnelMap.get(k);
                    if(thirdTunnel != null){
                        v.setUrl(thirdTunnel.getUrl());
                    }
                    rtnList.add(v);
                }
            }
        });

        rtnList.sort((e1, e2) -> {
            DateTime dateTime1 = DateUtil.parse(e1.getReportTime(), "yyyy-MM-dd HH:mm:ss");
            DateTime dateTime2 = DateUtil.parse(e2.getReportTime(), "yyyy-MM-dd HH:mm:ss");
            return dateTime2.compareTo(dateTime1);
        });

        return rtnList;
    }

    @Override
    public TunnelMapDto getDynamicTunnelList() {
        TunnelMapDto result = new TunnelMapDto();
        Integer alarmTotal = 0;
        List<CacheTunnel> rtnList = new ArrayList<>();

        //取告警状态
        JSONObject cacheJsonByHash = cache.getJsonByHash(ElectromechanicalConstantPC.CACHE_TUNNEL_DYNAMIC_ALARM);
        JSONObject json = cache.getJsonByHash("CACHE_TUNNEL_MONITOR");
        //隧道基础信息
        Map<String, CacheTunnel> baseTunnelMap = RedisCacheConvertUtils.getCacheToMap(CacheTunnel.class);

        // 权限过滤
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String[] sectionCodes = permissionInfo.getSectionCode().split(",");
        List<String> list = Arrays.asList(sectionCodes);
        baseTunnelMap.forEach((k,v) -> {
            String sectionCode = v.getSectionCode();
            if(list.contains(sectionCode)){
                v.setIsAlarm(cacheJsonByHash.getString(k));
                String isEvAl = "0";
                if(null != json.get(k))
                {
                    isEvAl = "1";
                }
                v.setIsEventAlarm(isEvAl);
                rtnList.add(v);
            }
        });

        for (CacheTunnel cacheTunnel : rtnList) {
            if("1".equals(cacheTunnel.getIsAlarm())){
                alarmTotal++;
            }
            if(StringUtils.isBlank(cacheTunnel.getIsAlarm())){
                //未匹配隧道设置为无设备
                cacheTunnel.setIsAlarm("2");
            }
        }

        result.setAlarmTotal(alarmTotal);
        result.setTunnelList(rtnList);
        return result;
    }

    @Override
    public DynamicLoopTunnelInfoDto getDynamicTunnelInfo(String tunnelCode) {
        DynamicLoopTunnelInfoDto result = new DynamicLoopTunnelInfoDto();
        //隧道基础信息取管理中心和隧道名
        Map<String, CacheTunnel> baseTunnelMap = RedisCacheConvertUtils.getCacheToMap(CacheTunnel.class);
        CacheTunnel cacheTunnel = baseTunnelMap.get(tunnelCode);
        String tunnelName = cacheTunnel.getTunnelName();
        String orgName = cacheTunnel.getOrgName();
        //底部弹窗隧道详情信息
        VideoCloudDataDto videoTunnelData = videoService.getVideoTunnelData(tunnelCode);
        TunnelDetailDto tunnelData = videoTunnelData.getTunnelData();
        //选项卡红点报警状态
        List<OptionDto> options = new ArrayList<>();
        List<Object> cacheList = redisUtil.lGet(ElectromechanicalConstantPC.CACHE_TUNNEL_DYNAMIC_DETAIL + tunnelCode, 0, -1);
        //发电间报警状态: 切换后根据所属配电房具体展示
        for (Object o : cacheList) {
            HashMap cacheMap = (HashMap) o;
            HashMap infoMap = (HashMap)cacheMap.get("info");
            List<HashMap> roomList = (List<HashMap>) infoMap.get("roomList");
            if(CollectionUtil.isNotEmpty(roomList)){
                for (HashMap map : roomList) {
                    String roomName = (String) map.get("name");
                    String state = (String) map.get("state");
                    OptionDto dto = new OptionDto(roomName,roomName,state,"");
                    options.add(dto);
                }
                break;
            }
        }

        result.setTunnelName(tunnelName);
        result.setOrgName(orgName);
        result.setTunnelDetailDto(tunnelData);
        result.setOptionDto(options);
        return result;
    }

    @Override
    public List<DynamicLoopDeviceDto> getDynamicLoopDeviceInfo(String tunnelCode) {
        List<DynamicLoopDeviceDto> rtnList = new ArrayList<>();

        List<Object> cacheList = redisUtil.lGet(ElectromechanicalConstantPC.CACHE_TUNNEL_DYNAMIC_DETAIL + tunnelCode, 0, -1);

        for (Object o : cacheList) {
            DynamicLoopDeviceDto dto = new DynamicLoopDeviceDto();
            HashMap<String,Object> map = (HashMap) o;
            String name = (String) map.get("name");
            String alarmDate = (String) map.get("alarmDate");
            HashMap infoMap = (HashMap)map.get("info");
            String state = (String) infoMap.get("state");
            dto.setName(name);
            dto.setAlarmDate(alarmDate);
            dto.setState(state);
            //风机
            JSONObject fanJson = new JSONObject((HashMap)infoMap.get("fan"));
            FanDto fanDto = fanJson.toJavaObject(FanDto.class);
            if(CollectionUtil.isNotEmpty(fanDto.getList())){
                long count = fanDto.getList().stream().filter(e -> "1".equals(e.getValue())).count();
                if (count > 0) {
                    fanDto.setIsOpen("1");
                } else {
                    fanDto.setIsOpen("0");
                }
            }
            dto.setFan(fanDto);
            //消防漏水
            JSONObject fireJson = new JSONObject((HashMap) infoMap.get("fireControl"));
            FireControlDto fireControlDto = fireJson.toJavaObject(FireControlDto.class);
            dto.setFireControl(fireControlDto);
            //eps
            JSONObject epsJson = new JSONObject((HashMap) infoMap.get("eps"));
            EPS eps = epsJson.toJavaObject(EPS.class);
            String forward = eps.getForward();
            String negative = eps.getNegative();
            String volume = eps.getVolume();
            String backupTime = eps.getBackupTime();
            if("null".equals(forward)){
                eps.setForward("");
            }
            if("null".equals(negative)){
                eps.setNegative("");
            }
            if("null".equals(volume)){
                eps.setVolume("");
            }
            if("null".equals(backupTime)){
                eps.setBackupTime("");
            }
            dto.setEps(eps);
            //ups
            JSONObject upsJson = new JSONObject((HashMap) infoMap.get("ups"));
            UPS ups = upsJson.toJavaObject(UPS.class);
            String supply = ups.getSupply();
            String forward2 = ups.getForward();
            String negative2 = ups.getNegative();
            String volume1 = ups.getVolume();
            String remainingTime = ups.getRemainingTime();
            String temp = ups.getTemp();
            if("null".equals(supply)){
                ups.setSupply("");
            }
            if("null".equals(forward2)){
                ups.setForward("");
            }
            if("null".equals(negative2)){
                ups.setNegative("");
            }
            if("null".equals(volume1)){
                ups.setVolume("");
            }
            if("null".equals(remainingTime)){
                ups.setRemainingTime("");
            }
            if("null".equals(temp)){
                ups.setTemp("");
            }
            dto.setUps(ups);

            //配电
            HashMap distributionMap = (HashMap) infoMap.get("distribution");
            JSONObject distrJson = new JSONObject(distributionMap);
            String lineOne = distrJson.getString("1qf");
            String lineTwo = distrJson.getString("2qf");
            String lineThree = distrJson.getString("3qf");
            String lineFour = distrJson.getString("4qf");
            if("null".equals(lineOne)){
                lineOne = "";
            }
            if("null".equals(lineTwo)){
                lineTwo = "";
            }
            if("null".equals(lineThree)){
                lineThree = "";
            }
            if("null".equals(lineFour)){
                lineFour = "";
            }
            DistributionDto distributionDto = new DistributionDto();
            distributionDto.setLineOne(lineOne);
            distributionDto.setLineTwo(lineTwo);
            distributionDto.setLineThree(lineThree);
            distributionDto.setLineFour(lineFour);
            distributionDto.setState(distrJson.getString("state"));
            dto.setDistribution(distributionDto);

            //roomList
            List list = (List) infoMap.get("roomList");
            List<RoomDetail> roomList = new JSONArray(list).toJavaList(RoomDetail.class);

            for (RoomDetail room : roomList) {
                //温度
                HumitureDto tempDto = room.getTemp();
                String temp3 = tempDto.getValue();
                if("null".equals(temp3)){
                    tempDto.setValue("");
                }
                room.setTemp(tempDto);
                //湿度
                HumitureDto humidityDto = room.getHumidity();
                String humidity = humidityDto.getValue();
                if("null".equals(humidity)){
                    humidityDto.setValue("");
                }

                //除湿机
                ArefactionDto arefaction = room.getArefaction();
                String presume = arefaction.getPresume();
                String present = arefaction.getPresent();
                String compressor = arefaction.getCompressor();
                String defrost = arefaction.getDefrost();
                String highWind = arefaction.getHighWind();
                String lowWind = arefaction.getLowWind();
                String anion = arefaction.getAnion();
                String waterFull = arefaction.getWaterFull();
                if("null".equals(presume)){
                    arefaction.setPresume("");
                }
                if("null".equals(present)){
                    arefaction.setPresent("");
                }
                if("null".equals(compressor)){
                    arefaction.setCompressor("");
                }
                if("null".equals(defrost)){
                    arefaction.setDefrost("");
                }
                if("null".equals(highWind)){
                    arefaction.setHighWind("");
                }
                if("null".equals(lowWind)){
                    arefaction.setLowWind("");
                }
                if("null".equals(anion)){
                    arefaction.setAnion("");
                }
                if("null".equals(waterFull)){
                    arefaction.setWaterFull("");
                }
                room.setArefaction(arefaction);
            }
            dto.setRoomList(roomList);

            rtnList.add(dto);
        }

        return rtnList;
    }

    @Override
    public Map<String, List<Map>> getAlarmChart(String isError) {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgName = permissionInfo.getOrgName();
        String orgLevel = permissionInfo.getOrgLevel();
        TreeMap<String, Object> body = new TreeMap<>();
        if(StrUtil.isNotBlank(isError))
        {
            body.put("isError", isError);
        }
        List<AlarmData> alarmDataList = getAlarmData(body);
        alarmDataList.sort((e1,e2) -> {
            if(e1.getOrgName().equals(e2.getOrgName())){
                return e1.getTunnelName().compareTo(e2.getTunnelName());
            }else{
                return e1.getOrgName().compareTo(e2.getOrgName());
            }
        });

        Map<String, Map<String, Map<String, List<AlarmData>>>> groupedData = alarmDataList.stream()
                .collect(Collectors.groupingBy(AlarmData::getOrgName,
                        Collectors.groupingBy(AlarmData::getTunnelName,
                                Collectors.groupingBy(AlarmData::getAlarmPosition))));

        //最终所需格式
        Map<String, List<Map>> alarmMap = new HashMap<>();

        Map<String, List<Map>> finalAlarmMap = alarmMap;
        groupedData.forEach((k, v) -> {
            List<Map> tunnelList = new ArrayList<>();
            //隧道map
            Map<String, List> tunnelMap = new HashMap<>();

            //map存放     告警位置:List<AlarmData>
            Map<String, List<AlarmData>> positionMap = new HashMap();

            String tunnel = "";
            Map<String, Map<String, List<AlarmData>>> inner = v; //隧道 : tunnelNameMap
            for (Map.Entry<String, Map<String, List<AlarmData>>> entry : inner.entrySet()) {
                //隧道名对应一个List<map>集合
                List<Map<String, List<AlarmData>>> positionList = new ArrayList<>();

                tunnel = entry.getKey();
                positionMap = entry.getValue(); //大小桩号房间 : List<AlarmData>
                positionList.add(positionMap);

                tunnelMap.put(tunnel, positionList);
            }

            tunnelList.add(tunnelMap);
            finalAlarmMap.put(k, tunnelList);
        });
        if(ElectromechanicalConstantPC.PERMISSION_GLZX.equals(orgLevel)) {
            List<Map> maps = alarmMap.get(orgName);
            alarmMap = new HashMap<>(1);
            if(null != maps)
            {
                alarmMap.put(orgName, maps);
            }
        }
        return alarmMap;
    }

    @Override
    public void exportAlarmChart(HttpServletResponse response, String isError) {
        Map<String, List<Map>> alarmChart = getAlarmChart(isError);
        List<String> orgSortList = new ArrayList();
        for (Map.Entry<String, List<Map>> entry : alarmChart.entrySet()) {
            orgSortList.add(entry.getKey());
        }
        String[] order = orgSortList.toArray(new String[0]);

        TreeMap<String, Object> body = new TreeMap<>();
        if(StrUtil.isNotBlank(isError))
        {
            body.put("isError", isError);
        }
        //获取告警集数据并排序
        List<AlarmData> alarmData = getAlarmData(body);

        alarmData.sort((o1, o2) -> {
            int index1 = Arrays.asList(order).indexOf(o1.getOrgName());
            int index2 = Arrays.asList(order).indexOf(o2.getOrgName());
            return Integer.compare(index1, index2);
        });

        //需要合并单元格
        List<List<String>> mergeColDataList = Stream.of(alarmData.stream().map(AlarmData::getOrgName).collect(Collectors.toList()),
                alarmData.stream().map(AlarmData::getTunnelName).collect(Collectors.toList()),
                alarmData.stream().map(AlarmData::getAlarmPosition).collect(Collectors.toList())).collect(Collectors.toList());
        //第一列(index=0)和第二列(index=1)
        List<Integer> mergeColIndexList = Stream.of(0, 1, 2).collect(Collectors.toList());
        try {
            response.setCharacterEncoding("UTF-8");
            response.setHeader("content-Type", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode("alarmData" + ExcelTypeEnum.XLSX.getValue(), "UTF-8"));
            EasyExcel.write(response.getOutputStream())
                    .registerWriteHandler(new CustomMergeStrategy(mergeColDataList, mergeColIndexList))
                    .sheet("告警列表")
                    .head(AlarmData.class)
                    .registerWriteHandler(new CustomCellWriteWeightConfig())
                    .doWrite(alarmData);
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
    public JSONObject updateIsError(String id) {
        TreeMap<String, String> signHeader = EncryptUtils.getSignHeader();
        TreeMap<String, Object> body = new TreeMap<>();
        body.put("id", id);
        CameraSignUtils.sign(signHeader, body);
        JSONObject alarmLists = tunnelAlarmApi.setAlarmError(signHeader, body);
        return alarmLists;
    }

    @Override
    public List<Map> getEvents(String tunnelCode) {
        Object get = redisUtil.hget("CACHE_TUNNEL_MONITOR", tunnelCode);
        List<Map> rtn = new ArrayList<>();
        if(null != get)
        {
            rtn = (List<Map>)get;
            if(CollectionUtil.isNotEmpty(rtn)) {
                for (Map map : rtn) {
                    map.put("eventVideo", videoUrlChangeUtil.changeUrlTun(map.get("eventVideo").toString()));
                }
            }
        }
        return rtn;
    }

    @Override
    public List<?> getEventsMap() {
        // 权限过滤
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String sectionCode = permissionInfo.getSectionCode();
        List<JSONObject> rtn  = new ArrayList<>();
        Map<String, CacheTunnel> baseTunnelMap = RedisCacheConvertUtils.getCacheToMap(CacheTunnel.class);
        JSONObject json = cache.getJsonByHash("CACHE_TUNNEL_MONITOR");
        for (String s : json.keySet()) {
            CacheTunnel cacheTunnel = baseTunnelMap.get(s);
            List o = (List)json.get(s);
            String sc = cacheTunnel.getSectionCode();
            if(sectionCode.contains(sc))
            {
                JSONObject j = new JSONObject();
                int eventCount = 0;
                if(CollectionUtil.isNotEmpty(o))
                {
                    eventCount = o.size();
                }
                j.put("tunnelName", cacheTunnel.getTunnelName());
                j.put("tunnelCode", cacheTunnel.getTunnelCode());
                j.put("latitude", cacheTunnel.getLatitude());
                j.put("longitude", cacheTunnel.getLongitude());
                j.put("lenType", cacheTunnel.getLenType());
                j.put("len", cacheTunnel.getLen());
                j.put("eventCount", eventCount);
                rtn.add(j);
            }
        }
        return rtn;
    }

    /**
     * 获取动环告警设备图表实体集
     * @return
     */
    private List<AlarmData> getAlarmData(TreeMap<String, Object> body){
        JSONArray rtnArray = new JSONArray();
        TreeMap<String, String> signHeader = EncryptUtils.getSignHeader();
        CameraSignUtils.sign(signHeader, body);
        JSONObject alarmLists = tunnelAlarmApi.getAlarmList(signHeader, body);
        String code = alarmLists.getString("code");
        if("200".equals(code))
        {
            rtnArray = alarmLists.getJSONArray("obj");
        }
        //获取隧道对应管理中心
//        for (CacheTunnel cacheTunnel : alarmList) {
//            //根据 tunnelCode获取告警信息
//            String tunnelCode = cacheTunnel.getTunnelCode();
//            List<DynamicLoopDeviceDto> dynamicLoopDeviceInfo = getDynamicLoopDeviceInfo(tunnelCode);
//            //大小桩号配电房报警信息
//            for (DynamicLoopDeviceDto dynamicLoopDeviceDto : dynamicLoopDeviceInfo) {
//
//                //大小桩号房间名称
//                String roomName = dynamicLoopDeviceDto.getName();
//                //告警时间
//                String alarmDate = dynamicLoopDeviceDto.getAlarmDate();
//                //除湿机、温湿度
//                List<RoomDetail> roomList = dynamicLoopDeviceDto.getRoomList();
//                for (RoomDetail roomDetail : roomList) {
//                    String name = roomDetail.getName();
//                    HumitureDto tempDto = roomDetail.getTemp();
//                    HumitureDto humidityDto = roomDetail.getHumidity();
//                    if("1".equals(tempDto.getState()) || "1".equals(humidityDto.getState())){
//                        JSONObject json = new JSONObject();
//                        json.put("orgName", cacheTunnel.getOrgName());
//                        json.put("tunnelName", cacheTunnel.getTunnelName());
//                        json.put("alarmPosition", roomName);
//                        json.put("alarmType", name+"温湿度");
//                        //告警信息：温度：xx℃，湿度：xx%
//                        String temp = tempDto.getValue();
//                        String humidity = humidityDto.getValue();
//                        json.put("alarmInfo", "温度：" + temp + "℃，湿度：" + humidity + "%");
//                        json.put("alarmDate", alarmDate);
//                        rtnArray.add(json);
//                    }
//                    ArefactionDto arefaction = roomDetail.getArefaction();
//                    if("1".equals(arefaction.getState())){
//                        JSONObject json = new JSONObject();
//                        json.put("orgName", cacheTunnel.getOrgName());
//                        json.put("tunnelName", cacheTunnel.getTunnelName());
//                        json.put("alarmPosition", roomName);
//                        json.put("alarmType", name+"除湿机");
//                        //告警信息：水满
//                        json.put("alarmInfo", "除湿机水满");
//                        json.put("alarmDate", alarmDate);
//                        rtnArray.add(json);
//                    }
//                }
//                //消防漏水
//                FireControlDto fireControl = dynamicLoopDeviceDto.getFireControl();
//                if("1".equals(fireControl.getState())){
//                    String[] alarmArray = fireControl.getAlarm();
//                    List<String> list = Arrays.asList(alarmArray);
//                    String alarm = "";
//                    for (String str : list) {
//                        alarm = alarm + str + ",";
//                    }
//                    alarm = alarm.substring(0,alarm.lastIndexOf(","));
//                    JSONObject json = new JSONObject();
//                    json.put("orgName", cacheTunnel.getOrgName());
//                    json.put("tunnelName", cacheTunnel.getTunnelName());
//                    json.put("alarmPosition", roomName);
//                    json.put("alarmType", "消防漏水");
//                    json.put("alarmInfo", alarm);
//                    json.put("alarmDate", alarmDate);
//                    rtnArray.add(json);
//                }
//                //ups
//                UPS ups = dynamicLoopDeviceDto.getUps();
//                if("1".equals(ups.getState())){
//                    String[] alarmArray = ups.getAlarm();
//                    List<String> list = Arrays.asList(alarmArray);
//                    String alarm = "";
//                    for (String str : list) {
//                        alarm = alarm + str + ",";
//                    }
//                    alarm = alarm.substring(0,alarm.lastIndexOf(","));
//                    JSONObject json = new JSONObject();
//                    json.put("orgName", cacheTunnel.getOrgName());
//                    json.put("tunnelName", cacheTunnel.getTunnelName());
//                    json.put("alarmPosition", roomName);
//                    json.put("alarmType", "ups");
//                    json.put("alarmInfo", alarm);
//                    json.put("alarmDate", alarmDate);
//                    rtnArray.add(json);
//                }
//                //eps
//                EPS eps = dynamicLoopDeviceDto.getEps();
//                if("1".equals(eps.getState())){
//                    String[] alarmArray = eps.getAlarm();
//                    List<String> list = Arrays.asList(alarmArray);
//                    String alarm = "";
//                    for (String str : list) {
//                        alarm = alarm + str + ",";
//                    }
//                    alarm = alarm.substring(0,alarm.lastIndexOf(","));
//                    JSONObject json = new JSONObject();
//                    json.put("orgName", cacheTunnel.getOrgName());
//                    json.put("tunnelName", cacheTunnel.getTunnelName());
//                    json.put("alarmPosition", roomName);
//                    json.put("alarmType", "eps");
//                    json.put("alarmInfo", alarm);
//                    json.put("alarmDate", alarmDate);
//                    rtnArray.add(json);
//                }
//            }
//        }
        return rtnArray.toJavaList(AlarmData.class);
    }

    /**
     * 获取请求头
     * @param methodName
     * @return
     */
    private TreeMap<String, String> getHeader(String methodName){
        TreeMap<String, String> header = new TreeMap<>();
        header.put("appcode", "zhdn");
        header.put("secretKey", "EFDCBBAD65972D32937B93B51181CD79");
        header.put("methodName", methodName);
        return header;
    }
}