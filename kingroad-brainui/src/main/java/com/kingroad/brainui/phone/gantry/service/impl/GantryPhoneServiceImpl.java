package com.kingroad.brainui.phone.gantry.service.impl;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.enums.CameraFaultEnum;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.phone.gantry.dto.CameraDeviceDto;
import com.kingroad.brainui.phone.gantry.dto.FlowDto;
import com.kingroad.brainui.phone.gantry.dto.GantryDto;
import com.kingroad.brainui.phone.gantry.dto.GantryStaticDto;
import com.kingroad.brainui.phone.gantry.service.IGantryPhoneService;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * GantryPhoneServiceImpl Description
 *
 * @author Alec
 * @date 2026-01-20 16:58
 */
@Service
public class GantryPhoneServiceImpl implements IGantryPhoneService {

    @Resource
    private PermissionService permissionService;

    @Resource
    private CacheUtil cache;

    @Override
    public GantryStaticDto gantryList() {
        // 获取权限
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        List<String> sectionCodeList = Arrays.asList(permissionInfo.getSectionCode().split(","));

        JSONObject gantryJson = cache.getJsonByHash(ElectromechanicalConstant.GANTRY_HASH_CACHE_KEY);
        JSONObject gantryFlowJson = cache.getJsonByHash(ElectromechanicalConstant.GANTRY_FLOW);

        List<GantryDto> collect = getDto(gantryFlowJson, gantryJson);
        // 根据路段编码过滤
        collect.removeIf(e -> !sectionCodeList.contains(e.getSectionCode()));

        return getStaticDto(collect);
    }

    @Override
    public GantryStaticDto gantryList(List<String> gantryCodes) {
        JSONObject gantryJson = cache.getJsonByHash(ElectromechanicalConstant.GANTRY_HASH_CACHE_KEY);
        JSONObject gantryFlowJson = cache.getJsonByHash(ElectromechanicalConstant.GANTRY_FLOW);
        List<GantryDto> collect = getDto(gantryFlowJson, gantryJson);
        collect.removeIf(e -> !gantryCodes.contains(e.getCode()));
        return getStaticDto(collect);
    }

    private GantryStaticDto getStaticDto(List<GantryDto> collect)
    {
        GantryStaticDto result = new GantryStaticDto();
        result.setGantrys(collect);
        result.setEtcGantryNum(collect.size());
        int flowExceptionNum = (int) collect.stream().filter(e -> e.getFlowStatus() == 1).count();
        result.setFlowExceptionNum(flowExceptionNum);
        int faultNum = (int) collect.stream().filter(e -> e.getDeviceStatus() == 1).count();
        result.setFulatNum(faultNum);
        result.setCameraNum(collect.stream().mapToInt(e -> e.getCameras().size()).sum());
        //统计门架故障总数
        result.setSumNum(flowExceptionNum + faultNum);
        return result;
    }

    private List<GantryDto> getDto(JSONObject gantryFlowJson, JSONObject gantryJson)
    {
        //不统计省界门架
        return gantryFlowJson.keySet().stream()
                .filter(key -> gantryJson.getJSONObject(key) != null)
                .map(key -> {
                    JSONObject json = gantryFlowJson.getJSONObject(key);
                    JSONObject jsonObject = gantryJson.getJSONObject(key);
                    GantryDto dto = new GantryDto();
                    dto.setCode(key);
                    dto.setSectionCode(jsonObject.getString("sectionCode"));
                    dto.setName(jsonObject.getString("gantryName"));
                    dto.setOrgName(json.getString("orgName"));
                    dto.setLatitude(jsonObject.getString("lat"));
                    dto.setLongitude(jsonObject.getString("lon"));
                    dto.setLocation(json.getString("sectionName") + json.getString("pileNo"));
                    dto.setDirection(json.getString("direction"));
                    JSONArray cameraArray = json.getJSONArray("deviceState");
                    JSONArray flowArray = json.getJSONArray("latestFlow");
                    List<CameraDeviceDto> cameras = initCameras(cameraArray);
                    List<FlowDto> flows = initFlows(flowArray);
                    flows.add(0, new FlowDto(json.getString("statisticsDate"), json.getIntValue("flow"), json.getIntValue("level"), null, null, false));
                    dto.setCameras(cameras);
                    dto.setFlows(flows);
                    //不统计省界门架
                    dto.setFlowStatus(flows.stream().anyMatch(e -> e.isAbnormal() && (ObjectUtils.isEmpty(json.get("boundary")) || !json.getBoolean("boundary"))) ? 1 : 0);
                    dto.setDeviceStatus(cameras.stream().anyMatch(e -> e.getStatus() != 0 && (ObjectUtils.isEmpty(json.get("boundary")) || !json.getBoolean("boundary"))) ? 1 : 0);
                    dto.setDayPhotoNum(json.getIntValue("flow"));
                    return dto;
                }).collect(Collectors.toList());
    }

    private List<CameraDeviceDto> initCameras(JSONArray jsonArray) {
        if(jsonArray == null || jsonArray.isEmpty()) {return Collections.emptyList();}
        return IntStream.range(0, jsonArray.size()).mapToObj(index -> {
            JSONObject cameraJson = jsonArray.getJSONObject(index);
            CameraDeviceDto camera = new CameraDeviceDto();
            camera.setName("抓拍" + cameraJson.getString("equipmentIp"));
            int state = cameraJson.getIntValue("state");
            camera.setStatus(state);
            camera.setFaultName(CameraFaultEnum.getByStatus(state).getFaultName());
            if(state != 0) {
                camera.setFaultTimeStart(cameraJson.getString("lastTime"));
                camera.setDuration(cameraJson.getString("duration"));
            }
            return camera;
        }).collect(Collectors.toList());
    }

    private List<FlowDto> initFlows(JSONArray flowArray) {
        if(flowArray == null || flowArray.isEmpty()) {return new ArrayList<>();}
        return IntStream.range(0, flowArray.size()).mapToObj(index -> {
            JSONObject jsonObject = flowArray.getJSONObject(index);
            FlowDto dto = new FlowDto();
            dto.setErrorRate(jsonObject.getDoubleValue("errorRate"));
            dto.setAbnormal(jsonObject.getBoolean("abnormal"));
            dto.setFlow(jsonObject.getIntValue("flow"));
            dto.setLevel(jsonObject.getIntValue("level"));
            dto.setReportFlow(jsonObject.getIntValue("reportFlow"));
            dto.setStatisticsDate(jsonObject.getString("statisticsDate"));
            return dto;
        }).collect(Collectors.toList());
    }
}
