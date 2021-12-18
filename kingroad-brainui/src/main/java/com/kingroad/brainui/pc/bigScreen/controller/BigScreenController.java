package com.kingroad.brainui.pc.bigScreen.controller;

import com.kingroad.brainui.pc.bigScreen.dto.*;
import com.kingroad.brainui.resultutils.JsonResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/12/15 09:15
 */
@Slf4j
@Api(tags = "大屏首页")
@RestController
@RequestMapping("bigScreen")
public class BigScreenController {

    @GetMapping("/getHighwayAssets")
    @ApiOperation("公路资产")
    public JsonResult<HighwayAssetsDto> getHighwayAssets() {
        HighwayAssetsDto result = new HighwayAssetsDto("5292","6234","84.9","4667","177","96","288");

        return JsonResult.ok(result);
    }

    @GetMapping("/getPersonnelOnDuty")
    @ApiOperation("值班人员")
    public JsonResult<List<PersonnelDto>> getPersonnelOnDuty() {
        List<PersonnelDto> list = new ArrayList<>();
        list.add(new PersonnelDto("1","刘朝东","游科春","孔秋珍","1"));
        list.add(new PersonnelDto("2","周洪达","","邓丽","2"));
        return JsonResult.ok(list);
    }

    @GetMapping("/getYdToday")
    @ApiOperation("当日拥堵")
    public JsonResult<YdDto> getYdToday() {
        YdDto result = new YdDto("2872","12.3","20","10.8");
        return JsonResult.ok(result);
    }
}
