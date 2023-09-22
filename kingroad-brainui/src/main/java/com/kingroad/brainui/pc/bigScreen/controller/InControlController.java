package com.kingroad.brainui.pc.bigScreen.controller;

import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.tool.cache.util.RedisUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * InControlController Description
 * 内控云
 * @author Alec
 * @date 2023-09-21 9:17
 */
@Slf4j
@Api(tags = "大屏内控云")
@RestController
@RequestMapping("bigScreen/inControl")
public class InControlController {

    @Resource
    private RedisUtil redisUtil;

    @Resource
    private PermissionService permissionService;

    @GetMapping("/lFir")
    @ApiOperation("左第一行")
    public JsonResult<?> getLeftFir()
    {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();
        return JsonResult.ok(null);
    }

    /**
     * 左第二行
     * @return json
     */
    @GetMapping("/lSec")
    @ApiOperation("左第二行")
    public JsonResult<?> getLeftSec()
    {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();
        Map<String, Object> ageMap = redisUtil.hmget("CACHE_INCONTROL_AGE_RATIO_" + orgCode);
        Map<String, Object> eduMap = redisUtil.hmget("CACHE_INCONTROL_EDU_CLASS_" + orgCode);
        Map<String, Object> titleMap = redisUtil.hmget("CACHE_INCONTROL_TITLE_RATIO_" + orgCode);

        Map<String, Object> rtn = new LinkedHashMap<>();
        rtn.put("age", ageMap);
        rtn.put("edu", eduMap.values());
        rtn.put("title", titleMap);
        return JsonResult.ok(rtn);
    }

    @GetMapping("/lThi")
    @ApiOperation("左第三行")
    public JsonResult<?> getLeftThi()
    {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();
        Map<String, Object> base = redisUtil.hmget("CACHE_INCONTROL_TALENT_BASE_" + orgCode);
        Map<String, Object> pool = redisUtil.hmget("CACHE_INCONTROL_TALENT_POOL_" + orgCode);

        Map<String, Object> rtn = new LinkedHashMap<>();
        rtn.put("base", base.values());
        rtn.put("pool", pool.values());
        return JsonResult.ok(rtn);
    }

    @GetMapping("/middle")
    @ApiOperation("中间")
    public JsonResult<?> getMiddle()
    {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();
        Map<String, Object> rtn = redisUtil.hmget("CACHE_INCONTROL_COMPANY_INFO_" + orgCode);

        return JsonResult.ok(rtn.values());
    }

    @GetMapping("/rFir")
    @ApiOperation("右第一行")
    public JsonResult<?> getRightFir()
    {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();
        return JsonResult.ok(null);
    }

    @GetMapping("/rSec")
    @ApiOperation("右第二行")
    public JsonResult<?> getRightSec() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();
        List<Object> rtn = redisUtil.lGet("CACHE_INCONTROL_ANNUAL_BUDGET_" + orgCode, 0, -1);
        return JsonResult.ok(rtn);
    }

    @GetMapping("/rThi")
    @ApiOperation("右第三行")
    public JsonResult<?> getRightThi() {
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgCode = permissionInfo.getOrgCode();
        List<Object> rtn = redisUtil.lGet("CACHE_INCONTROL_ANNUAL_REVENUE_" + orgCode, 0, -1);
        return JsonResult.ok(rtn);
    }
}
