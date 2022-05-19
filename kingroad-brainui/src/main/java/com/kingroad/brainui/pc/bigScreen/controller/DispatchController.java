package com.kingroad.brainui.pc.bigScreen.controller;

import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.pc.cacheEntity.basics.ManagementMileageCache;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.resultutils.JsonResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@Api(tags = "大屏调度云")
@RestController
@RequestMapping("bigScreen/dispatch")
public class DispatchController {

    @Autowired
    private CacheUtil cacheUtil;

    @Autowired
    private PermissionService permissionService;

    @GetMapping("/getManagementMileage")
    @ApiOperation("管理里程")
    public JsonResult<ManagementMileageCache> getManagementMileage() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();

        ManagementMileageCache result = new ManagementMileageCache();
        return JsonResult.ok(result);
    }
}
