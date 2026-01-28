package com.kingroad.brainui.pc.bigscreen.controller;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.pc.bigscreen.domain.HikUnit;
import com.kingroad.brainui.pc.bigscreen.dto.TrDrStatictisDto;
import com.kingroad.brainui.pc.bigscreen.service.IDisPatchNewService;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kuiren.common.easyui.RetData;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * DispatchNewController Description
 *
 * @author Alec
 * @date 2023-09-18 16:06
 */
@Slf4j
@Api(tags = "新大屏调度云")
@RestController
@RequestMapping("bigScreen/dispatchNew")
public class DispatchNewController {

    @Resource
    private IDisPatchNewService disPatchNewService;

    @Resource
    private PermissionService permissionService;

    @GetMapping("/getNearBy")
    @ApiOperation(value = "查询附近应急资源",notes = "查询附近应急资源")
    public RetData<?> getNearByLocation(Double longitude, Double latitude, @RequestParam(required = false) Double distance,
                                        @RequestParam(required = false) String type)
    {
        return RetData.succuess(disPatchNewService.getNearByLocation(longitude, latitude, distance, type));
    }

    @ApiOperation(value = "应急资源数量统计",notes = "应急资源数量统计")
    @GetMapping("/getCountNums")
    public RetData<?> getCountNums()
    {
        return RetData.succuess(disPatchNewService.getCountNums());
    }

    @ApiOperation(value = "本月应急事件",notes = "本月应急事件")
    @GetMapping("/getCountRescues")
    public RetData<?> getCountRescues()
    {
        return RetData.succuess(disPatchNewService.getRescues());
    }

    @ApiOperation("查询监控目录")
    @GetMapping("/getAllHik")
    public JsonResult<?> getAllHik() {
        List<HikUnit> hikUnitTree = disPatchNewService.getHikUnitTree();
        return JsonResult.ok(hikUnitTree);
    }

    @ApiOperation("查询视频终端")
    @GetMapping("/tVideoTerminals/list")
    public JsonResult<?> getVideoTerminals() {
        List<JSONObject> rtn = new ArrayList<>();
        List<JSONObject> vt = disPatchNewService.getRedisList(ElectromechanicalConstant.CACHE_SPDH);
        List<JSONObject> droneList =  disPatchNewService.getRedisList(ElectromechanicalConstant.CACHE_DRONE);
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgLevel = permissionInfo.getOrgLevel();
        String orgName = permissionInfo.getOrgName();
        if(CollectionUtil.isNotEmpty(vt))
        {
            if(ElectromechanicalConstantPC.PERMISSION_GLZX.equals(orgLevel))
            {
                vt = vt.stream().filter(v -> StrUtil.isNotEmpty(v.getString("groupName")) && v.getString("groupName").contains(orgName)).collect(Collectors.toList());
            }
            rtn.addAll(vt);
        }
        if(CollectionUtil.isNotEmpty(droneList))
        {
            droneList = droneList.stream().filter(v -> StrUtil.isNotEmpty(v.getString("name"))).collect(Collectors.toList());
            if(ElectromechanicalConstantPC.PERMISSION_GLZX.equals(orgLevel))
            {
                droneList = droneList.stream().filter(v -> StrUtil.isNotEmpty(v.getString("name")) && v.getString("name").contains(orgName)).collect(Collectors.toList());
            }
            rtn.addAll(droneList);
        }
        return JsonResult.ok(rtn);
    }

