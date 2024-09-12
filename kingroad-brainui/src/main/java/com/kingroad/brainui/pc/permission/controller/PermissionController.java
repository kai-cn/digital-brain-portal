package com.kingroad.brainui.pc.permission.controller;

import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kuiren.org.domain.TOrg;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

/**
 * @author yangfu
 * @date 2022/4/27 17:20
 **/
@Slf4j
@Api(tags = "pc用户权限类型")
@RestController
@RequestMapping("pc/permission")
public class PermissionController {

    @Autowired
    private PermissionService permissionService;

    @GetMapping("")
    @ApiOperation("pc用户权限信息")
    public JsonResult<PermissionDto> getPermission(){
        return JsonResult.ok(this.permissionService.getRawPermissionInfo());
    }

    @GetMapping("select")
    @ApiOperation("pc用户选择的权限信息")
    public JsonResult<PermissionDto> getPermissionSelect(){
        return JsonResult.ok(this.permissionService.getPermissionInfo());
    }

    @GetMapping("/userOrg")
    @ApiOperation("pc用户组织（管理中心以上层级）")
    public JsonResult<Map> getUserOrg()
    {
        return JsonResult.ok(permissionService.getUserOrg());
    }

    @GetMapping("/orgSelect")
    @ApiOperation("用户组织选择")
    public JsonResult orgSelect(@RequestParam String orgCode)
    {
        permissionService.orgSelect(orgCode);
        return JsonResult.ok();
    }
}
