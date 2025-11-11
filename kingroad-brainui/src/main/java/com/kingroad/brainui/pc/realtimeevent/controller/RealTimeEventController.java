package com.kingroad.brainui.pc.realtimeevent.controller;

import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.enums.DirectionEnum;
import com.kingroad.brainui.pc.realtimeevent.service.RealTimeEventService;
import com.kingroad.brainui.resultutils.JsonResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.math.BigDecimal;

/**
 * @author zzj
 * @date 2023/9/14 10:53
 **/
@Slf4j
@Api(tags = "实时事件")
@RestController
@RequestMapping("/pc/realTimeEvent")
public class RealTimeEventController {

    @Resource
    private RealTimeEventService realTimeEventService;

    @GetMapping("/findAll")
    @ApiOperation("实时事件信息")
    public JsonResult<JSONObject> getRealTimeEvent() {
        return JsonResult.ok(realTimeEventService.getRealTimeEvent());
    }

    @GetMapping("/findAllByMp")
    @ApiOperation("实时事件信息从中台获取")
    public JsonResult<JSONObject> getRealTimeEventByMp() {
        return JsonResult.ok(realTimeEventService.getRealTimeEventByMp());
    }

    @GetMapping("/getDetail")
    @ApiOperation("获取事件信息详情")
    public JsonResult<JSONObject> getRealTimeEventDetail(@ApiParam(name = "id", value = "事件id", required = true) @RequestParam("id") String id) {
        JSONObject result = realTimeEventService.getRealTimeEventDetail(id);
        return JsonResult.ok(result);
    }

    @GetMapping("/getDetailByMp")
    @ApiOperation("获取事件信息详情")
    public JsonResult<JSONObject> getRealTimeEventDetailByMp(@ApiParam(name = "id", value = "事件id", required = true) @RequestParam("id") String id) {
        JSONObject result = realTimeEventService.getRealTimeEventDetailByMp(id);
        return JsonResult.ok(result);
    }

    @GetMapping("/getWeaDetail")
    @ApiOperation("气象点详情")
    public JsonResult<JSONObject> getWeaDetail(@ApiParam(name = "id", value = "事件id", required = true) @RequestParam("id") String id) {
        JSONObject result = realTimeEventService.getWeatherDetail(id);
        return JsonResult.ok(result);
    }

    @GetMapping("/getWeaChart")
    @ApiOperation("气象点图表详情")
    public JsonResult<JSONObject> getWeaChart(@ApiParam(name = "id", value = "事件id", required = true) @RequestParam("id") String id) {
        JSONObject result = realTimeEventService.getWeatherChartDetail(id);
        return JsonResult.ok(result);
    }

    @GetMapping("/getAccidentVideo")
    @ApiOperation("获取事故相关监控")
    public JsonResult<JSONObject> getAccidentVideo() {
        return JsonResult.ok(realTimeEventService.getAccidentVideo());
    }

    @GetMapping("/getPileLocationEvent")
    public JsonResult<JSONObject> getPileLocationEvent(String roadCode, String pile, @RequestParam(required = false) String direction,
                                                       @RequestParam(required = false) String type, @RequestParam(required = false)String distance) {
        BigDecimal disBig = new BigDecimal(10);
        BigDecimal longitude = BigDecimal.ZERO;
        BigDecimal latitude = BigDecimal.ZERO;

        try {
            DirectionEnum directionEnum = DirectionEnum.getEnumByValue(direction);
            if(directionEnum == null)
            {
                directionEnum = DirectionEnum.UP;
            }
            JSONObject lonLat = realTimeEventService.getPileToLonLat(roadCode,
                    pile.replace("K", "").replaceAll(" ", ".").replace("+", "."),
                    directionEnum.getCode());
            longitude = new BigDecimal(lonLat.getString("longitude"));
            latitude = new BigDecimal(lonLat.getString("latitude"));

            if(StrUtil.isNotBlank(distance))
            {
                disBig = new BigDecimal(distance);
            }
        } catch (Exception e) {
            log.error("获取桩点经纬度失败", e);
        }

        if(longitude.compareTo(BigDecimal.ZERO) != 0)
        {
            JSONObject locationEvent = realTimeEventService.getLocationEvent(latitude, longitude, disBig, type);
            return JsonResult.ok(locationEvent);
        }

        return JsonResult.ok();
    }
}