    /**
     *
     * @param name 监控名称
     * @param type 1、收费站；2、管理中心；3、养护站；4、服务区；5、驻点
     * @return json
     */
    @ApiOperation("查询指定名称视频终端")
    @GetMapping("/tVideoTerminals/findByName")
    public JsonResult<?> getVideoTerminals(String name, String type) {
        if(StrUtil.isEmpty(name) || StrUtil.isEmpty(type))
        {
            return JsonResult.fail("参数不能为空！");
        }
        List<JSONObject> rtn = new ArrayList<>();
        List<JSONObject> vt = disPatchNewService.getRedisList(ElectromechanicalConstant.CACHE_SPDH);
        String group = getGroup(type);
        for (JSONObject json : vt) {
            String groupName = json.getString("groupName");
            String searchName = json.getString("name");
            if(StrUtil.isBlank(groupName))
            {
                continue;
            }
            if(groupName.contains(group) && searchName.startsWith(name))
            {
                rtn.add(json);
            }
        }
        if(CollectionUtil.isNotEmpty(rtn))
        {
            rtn.sort(Comparator.comparing(o -> o.getString("name")));
        }
        return JsonResult.ok(rtn);
    }

    @NotNull
    private String getGroup(String type) {
        String group = "";
        if(ElectromechanicalConstant.ONE.equals(type))
        {
            group = "收费站";
        }
        else if(ElectromechanicalConstant.TWO.equals(type))
        {
            group = "信息分中心";
        }
        else if(ElectromechanicalConstant.THREE.equals(type))
        {
            group = "养护站";
        }
        else if(ElectromechanicalConstant.FOUR.equals(type))
        {
            group = "服务区";
        }
        else if(ElectromechanicalConstant.FIVE.equals(type))
        {
            group = "救援大队";
        }
        return group;
    }

    @ApiOperation("查询视频终端详情")
    @GetMapping("/tVideoTerminals/{id}")
    public JsonResult<?> getVideoTerminal(@PathVariable String id) {
        JSONObject rtn = disPatchNewService.getRedisDetail(ElectromechanicalConstant.CACHE_SPDH, id);
        if(null == rtn)
        {
            rtn = disPatchNewService.getRedisDetail(ElectromechanicalConstant.CACHE_DRONE, id);
        }
        return JsonResult.ok(rtn);
    }

    @ApiOperation("查询视频终端统计信息")
    @GetMapping("/tVideoTerminals/Statistics")
    public JsonResult<?> getVideoTerminalStatistics(TrDrStatictisDto dto) {
        List<TrDrStatictisDto> rtn = disPatchNewService.getTrStatictis(dto);
        JSONObject json = new JSONObject();
        int total = 0;
        int online = 0;
        int offline = 0;
        BigDecimal rate = BigDecimal.ZERO;
        if(CollectionUtil.isNotEmpty(rtn))
        {
            for (TrDrStatictisDto v : rtn) {
                Integer totalNum = v.getTotalNum();
                Integer onlineNum = v.getOnlineNum();
                Integer offLineNum = v.getOffLineNum();
                total += totalNum;
                online += onlineNum;
                offline += offLineNum;
            }
            rate = new BigDecimal(online).divide(new BigDecimal(total), 4, RoundingMode.HALF_UP).multiply(new BigDecimal("100")).setScale(2, RoundingMode.HALF_UP);
        }
        json.put("total", total);
        json.put("online", online);
        json.put("offline", offline);
        json.put("rate", rate);
        json.put("list", rtn);
        return JsonResult.ok(json);
    }

    @ApiOperation("查询视频终端统计信息")
    @GetMapping("/tVideoTerminals/downloadStatistics")
    public void getDownloadVtStatistics(TrDrStatictisDto dto, HttpServletResponse response) {
        disPatchNewService.downloadTrStatictis(dto, response);
    }

    @ApiOperation("查询视频终端统计信息")
    @GetMapping("/tVideoTerminals/orgTree")
    public JsonResult<?> getVideoTerminalOrgTree() {
        List<JSONObject> rtn = disPatchNewService.getTrOrgTree();
        return JsonResult.ok(rtn);
    }

    @ApiOperation("查询养护站")
    @GetMapping("/tMaintainGroup/list")
    public JsonResult<?> getMaintainGroup() {
        List<JSONObject> rtn = disPatchNewService.getYhzList();
        return JsonResult.ok(rtn);
    }

