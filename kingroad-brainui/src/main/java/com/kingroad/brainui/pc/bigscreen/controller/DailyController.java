package com.kingroad.brainui.pc.bigscreen.controller;

import cn.hutool.core.date.DateUtil;
import com.kingroad.brainui.pc.bigscreen.service.IDailyService;
import com.kingroad.brainui.resultutils.JsonResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * DailyController Description
 *
 * @author Alec
 * @date 2024-01-23 14:53
 */
@Api(tags = "日报")
@RestController
@RequestMapping("daily")
@Slf4j
public class DailyController {

    @Resource
    private IDailyService dailyService;


    @ApiOperation("日报文件下载")
    @GetMapping("/download")
    public void download(HttpServletRequest request, HttpServletResponse response, @RequestParam String date) {
        dailyService.download(request, response, date);
    }

    @GetMapping("/getDailyInfo")
    @ApiOperation("日报查询")
    public JsonResult<?> getDailyInfo(String dateStr) {
        try{
            DateUtil.parseDate(dateStr);
        }catch (Exception e)
        {
            return JsonResult.error("日期格式错误！");
        }
        return JsonResult.ok(dailyService.getDailyInfo(dateStr));
    }
}
