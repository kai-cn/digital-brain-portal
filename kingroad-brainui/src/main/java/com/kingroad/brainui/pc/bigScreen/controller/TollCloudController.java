package com.kingroad.brainui.pc.bigScreen.controller;

import com.kingroad.brainui.pc.bigScreen.dto.*;
import com.kingroad.brainui.pc.bigScreen.service.TollCloudService;
import com.kingroad.brainui.resultutils.JsonResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Api(tags = "大屏收费云")
@RestController
@RequestMapping("bigScreen/toll")
public class TollCloudController {

    @Autowired
    private TollCloudService tollCloudService;

    @ApiOperation("收费概况")
    @GetMapping("/feeProfile")
    public JsonResult<FeeProfileDto> getFeeProfile(){
        return JsonResult.ok(tollCloudService.getFeeProfile());
    }

    @ApiOperation("收费排名")
    @GetMapping("/chargeRanking")
    public JsonResult<ChargeRankingDto> getChargeRanking(){
        return JsonResult.ok(tollCloudService.getChargeRanking());
    }

    @ApiOperation("单车道流量排名")
    @GetMapping("/laneFlowRanking")
    public JsonResult<List<LaneFlowRankDto>> getLaneFlowRanking(){
        return JsonResult.ok(tollCloudService.getLaneFlowRanking());
    }

    @ApiOperation("收费客货比")
    @GetMapping("/carTruckFeeRatio")
    public JsonResult<CarTruckFeeRatioDto> getCarTruckFeeRatio(){
        //todo::新缓存待开发
        return JsonResult.ok();
    }

    @ApiOperation("地图左上车流及收费")
    @GetMapping("/topLeftFlowAndFee")
    public JsonResult<FlowAndFeeDto> getTopLeftFlowAndFee(){
        return JsonResult.ok(tollCloudService.getFlowAndFee());
    }
}
