package com.kingroad.brainui.pc.monitor.controller;

import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.pc.cacheEntity.basics.MonitorResourceLane;
import com.kingroad.brainui.pc.cacheEntity.section.SectionYesterdayFirstCache;
import com.kingroad.brainui.pc.monitor.dto.MonitorDto;
import com.kingroad.brainui.pc.monitor.dto.MonitorTypeDto;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/12/15 09:15
 */
@Slf4j
@Api(tags = "监控资源")
@RestController
@RequestMapping("pc/monitor")
public class MonitorController {

    @GetMapping("/getMonitorList")
    @ApiOperation("列表_道路监控")
    public JsonResult<List<MonitorDto>> sectionMonitorList(@Validated MonitorTypeDto dto) {
        List<MonitorDto> result;
        String type = dto.getType();
        switch (type) {
            case "1":// 道路
                result = getSectionMonitorList();
                break;
            /*case "2":// 收费站
                result = getTollMonitorList();
                break;
            case "3":// 隧道
                result = getTunnelMonitorList();
                break;
            case "4":// 服务区
                result = getServiceMonitorList();
                break;*/
            default:// 道路
                result = getSectionMonitorList();
        }
        return JsonResult.ok(result);
    }

    public List<MonitorDto> getSectionMonitorList(){
        Map<String, MonitorResourceLane> cacheToMap = RedisCacheConvertUtils.getCacheToMap(MonitorResourceLane.class);
        List<MonitorDto> collect = cacheToMap.values().stream()
                .map(obj -> {
                    MonitorDto monitorDto = new MonitorDto(
                            obj.getCameraIndexCode(),
                            obj.getName(),
                            obj.getStatus(),
                            obj.getCameraType(),
                            obj.getLongitude(),
                            obj.getLatitude()
                    );
                    return monitorDto;
                })
                .collect(Collectors.toList());
        return collect;
    }

}