    @ApiOperation("查询养护站详情")
    @GetMapping("/tMaintainGroup/{id}")
    public JsonResult<?> getMaintainGroupDetail(@PathVariable String id) {
        JSONObject rtn = disPatchNewService.getRedisDetail(ElectromechanicalConstant.CACHE_YHZ, id);
        return JsonResult.ok(rtn);
    }

    @ApiOperation("查询维护组")
    @GetMapping("/tSyncOrgExtension/list")
    public JsonResult<?> getSyncOrgExtension() {
        List<JSONObject> rtn = disPatchNewService.getRedisList(ElectromechanicalConstant.CACHE_WHZ);
        return JsonResult.ok(rtn);
    }

    @ApiOperation("查询维护组详情")
    @GetMapping("/tSyncOrgExtension/{id}")
    public JsonResult<?> getSyncOrgExtensionDetail(@PathVariable String id) {
        JSONObject rtn = disPatchNewService.getRedisDetail(ElectromechanicalConstant.CACHE_WHZ, id);
        return JsonResult.ok(rtn);
    }

    @ApiOperation("查询救援车辆")
    @GetMapping("/tRescueCar/list")
    public JsonResult<?> getRescueCar() {
        List<JSONObject> rtn = disPatchNewService.getRedisList(ElectromechanicalConstant.CACHE_CP);
        return JsonResult.ok(rtn);
    }

    @ApiOperation("查询救援车辆详情")
    @GetMapping("/tRescueCar/{id}")
    public JsonResult<?> getRescueCarDetail(@PathVariable String id) {
        JSONObject rtn = disPatchNewService.getRedisDetail(ElectromechanicalConstant.CACHE_CP, id);
        return JsonResult.ok(rtn);
    }

    @ApiOperation("查询应急仓库（南昌北）")
    @GetMapping("/emewarehouse")
    public JsonResult<?> getEmeWarehouse() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        List<JSONObject> rtn = disPatchNewService.getEmeWarehouseList(permissionInfo);
        return JsonResult.ok(rtn);
    }

    @ApiOperation("查询应急站点（南昌北）")
    @GetMapping("/emestation")
    public JsonResult<?> getEmeStation() {
        List<JSONObject> rtn = disPatchNewService.getEmeStationList();
        return JsonResult.ok(rtn);
    }

    @ApiOperation("查询灾害隐患（南昌北）")
    @GetMapping("/emedis")
    public JsonResult<?> getEmeDis() {
        List<JSONObject> rtn = disPatchNewService.getEmeDisList();
        return JsonResult.ok(rtn);
    }

    @ApiOperation("查询冰雪灾害预警（南昌北）")
    @GetMapping("/icedis")
    public JsonResult<?> getIceDis() {
        List<JSONObject> rtn = disPatchNewService.getIceDisList();
        return JsonResult.ok(rtn);
    }

    @ApiOperation("存储冰雪灾害预警（南昌北）")
    @PostMapping("/saveicedis")
    public JsonResult<?> saveIceDis(@RequestBody JSONObject json) {
        return disPatchNewService.saveIceDis(json);
    }

    @ApiOperation("查询事态感知事件")
    @GetMapping("/situationawaren")
    public JsonResult<?> getSituationAwareness() {
        List<JSONObject> rtn = disPatchNewService.getSituationAwareness();
        return JsonResult.ok(rtn);
    }

    @ApiOperation("查询交通态势（路段）")
    @GetMapping("/trafficsituation")
    public JsonResult<?> getTrafficSituation() {
        List<JSONObject> rtn = disPatchNewService.getTrafficSituation();
        return JsonResult.ok(rtn);
    }

    @ApiOperation("查询事态感知事件")
    @GetMapping("/situationawaren/{id}")
    public JsonResult<?> getSituationAwareness(@PathVariable String id) {
        JSONObject rtn = disPatchNewService.getSituationAwareness(id);
        return JsonResult.ok(rtn);
    }
}
