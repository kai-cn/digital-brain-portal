package com.kingroad.brainui.pc.monitor.controller;

import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.pc.monitor.dto.MonitorDto;
import com.kingroad.brainui.resultutils.JsonResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/12/15 09:15
 */
@Slf4j
@Api(tags = "监控资源")
@RestController
@RequestMapping("pc/monitor")
public class MonitorController {
    @Autowired
    private CacheUtil cache;

    @GetMapping("/sectionMonitorList")
    @ApiOperation("列表_道路监控")
    public JsonResult<MonitorDto> sectionMonitorList() {
        MonitorDto result = new MonitorDto();
        return JsonResult.ok(result);
    }
}
