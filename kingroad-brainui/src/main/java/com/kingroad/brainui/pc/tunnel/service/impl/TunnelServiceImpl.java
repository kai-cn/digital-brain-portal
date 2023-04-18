package com.kingroad.brainui.pc.tunnel.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import com.alibaba.fastjson.JSONObject;
import com.dtflys.forest.exceptions.ForestRuntimeException;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.pc.tunnel.client.ITunnelApi;
import com.kingroad.brainui.pc.tunnel.dto.*;
import com.kingroad.brainui.pc.tunnel.dto.inside.*;
import com.kingroad.brainui.pc.tunnel.service.TunnelService;
import com.kingroad.brainui.pc.video.service.VideoService;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import com.kingroad.brainui.tool.cache.util.RedisUtil;
import com.kingroad.brainui.web.video.dto.TunnelDetailDto;
import com.kingroad.brainui.web.video.dto.VideoCloudDataDto;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Service
public class TunnelServiceImpl implements TunnelService {

    @Resource
    ITunnelApi tunnelApi;

    @Autowired
    private PermissionService permissionService;

    @Autowired
    private CacheUtil cache;

    @Autowired
    private VideoService videoService;

    @Autowired
    private RedisUtil redisUtil;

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
    public DynamicLoopDeviceDto getDynamicLoopDeviceInfo(String tunnelCode, String key) {
        DynamicLoopDeviceDto result = new DynamicLoopDeviceDto();
        List<HumitureDto> humitureDtos = new ArrayList<>();
        List<ArefactionDto> arefactionDtos = new ArrayList<>();
        FanDto fanDto = new FanDto();
        FireControlDto fireControlDto = new FireControlDto();
        EPS eps = new EPS();
        UPS ups = new UPS();
        DistributionDto distributionDto = new DistributionDto();
        //CACHE_TUNNEL_DYNAMIC_DETAIL:隧道编码
        List<Object> cacheList = redisUtil.lGet(ElectromechanicalConstantPC.CACHE_TUNNEL_DYNAMIC_DETAIL + tunnelCode, 0, -1);

        for (Object o : cacheList) {
            HashMap cacheMap = (HashMap) o;
            String name = (String) cacheMap.get("name");
            HashMap infoMap = (HashMap)cacheMap.get("info");
            //发电间/主机房/高压间/低压间 动态设备集合
            List<HashMap> roomList = (List<HashMap>) infoMap.get("roomList");

            for (HashMap tempMap : roomList) {
                String roomName = (String) tempMap.get("name");
                String redPoint = (String)tempMap.get("state");
                //根据key值动态存入设备
                if(key.equals(roomName)){
                    HashMap tempHumidityMap = (HashMap) tempMap.get("tempHumidity");
                    HumitureDto tempHumidity = new JSONObject(tempHumidityMap).toJavaObject(HumitureDto.class);
                    String temp = tempHumidity.getTemp();
                    String humidity = tempHumidity.getHumidity();
                    if("null".equals(temp)){
                        tempHumidity.setTemp("");
                    }
                    if("null".equals(humidity)){
                        tempHumidity.setHumidity("");
                    }
                    tempHumidity.setDistributionName(name);
                    tempHumidity.setRedPoint(redPoint);

                    HashMap arefactionMap = (HashMap) tempMap.get("arefaction");
                    ArefactionDto arefaction = new JSONObject(arefactionMap).toJavaObject(ArefactionDto.class);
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

                    arefaction.setDistributionName(name);
                    arefaction.setRedPoint(redPoint);
                    humitureDtos.add(tempHumidity);
                    arefactionDtos.add(arefaction);
                }
            }

            //固定设备
            //风机
            HashMap fanMap = (HashMap) infoMap.get("fan");
            JSONObject fanJson = new JSONObject(fanMap);
            fanDto.setFans(fanJson.getJSONArray("list").toJavaList(FanDetail.class));
            List<FanDetail> fans = fanDto.getFans();
            List<FanDetail> collect = fans.stream().peek(e -> {
                String value = e.getValue();
                if("null".equals(value)){
                    e.setValue("");
                }
            }).collect(Collectors.toList());
            fanDto.setFans(collect);
            fanDto.setState(fanJson.getString("state"));
            //消防漏水
            HashMap fireControlMap = (HashMap) infoMap.get("fireControl");
            JSONObject fireJson = new JSONObject(fireControlMap);
            fireControlDto = fireJson.toJavaObject(FireControlDto.class);
            //eps
            HashMap epsMap = (HashMap) infoMap.get("eps");
            eps = new JSONObject(epsMap).toJavaObject(EPS.class);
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

            //ups
            HashMap upsMap = (HashMap) infoMap.get("ups");
            ups = new JSONObject(upsMap).toJavaObject(UPS.class);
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
            distributionDto.setLineOne(lineOne);
            distributionDto.setLineTwo(lineTwo);
            distributionDto.setLineThree(lineThree);
            distributionDto.setLineFour(lineFour);
            distributionDto.setState(distrJson.getString("state"));

            //非发电间选项结束循环
            if(!"发电间".equals(key)){
                break;
            }
        }
        result.setHumitureDtos(humitureDtos);
        result.setArefactionDtos(arefactionDtos);
        result.setFanDto(fanDto);
        result.setFireControlDto(fireControlDto);
        result.setEps(eps);
        result.setUps(ups);
        result.setDistributionDto(distributionDto);
        return result;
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