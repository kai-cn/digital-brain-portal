package com.kingroad.brainui.pc.road.controller;

import cn.hutool.core.bean.BeanUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.enums.DirectionEnum;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.pc.realtimeevent.service.RealTimeEventService;
import com.kingroad.brainui.pc.road.domain.RoadBroadcast;
import com.kingroad.brainui.pc.road.service.IRoadBroadcastService;
import com.kingroad.brainui.pc.road.vo.ExcelDto;
import com.kingroad.brainui.pc.road.vo.PlayDto;
import com.kingroad.brainui.pc.road.vo.VendorEnum;
import com.kingroad.brainui.resultutils.JsonResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 道路广播基础表(RoadBroadcast)表控制层
 *
 * @author makejava
 * @since 2026-01-29 14:10:12
 */
@Slf4j
@RestController
@RequestMapping("roadBroadcast")
public class RoadBroadcastController {

    @Resource
    private PermissionService permissionService;

    @Resource
    private CacheUtil cacheUtil;

    @Resource
    private RealTimeEventService realTimeEventService;

    /**
     * 服务对象
     */
    @Resource
    private IRoadBroadcastService roadBroadcastService;

    /**
     * 查询所有道路广播
     * @return json
     */
    @GetMapping("/getRoadBroadcastMap")
    public JsonResult<?> getAllRoadBroadcast()
    {
        RoadBroadcast query = new RoadBroadcast();
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        if(ElectromechanicalConstantPC.PERMISSION_GLZX.equals(permissionInfo.getOrgLevel()))
        {
            query.setOrgCode(permissionInfo.getOrgCode());
            return JsonResult.ok(roadBroadcastService.findListWithState(query));
        }
        List<RoadBroadcast> all = roadBroadcastService.findListWithState(query);
        return JsonResult.ok(all);
    }

    @GetMapping("/getRoadBroadcast")
    public JsonResult<?> getAllRoadBroadcast(@RequestParam String id)
    {
        RoadBroadcast byId = roadBroadcastService.findByIdWithState(id);
        return JsonResult.ok(byId);
    }

    @GetMapping("/getCurrentState")
    public JSONObject getCurrentState(@RequestParam String id)
    {
        return roadBroadcastService.currentState(id);
    }
    @GetMapping("/getAudioList")
    public JSONObject getAudioList(@RequestParam String id)
    {
        return roadBroadcastService.audioList(id);
    }
    @GetMapping("/getCurrentPlayContext")
    public JSONObject getCurrentPlayContext(@RequestParam String id)
    {
        return roadBroadcastService.currentPlayContext(id);
    }

    @GetMapping("/stopBroadcast")
    public JSONObject stopBroadcast(@RequestParam String id)
    {
        return roadBroadcastService.stopBroadcast(id);
    }

    @PostMapping("/playBroadcast")
    public JSONObject playBroadcast(@RequestBody PlayDto dto)
    {
        return roadBroadcastService.playBroadcast(null, dto);
    }

//    @PostMapping("/sendBroadcast")
//    public JsonResult<?> sendBroadcast(@RequestParam(required = false) MultipartFile voiceFile, @RequestParam(required = false) String text)
//    {
//        return JsonResult.ok(roadBroadcastService.sendBroadcast(voiceFile, text));
//    }

    @GetMapping("/copy")
    public JsonResult<?> copy()
    {
        roadBroadcastService.copyFromCopy();
        return JsonResult.ok();
    }

    @GetMapping("/testQuery")
    public JsonResult<?> testQuery()
    {
        RoadBroadcast query = new RoadBroadcast();

        File f = new File("E://IdeaProjects//java-digital-brain-portal//kingroad-boot//src//test//resources//副本方兴公司负责区域点位表.xlsx");
        List<ExcelDto> list = EasyExcel.read(f).head(ExcelDto.class).sheet(0).doReadSync();
        if(!list.isEmpty())
        {
            List<RoadBroadcast> rtn = new ArrayList<>();
            JSONObject mangerCenter = cacheUtil.getJsonByHash(ElectromechanicalConstant.MANAGE_CENTER_ORG_CACHE);
            Map<String, JSONObject> orgMap = mangerCenter.keySet().stream().map(mangerCenter::getJSONObject)
                    .collect(Collectors.toMap(j -> j.getString("orgName"), j -> j));
            list.forEach(item -> {
                RoadBroadcast temp = new RoadBroadcast();
                BeanUtil.copyProperties(item, temp);
                String name = temp.getRoadCode() + temp.getRoadName() + "-" + temp.getSceneName() + "-" +temp.getPile() + "-" + temp.getDirection();
                temp.setName(name);
                temp.setOrgCode(orgMap.get(temp.getOrgName()).getString("orgCode"));

                VendorEnum enumByOriginal = VendorEnum.getEnumByOriginal(temp.getVendorType());
                if(null != enumByOriginal)
                {
                    temp.setVendorType(enumByOriginal.getChangeUrl());
                }

                DirectionEnum enumByValue = DirectionEnum.getEnumByValue(temp.getDirection());
                String direction = "1";
                if(null != enumByValue)
                {
                    direction = enumByValue.getCode();
                }
                temp.setDirection(direction);
                String pile = temp.getPile().replace("K", "").replaceAll(" ", ".").replace("+", ".");
                JSONObject lonLat = null;
                try {
                    lonLat = realTimeEventService.getPileToLonLat(temp.getRoadCode(), pile, direction);
                }
                catch (Exception e) {
                    try {
                        if ("1".equals(direction)) {
                            lonLat = realTimeEventService.getPileToLonLat(temp.getRoadCode(), pile, "2");
                        } else {
                            lonLat = realTimeEventService.getPileToLonLat(temp.getRoadCode(), pile, "1");
                        }
                    }catch (Exception ignored) {
                    }
                    log.error("转换经纬度失败{}", name);
                }
                if(lonLat != null)
                {
                    temp.setLongitude(lonLat.getString("longitude"));
                    temp.setLatitude(lonLat.getString("latitude"));
                }
                else
                {
                    log.info("未找到经纬度{}", name);
                }
                rtn.add(temp);
            });
            log.info("读取数量{}", list.size());
            if(!rtn.isEmpty())
            {
                rtn.forEach(r -> {
                    r.setCreateTime(new java.util.Date());
                    r.setCreateBy("kingroad");
                    r.setIsEnable("1");
                    log.info("正在保存{}", r.getName());
                    roadBroadcastService.saveOrUpdate(r);
                });
            }
            return JsonResult.ok(rtn);
        }

        return JsonResult.ok(query);
    }

}

