package com.kingroad.brainui.pc.newEnergy.controller;

import com.kingroad.brainui.pc.newEnergy.dto.*;
import com.kingroad.brainui.pc.newEnergy.service.INewEnergyService;
import com.kingroad.brainui.resultutils.JsonResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * NewEnergyController Description
 *
 * @author xlb
 * @date 2023-03-06 09:10
 */
@Api(tags = "新能源控制器")
@RestController
@RequestMapping("newEnergy")
public class NewEnergyController {

    @Resource
    INewEnergyService newEnergyService;

    @GetMapping("/flowTrend")
    @ApiOperation("流量走势")
    public JsonResult<FlowTrendDto> getFlowTrend(@Validated QueryEnergyFlowDto queryDto){
        FlowTrendDto result = newEnergyService.getFlowTrend(queryDto);
        return JsonResult.ok(result);
    }

    @GetMapping("/annualComparison")
    @ApiOperation("年度对比")
    public JsonResult<AnnualComparisonDto> getAnnualComparison(){
        AnnualComparisonDto annualComparisonDto = newEnergyService.getAnnualComparison();
        return JsonResult.ok(annualComparisonDto);
    }

    @GetMapping("/regionalRanking")
    @ApiOperation("区域排名")
    public JsonResult<List<RegionalRankingDto>> getRegionalRanking(@Validated QueryEnergyRankDto queryDto){
        List<RegionalRankingDto> rtnList = newEnergyService.getRegionalRanking(queryDto);
        return JsonResult.ok(rtnList);
    }
}
