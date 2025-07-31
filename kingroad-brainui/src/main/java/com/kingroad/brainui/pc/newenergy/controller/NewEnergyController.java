package com.kingroad.brainui.pc.newenergy.controller;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.support.ExcelTypeEnum;
import com.alibaba.fastjson.JSON;
import com.kingroad.brainui.pc.newenergy.dto.*;
import com.kingroad.brainui.pc.newenergy.service.INewEnergyService;
import com.kingroad.brainui.pc.tollAge.excel.Custemhandler;
import com.kingroad.brainui.resultutils.JsonResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/**
 * NewEnergyController Description
 *
 * @author xlb
 * @date 2023-03-06 09:10
 */
@Slf4j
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

    @GetMapping("/exportRegionalRanking")
    public void exportOdFlowDetail(QueryEnergyRankDto queryDto, HttpServletResponse response)
    {
        List<RegionalRankingDto> list = newEnergyService.getRegionalRanking(queryDto);
        List<List<String>> expList = new ArrayList<>();
        List<List<String>> odHead = getOdHead(queryDto.getType());
        String odTitle = getOdTitle(queryDto.getType());
        if(CollectionUtil.isNotEmpty(list)) {
            AtomicInteger i = new AtomicInteger(1);
            expList = list.stream().map(item -> {
                List<String> rtn = new ArrayList<>();
                rtn.add(i.get() + "");
                i.incrementAndGet();

                rtn.add(item.getCrossName());
                if("1".equals(queryDto.getType())) {
                    rtn.add(item.getFractureFace());
                }
                rtn.add(item.getOrgName());
                rtn.add(item.getFlow());
                rtn.add(queryDto.getTime());
                return rtn;
            }).collect(Collectors.toList());
        }
        try {
            response.setCharacterEncoding("UTF-8");
            response.setHeader("content-Type", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(odTitle + ExcelTypeEnum.XLSX.getValue(), "UTF-8"));
            EasyExcel.write(response.getOutputStream())
                    .sheet(odTitle)
                    .head(odHead)
                    .registerWriteHandler(new Custemhandler())
                    .doWrite(expList);
        } catch (Exception e) {
            response.resetBuffer();
            response.setContentType("application/json");
            response.setCharacterEncoding("utf-8");
            Map<String, String> map = new HashMap<>(2);
            map.put("status", "failure");
            map.put("message", "下载文件失败" + e.getMessage());
            try {
                response.getWriter().println(JSON.toJSONString(map));
            } catch (IOException e1) {
                log.error("导出文件失败", e1);
            }
        }
    }

    private String getOdTitle(String type) {
        if("1".equals(type))
        {
            return "路段新能源车流量";
        }
        else if("2".equals(type))
        {
            return "收费站新能源车流量";
        }
        else if("3".equals(type))
        {
            return "服务区新能源车流量";
        }
        return "";
    }

    private List<List<String>> getOdHead(String type) {
        List<List<String>> list = new ArrayList<>();

        List<String> head0 = new ArrayList<>();
        head0.add("排名");

        List<String> head1 = new ArrayList<>();
        if("1".equals(type))
        {
            head1.add("路段");
        }
        else if("2".equals(type))
        {
            head1.add("收费站");
        }
        else if("3".equals(type))
        {
            head1.add("服务区");
        }

        List<String> head2 = new ArrayList<>();
        head2.add("断面");

        List<String> head3 = new ArrayList<>();
        head3.add("管理中心");

        List<String> head4 = new ArrayList<>();
        head4.add("新能源车流量");

        List<String> head5 = new ArrayList<>();
        head5.add("月份");

        list.add(head0);
        list.add(head1);
        if("1".equals(type)) {
            list.add(head2);
        }
        list.add(head3);
        list.add(head4);
        list.add(head5);

        return list;
    }
}
