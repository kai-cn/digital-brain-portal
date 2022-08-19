package com.kingroad.brainui.pc.tunnel.controller;

import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.pc.tunnel.dto.DeviceOnlineDto;
import com.kingroad.brainui.pc.tunnel.service.TunnelService;
import com.kingroad.brainui.resultutils.JsonResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@Api(tags = "隧道控制器")
@RestController
@RequestMapping("pc/tunnel")
public class TunnelController {

    @Autowired
    private CacheUtil cache;

    @Autowired
    private PermissionService permissionService;

    @Autowired
    private TunnelService tunnelService;

    @GetMapping("/getDeviceOnline")
    @ApiOperation("获取设备在线率及数量")
    public JsonResult<DeviceOnlineDto> getDeviceOnline(@RequestParam String[] tunnelCodes){
        JSONObject json = tunnelService.getDeviceOnlineData(tunnelCodes);
        DeviceOnlineDto result = json.toJavaObject(DeviceOnlineDto.class);

        return JsonResult.ok(result);
    }
}
