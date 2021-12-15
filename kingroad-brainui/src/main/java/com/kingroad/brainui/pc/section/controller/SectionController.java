package com.kingroad.brainui.pc.section.controller;

import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.pc.section.dto.*;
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
@Api(tags = "路段信息")
@RestController
@RequestMapping("pc/section")
public class SectionController {
    @Autowired
    private CacheUtil cache;

    @GetMapping("/todayFlowList")
    @ApiOperation("列表_当日流量")
    public JsonResult<SectionDto> todayFlowList() {
        SectionDto result = new SectionDto();
        return JsonResult.ok(result);
    }
}
