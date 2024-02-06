package com.kingroad.brainui.pc.tollAge.controller;

import cn.hutool.core.util.StrUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.pc.cacheentity.toll.CacheTollCarFlowWeek;
import com.kingroad.brainui.pc.cacheentity.toll.CacheTollInfo;
import com.kingroad.brainui.pc.cacheentity.toll.CacheTollYesterdayFee;
import com.kingroad.brainui.pc.cacheentity.toll.TollCache;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.pc.tollAge.dto.DayFlowDto;
import com.kingroad.brainui.pc.tollAge.dto.TollOftenFlushDataDto;
import com.kingroad.brainui.pc.tollAge.dto.TollStableDto;
import com.kingroad.brainui.pc.tollAge.service.TollageService;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Slf4j
@Api(tags = "收费站弹窗")
@RestController
@RequestMapping("pc/windowToll")
public class WindowTollController {

    @Autowired
    private PermissionService permissionService;

    @Autowired
    private TollageService tollageService;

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

        TollCache tollCache = RedisCacheConvertUtils.getCacheByKey(tollCode, TollCache.class);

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
        tollStableDto.setIsAccess(tollCache.getIsAccess());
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
        return tollageService.getTollOftenFlushData(tollCode);
    }
}
