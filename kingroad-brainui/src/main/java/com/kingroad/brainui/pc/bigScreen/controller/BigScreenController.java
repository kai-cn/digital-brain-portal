package com.kingroad.brainui.pc.bigScreen.controller;

import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.pc.bigScreen.dto.*;
import com.kingroad.brainui.pc.cacheEntity.basics.CacheDutyInfo;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaPopupVehicleDto;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaRightBoardDto;
import com.kingroad.brainui.pc.servicearea.service.ServiceAreaBigScreenService;
import com.kingroad.brainui.pc.servicearea.service.ServiceAreaService;
import com.kingroad.brainui.pc.servicearea.service.ServiceAreaVehicleService;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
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
    @Autowired
    private ServiceAreaService service;

    @Autowired
    private ServiceAreaVehicleService serviceAreaVehicleService;

    @GetMapping("/getHighwayAssets")
    @ApiOperation("公路资产")
    public JsonResult<HighwayAssetsDto> getHighwayAssets() {
        HighwayAssetsDto result = new HighwayAssetsDto("5292","6234","84.9","4667","177","96","288");

        return JsonResult.ok(result);
    }

    @GetMapping("/getPersonnelOnDuty")
    @ApiOperation("值班人员")
    public JsonResult<List<PersonnelDto>> getPersonnelOnDuty() {
        CacheDutyInfo cache = RedisCacheConvertUtils.getCache(CacheDutyInfo.class);
        System.out.println(cache);
        List<PersonnelDto> list = new ArrayList<>();
        list.add(new PersonnelDto("1","刘朝东","游科春","孔秋珍","1"));
        list.add(new PersonnelDto("2","周洪达","","邓丽","2"));
        return JsonResult.ok(list);
    }

    @GetMapping("/getServiceOperate")
    @ApiOperation("右侧服务区运营")
    public JsonResult<ServiceAreaRightBoardDto> getServiceOperate() {
        ServiceAreaRightBoardDto serviceAreaRightBoardDto = service.rightBoard();
        return JsonResult.ok(serviceAreaRightBoardDto);
    }

    @GetMapping("/getBigScreenVehicle")
    @ApiOperation("左下两客一危")
    public JsonResult<ServiceAreaPopupVehicleDto> getBigScreenVehicle() {
        ServiceAreaPopupVehicleDto bigScreenVehicle = serviceAreaVehicleService.getBigScreenVehicle();
        return JsonResult.ok(bigScreenVehicle);
    }

}
