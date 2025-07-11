package com.kingroad.brainui.pc.bridge.controller;

import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.pc.bridge.dto.*;
import com.kingroad.brainui.pc.bridge.service.IBridgeService;
import com.kingroad.brainui.pc.cacheentity.basics.CacheWeighPoint;
import com.kingroad.brainui.resultutils.JsonResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * WeighController Description
 *
 * @author 59986
 * @date 2022-08-29 10:20
 */
@Slf4j
@Api(tags = "桥梁称重控制器")
@RestController
@RequestMapping("pc/bridge/weigh")
public class WeighController {

    @Resource
    IBridgeService iBridgeService;

    @GetMapping("/getTrafficFlow")
    @ApiOperation("车流量汇总")
    public JsonResult<CacheWeighTrafficFlow> getTrafficFlow(String bridgeCode){
        CacheWeighTrafficFlow trafficFlow = iBridgeService.getTrafficFlow(bridgeCode);
        return JsonResult.ok(trafficFlow);
    }

    @GetMapping("/getDataRatio")
    @ApiOperation("称重数据占比")
    public JsonResult<CacheWeighDataRatio> getDataRatio(String bridgeCode){
        CacheWeighDataRatio dataRatio = iBridgeService.getDataRatio(bridgeCode);
        return JsonResult.ok(dataRatio);
    }

    @GetMapping("/getDataList")
    @ApiOperation("称重数据列表")
    public JsonResult<?> getDataList(String bridgeCode, @RequestParam(required = false) String type){
        if(null != type) {
            bridgeCode = bridgeCode.replace("寻龙省界", "寻龙高速赣粤界");
            JSONObject dataList = iBridgeService.getDataList(bridgeCode, type);
            return JsonResult.ok(dataList);
        }else
        {
            return JsonResult.ok(iBridgeService.getDataList(bridgeCode));
        }
    }

    @GetMapping("/getRealtimeMonitoring")
    @ApiOperation("超重车辆")
    public JsonResult<List<RealtimeMonitoringDto>> getRealtimeMonitoring(){
        List<RealtimeMonitoringDto> rtnList = iBridgeService.getRealtimeMonitoringNew();
        return JsonResult.ok(rtnList);
    }

    @GetMapping("/getWeigh")
    @ApiOperation("称重检测")
    public JsonResult<WeighDto> getWeigh(){
        WeighDto weighDto = iBridgeService.getWeigh();
        return JsonResult.ok(weighDto);
    }

    @GetMapping("/getBridgeCount")
    @ApiOperation("桥梁基础信息统计")
    public JsonResult<BridgeCount> getBridgeCount(){
        BridgeCount result = iBridgeService.getBridgeCount();
        return JsonResult.ok(result);
    }

    @Deprecated
    @GetMapping("/getBridgeTechnical")
    @ApiOperation("桥梁近两次技术状况信息（已废弃）")
    public JsonResult<CacheBridgeTechnical> getBridgeTechnical(){
        CacheBridgeTechnical result = iBridgeService.getBridgeTechnical();
        return JsonResult.ok(result);
    }

    @GetMapping("/getWeighPointList")
    @ApiOperation("称重检测列表")
    public JsonResult<List<CacheWeighPoint>> getWeighPointList(){
        List<CacheWeighPoint> rtnList = iBridgeService.getWeighPointList();
        return JsonResult.ok(rtnList);
    }

//    @GetMapping("/getOverWeighFlow")
//    @ApiOperation("超重车辆")
    public JsonResult<List<RealtimeMonitoringDto>> getOverWeighFlow(){
        List<RealtimeMonitoringDto> rtnList = iBridgeService.getRealtimeMonitoringNew();
        return JsonResult.ok(rtnList);
    }
}
