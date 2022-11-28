package com.kingroad.brainui.phone.nearby.controller;

import cn.hutool.core.util.StrUtil;
import com.kingroad.brainui.phone.nearby.dto.BasePointSummaryDto;
import com.kingroad.brainui.phone.nearby.dto.QueryDistanceDto;
import com.kingroad.brainui.phone.nearby.service.INearbyService;
import com.kingroad.brainui.resultutils.JsonResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Api(tags = "移动端-附近功能")
@RestController
@RequestMapping("phone/nearby")
@Slf4j
public class NearbyController {

    @Autowired
    private INearbyService nearbyService;

    @GetMapping("search")
    @ApiOperation("搜索列表")
    public JsonResult<BasePointSummaryDto> searchByName(String longitude, String latitude){
        if(StrUtil.isEmpty(longitude) || StrUtil.isEmpty(latitude)){
            return JsonResult.error("经纬度不能为空!");
        }
        BasePointSummaryDto result = nearbyService.searchAllPoints(longitude, latitude);
        return JsonResult.ok(result);
    }

    @GetMapping("selectListByDistance")
    @ApiOperation("按坐标、距离查询附近点列表")
    public JsonResult<BasePointSummaryDto> selectListByDistance(QueryDistanceDto queryDistanceDto){
        if(StrUtil.isEmpty(queryDistanceDto.getLongitude()) || StrUtil.isEmpty(queryDistanceDto.getLatitude()) || StrUtil.isEmpty(queryDistanceDto.getDistance())){
            return JsonResult.error("经纬度和距离不能为空!");
        }
        BasePointSummaryDto result = nearbyService.getBaseInfoDtosByLonlatAndDistance(queryDistanceDto);
        return JsonResult.ok(result);
    }

}
