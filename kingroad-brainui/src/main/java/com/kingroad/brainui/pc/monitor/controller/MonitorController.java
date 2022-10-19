package com.kingroad.brainui.pc.monitor.controller;

import com.kingroad.brainui.pc.monitor.dto.MonitorOnlineDto;
import com.kingroad.brainui.pc.monitor.service.MonitorService;
import com.kingroad.brainui.resultutils.JsonResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author yf
 * @date 2022/3/30
 **/
@Slf4j
@RestController
@Api(tags = "监控")
@RequestMapping("/pc/monitor")
public class MonitorController {

    @Autowired
    private MonitorService service;

    @Deprecated
    @GetMapping("")
    @ApiOperation("获取监控在线率（已废弃）")
    public JsonResult<MonitorOnlineDto> getMonitorOnlineStatistic(){
        return JsonResult.ok(this.service.getMonitorOnlineStatistic());
    }

}
