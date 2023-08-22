package com.kingroad.brainui.pc.bigScreen.controller;

import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.pc.bigScreen.dto.*;
import com.kingroad.brainui.pc.bigScreen.service.TollCloudService;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.resultutils.JsonResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Api(tags = "大屏收费云")
@RestController
@RequestMapping("bigScreen/toll")
public class TollCloudController {

    @Resource
    private TollCloudService tollCloudService;

    @Resource
    private PermissionService permissionService;

    @Resource
    private CacheUtil cache;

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
        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        // 收费客货比
        JSONObject bulletin = cache.getJsonByHashCache(ElectromechanicalConstant.CACHE_FLOW_BULLETIN + "_" + permissionInfo.getOrgCode(), "bulletin");
        CarTruckFeeRatioDto rtn = bulletin == null ? new CarTruckFeeRatioDto() : bulletin.toJavaObject(CarTruckFeeRatioDto.class);
        String totalFlow = rtn.getTotalFlow();
        String carFlowRatio = rtn.getCarFlowRatio();
        String truckFlowRatio = rtn.getTruckFlowRatio();
        if(StrUtil.isNotBlank(totalFlow) && NumberUtil.isNumber(totalFlow))
        {
            BigDecimal totalFlowNum = new BigDecimal(totalFlow);
            if(StrUtil.isNotBlank(carFlowRatio) && NumberUtil.isNumber(carFlowRatio))
            {
                BigDecimal carFlowRatioNum = new BigDecimal(carFlowRatio);
                BigDecimal carFlowNum = carFlowRatioNum.multiply(totalFlowNum).multiply(new BigDecimal("0.01")).multiply(new BigDecimal("0.0001")).setScale(2, RoundingMode.HALF_UP);
                rtn.setCarFlow(carFlowNum.toString());
            }
            if(StrUtil.isNotBlank(truckFlowRatio) && NumberUtil.isNumber(truckFlowRatio))
            {
                BigDecimal truckFlowRatioNum = new BigDecimal(truckFlowRatio);
                BigDecimal truckFlowNum = truckFlowRatioNum.multiply(totalFlowNum).multiply(new BigDecimal("0.01")).multiply(new BigDecimal("0.0001")).setScale(2, RoundingMode.HALF_UP);
                rtn.setTruckFlowNum(truckFlowNum.toString());
            }
        }
        return JsonResult.ok(rtn);
    }

    @ApiOperation("地图左上车流及收费")
    @GetMapping("/topLeftFlowAndFee")
    public JsonResult<FlowAndFeeDto> getTopLeftFlowAndFee(){
        return JsonResult.ok(tollCloudService.getFlowAndFee());
    }
}
