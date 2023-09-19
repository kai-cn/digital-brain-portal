package com.kingroad.brainui.pc.realTimeEvent.controller;

import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.pc.realTimeEvent.service.RealTimeEventService;
import com.kingroad.brainui.resultutils.JsonResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author zzj
 * @className RealTimeEventService
 * @description
 * @date 2023/9/14 10:53
 **/
@Slf4j
@Api(tags = "实时事件")
@RestController
@RequestMapping("/pc/realTimeEvent")
public class RealTimeEventController {

    @Autowired
    private RealTimeEventService realTimeEventService;

    @GetMapping("/findAll")
    @ApiOperation("实时事件信息")
    public JsonResult<JSONObject> getRealTimeEvent() {
        return JsonResult.ok(realTimeEventService.getRealTimeEvent());
    }

}
