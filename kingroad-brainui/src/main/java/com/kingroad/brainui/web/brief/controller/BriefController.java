package com.kingroad.brainui.web.brief.controller;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.web.brief.dto.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/10/27 11:27
 */
@Slf4j
@Api(tags = "昨日简介")
@RestController
@RequestMapping("lastDayBrief")
public class BriefController {
    @Autowired
    private CacheUtil cache;

    static final String BULLETIN = "bulletin";
    static final String SECTIONFLOWLIST = "sectionFlowList";
    static final String BOUNDARYFLOWLIST = "boundaryFlowList";
    static final String TOLLFLOWLIST = "tollFlowList";
    static final String SERVICEFLOWLIST = "serviceFlowList";


    @GetMapping("/carFlow")
    @ApiOperation("昨日简介_车流量")
    public JsonResult<BriefCarDto> carFlow() {
        BriefCarDto result = new BriefCarDto();
        JSONObject bulletin = cache.getJsonByHashCache(ElectromechanicalConstant.CACHE_FLOW_BULLETIN,BULLETIN);
        if (bulletin != null && !bulletin.isEmpty()){
            result.setBulletin(bulletin.toJavaObject(Bulletin.class));
        }
        JSONArray sectionFlowList = cache.getJsonArrByHashCache(ElectromechanicalConstant.CACHE_FLOW_BULLETIN,SECTIONFLOWLIST);
        if (sectionFlowList != null && !sectionFlowList.isEmpty()){
            result.setSectionFlowList(sectionFlowList.toJavaList(FlowListSection.class));
        }
        JSONArray boundaryFlowList = cache.getJsonArrByHashCache(ElectromechanicalConstant.CACHE_FLOW_BULLETIN,BOUNDARYFLOWLIST);
        if (boundaryFlowList != null && !boundaryFlowList.isEmpty()){
            result.setBoundaryFlowList(boundaryFlowList.toJavaList(FlowListBoundary.class));
        }
        JSONArray tollFlowList = cache.getJsonArrByHashCache(ElectromechanicalConstant.CACHE_FLOW_BULLETIN,TOLLFLOWLIST);
        if (tollFlowList != null && !tollFlowList.isEmpty()){
            result.setTollFlowList(tollFlowList.toJavaList(FlowListToll.class));
        }
        /*JSONArray serviceFlowList = cache.getJsonArrByHashCache(ElectromechanicalConstant.CACHE_FLOW_BULLETIN,SERVICEFLOWLIST);
        if (serviceFlowList != null && !serviceFlowList.isEmpty()){
            result.setServiceFlowList(serviceFlowList.toJavaList(FlowListService.class));
        }*/
        result.setServiceFlowList(new ArrayList<>());
        /*实得通行费路段排名*/
        List<FeeListService> feeListServiceList = new ArrayList<>();
        JSONObject json = cache.getJsonByHash(ElectromechanicalConstant.SECTION_FEE_REAL_RANK_CACHE);
        for (String key:json.keySet()) {
            FeeListService feeListService = json.getJSONObject(key).toJavaObject(FeeListService.class);
            feeListService.setFeelReal(new BigDecimal(feeListService.getFeelReal()).divide(new BigDecimal(10000),2,BigDecimal.ROUND_HALF_UP).toString());
            feeListServiceList.add(feeListService);
        }
        List<FeeListService> collect = feeListServiceList.stream().sorted(Comparator.comparing(x -> Integer.valueOf(x.getRank()))).filter(x -> Integer.valueOf(x.getRank())<=5).collect(Collectors.toList());
        result.setSectionFeeList(collect);
        return JsonResult.ok(result);
    }
}
