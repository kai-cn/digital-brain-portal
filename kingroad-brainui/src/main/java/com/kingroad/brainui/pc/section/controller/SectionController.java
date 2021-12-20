package com.kingroad.brainui.pc.section.controller;

import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.pc.cacheEntity.section.BoundaryCityFlowRankCache;
import com.kingroad.brainui.pc.cacheEntity.section.SectionTodayFlowCache;
import com.kingroad.brainui.pc.cacheEntity.section.inside.BoundaryCityInsideDto;
import com.kingroad.brainui.pc.section.dto.*;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/12/15 09:15
 */
@Slf4j
@Api(tags = "路段信息")
@RestController
@RequestMapping("pc/section")
public class SectionController {
    @Autowired
    private CacheUtil cache;

    @GetMapping("/infoList")
    @ApiOperation("路段_当日流量（画点数据未定）")
    public JsonResult<SectionResultDto> infoList(@Validated SectionTypeDto dto) {
        SectionResultDto result;
        String type = dto.getType();
        switch (type) {
            case "1":// 当日流量
                result = todayFlowList();
                break;
            case "2":// 当日事故
                result = todayAccidentList();
                break;
            case "3":// 昨日收费
                result = yesterdayFeesList();
                break;
            default:// 当日流量
                result = todayFlowList();
        }
        return JsonResult.ok(result);
    }

    public SectionResultDto todayFlowList() {
        SectionResultDto result = new SectionResultDto();

        Map<String, SectionTodayFlowCache> cacheToMap = RedisCacheConvertUtils.getCacheToMap(SectionTodayFlowCache.class);

        /*JSONObject todayFlowCache = cache.getJsonByHash(ElectromechanicalConstantPC.SECTION_TODAY_FLOW_CACHE);
        if (todayFlowCache== null || todayFlowCache.isEmpty()){
            SectionInfoDto sectionDto = new SectionInfoDto();
            List<SectionInfoDto> list = new ArrayList<>();
            list.add(sectionDto);
            result.setSectionInfoList(list);
            return JsonResult.ok(result);
        }else {
            List<SectionInfoDto> list = new ArrayList<>();
            JSONObject sectionCache = cache.getJsonByHash(ElectromechanicalConstantPC.SECTION_CACHE);
            for (String flowKey:todayFlowCache.keySet()) {
                SectionInfoDto flow = todayFlowCache.getJSONObject(flowKey).toJavaObject(SectionInfoDto.class);
                for (String key:sectionCache.keySet()) {
                    if (flowKey.equals(key)){
                        SectionInfoDto section = todayFlowCache.getJSONObject(key).toJavaObject(SectionInfoDto.class);
                        section.setNum(flow.getNum());
                        section.setRank(flow.getRank());
                        section.setUpdateTime(flow.getUpdateTime());
                        list.add(section);
                    }
                }
            }
            result.setSectionInfoList(list);
            result.setUpdateTime(list.get(0).getUpdateTime());
        }*/

        SectionInfoDto a1 = new SectionInfoDto("200R50046360791002","金抚","030000006","抚吉高速","8888","1","12:00");
        SectionInfoDto a2= new SectionInfoDto("200R50046360791003","金抚1","030000007","抚吉高速1","7777","2","12:00");
        SectionInfoDto a3 = new SectionInfoDto("200R50046360791004","金抚2","030000008","抚吉高速2","6666","3","12:00");

        List<SectionInfoDto> sectionInfoDtoList = new ArrayList<>();
        sectionInfoDtoList.add(a1);
        sectionInfoDtoList.add(a2);
        sectionInfoDtoList.add(a3);
        result.setSectionInfoList(sectionInfoDtoList);
        result.setUpdateTime(sectionInfoDtoList.get(0).getUpdateTime());
        return result;
    }

    public SectionResultDto todayAccidentList() {
        SectionResultDto result = new SectionResultDto();

        /*JSONObject todayFlowCache = cache.getJsonByHash(ElectromechanicalConstantPC.SECTION_TODAY_ACCIDENT_CACHE);
        if (todayFlowCache== null || todayFlowCache.isEmpty()){
            SectionInfoDto sectionDto = new SectionInfoDto();
            List<SectionInfoDto> list = new ArrayList<>();
            list.add(sectionDto);
            result.setSectionInfoList(list);
            return JsonResult.ok(result);
        }else {
            List<SectionInfoDto> list = new ArrayList<>();
            JSONObject sectionCache = cache.getJsonByHash(ElectromechanicalConstantPC.SECTION_CACHE);
            for (String flowKey:todayFlowCache.keySet()) {
                SectionInfoDto flow = todayFlowCache.getJSONObject(flowKey).toJavaObject(SectionInfoDto.class);
                for (String key:sectionCache.keySet()) {
                    if (flowKey.equals(key)){
                        SectionInfoDto section = todayFlowCache.getJSONObject(key).toJavaObject(SectionInfoDto.class);
                        section.setNum(flow.getNum());
                        section.setRank(flow.getRank());
                        section.setUpdateTime(flow.getUpdateTime());
                        list.add(section);
                    }
                }
            }
            result.setSectionInfoList(list);
            result.setUpdateTime(list.get(0).getUpdateTime());
        }*/

        SectionInfoDto a1 = new SectionInfoDto("200R50046360791002","金抚","030000006","抚吉高速","30","1","12:00");
        SectionInfoDto a2= new SectionInfoDto("200R50046360791003","金抚1","030000007","抚吉高速1","20","2","12:00");
        SectionInfoDto a3 = new SectionInfoDto("200R50046360791004","金抚2","030000008","抚吉高速2","10","3","12:00");

        List<SectionInfoDto> sectionInfoDtoList = new ArrayList<>();
        sectionInfoDtoList.add(a1);
        sectionInfoDtoList.add(a2);
        sectionInfoDtoList.add(a3);
        result.setSectionInfoList(sectionInfoDtoList);
        result.setUpdateTime(sectionInfoDtoList.get(0).getUpdateTime());
        return result;
    }

    public SectionResultDto yesterdayFeesList() {
        SectionResultDto result = new SectionResultDto();

        /*JSONObject todayFlowCache = cache.getJsonByHash(ElectromechanicalConstantPC.SECTION_YESTERDAY_FEES_CACHE);
        if (todayFlowCache== null || todayFlowCache.isEmpty()){
            SectionInfoDto sectionDto = new SectionInfoDto();
            List<SectionInfoDto> list = new ArrayList<>();
            list.add(sectionDto);
            result.setSectionInfoList(list);
            return JsonResult.ok(result);
        }else {
            List<SectionInfoDto> list = new ArrayList<>();
            JSONObject sectionCache = cache.getJsonByHash(ElectromechanicalConstantPC.SECTION_CACHE);
            for (String flowKey:todayFlowCache.keySet()) {
                SectionInfoDto flow = todayFlowCache.getJSONObject(flowKey).toJavaObject(SectionInfoDto.class);
                for (String key:sectionCache.keySet()) {
                    if (flowKey.equals(key)){
                        SectionInfoDto section = todayFlowCache.getJSONObject(key).toJavaObject(SectionInfoDto.class);
                        section.setNum(flow.getNum());
                        section.setRank(flow.getRank());
                        list.add(section);
                    }
                }
            }
            result.setSectionInfoList(list);
        }*/

        SectionInfoDto a1 = new SectionInfoDto("200R50046360791002","金抚","030000006","抚吉高速","99999","1","");
        SectionInfoDto a2= new SectionInfoDto("200R50046360791003","金抚1","030000007","抚吉高速1","88888","2","");
        SectionInfoDto a3 = new SectionInfoDto("200R50046360791004","金抚2","030000008","抚吉高速2","77777","3","");

        List<SectionInfoDto> sectionInfoDtoList = new ArrayList<>();
        sectionInfoDtoList.add(a1);
        sectionInfoDtoList.add(a2);
        sectionInfoDtoList.add(a3);
        result.setSectionInfoList(sectionInfoDtoList);
        return result;
    }

    @GetMapping("/rightBoard")
    @ApiOperation("路段_右侧板块/大屏左-省界地市")
    public JsonResult<SectionRightDto> rightBoard() {
        /*SectionRightDto result = new SectionRightDto();
        JSONObject firstCache = cache.getJsonByHash(ElectromechanicalConstantPC.SECTION_YESTERDAY_FIRST_CACHE);
        if (firstCache == null || firstCache.isEmpty()){
            result.setFlow(new SectionFirstDto());
            result.setFee(new SectionFirstDto());
            result.setAccident(new SectionFirstDto());
        }else {
            SectionFirstDto flow = firstCache.getJSONObject("flow").toJavaObject(SectionFirstDto.class);
            SectionFirstDto fees = firstCache.getJSONObject("fees").toJavaObject(SectionFirstDto.class);
            SectionFirstDto accident = firstCache.getJSONObject("accident").toJavaObject(SectionFirstDto.class);
            result.setFlow(flow);
            result.setFee(fees);
            result.setAccident(accident);
        }

        JSONObject topFlowCache = cache.getJsonByHash(ElectromechanicalConstantPC.TOP_FLOW_CACHE);
        if (topFlowCache == null || topFlowCache.isEmpty()){
            List<SectionTopFlowDto> boundaryFlowList = new ArrayList<>();
            boundaryFlowList.add(new SectionTopFlowDto());
            List<SectionTopFlowDto> cityFlowList = new ArrayList<>();
            cityFlowList.add(new SectionTopFlowDto());
            result.setBoundaryFlowList(boundaryFlowList);
            result.setCityFlowList(cityFlowList);
        }else {
            List<SectionTopFlowDto> boundaryFlowList = topFlowCache.getJSONArray("boundaryFlowList").toJavaList(SectionTopFlowDto.class);
            List<SectionTopFlowDto> cityFlowList = topFlowCache.getJSONArray("cityFlowList").toJavaList(SectionTopFlowDto.class);
            result.setBoundaryFlowList(boundaryFlowList);
            result.setCityFlowList(cityFlowList);
        }*/

        SectionFirstDto flow = new SectionFirstDto("99999","9999","200R50046360791000","金抚");
        SectionFirstDto fees = new SectionFirstDto("88888","8888","200R50046360791001","金抚1");
        SectionFirstDto accident = new SectionFirstDto("77777","8888","200R50046360791002","金抚2");
        List<SectionTopFlowDto> boundaryFlowList = new ArrayList<>();
        SectionTopFlowDto a0 = new SectionTopFlowDto("赣-浙省界","27777","13333","14444","1");
        SectionTopFlowDto a1 = new SectionTopFlowDto("赣-皖省界","26666","12222","14444","2");
        SectionTopFlowDto a2 = new SectionTopFlowDto("赣-鄂省界","25555","12222","13333","3");
        SectionTopFlowDto a3 = new SectionTopFlowDto("赣-湘省界","24444","11111","13333","4");
        SectionTopFlowDto a4 = new SectionTopFlowDto("赣-粤省界","23333","11111","12222","5");
        SectionTopFlowDto a5 = new SectionTopFlowDto("赣-闽省界","22222","11111","11111","6");
        boundaryFlowList.add(a0);boundaryFlowList.add(a1);boundaryFlowList.add(a2);
        boundaryFlowList.add(a3);boundaryFlowList.add(a4);boundaryFlowList.add(a5);

        List<SectionTopFlowDto> cityFlowList = new ArrayList<>();
        SectionTopFlowDto b0 = new SectionTopFlowDto("南昌","27777","13333","14444","1");
        SectionTopFlowDto b1 = new SectionTopFlowDto("九江","26666","12222","14444","2");
        SectionTopFlowDto b2 = new SectionTopFlowDto("上饶","25555","12222","13333","3");
        SectionTopFlowDto b3 = new SectionTopFlowDto("抚州","24444","11111","13333","4");
        SectionTopFlowDto b4 = new SectionTopFlowDto("宜春","23333","11111","12222","5");
        SectionTopFlowDto b5 = new SectionTopFlowDto("吉安","22222","11111","11111","6");
        SectionTopFlowDto b6 = new SectionTopFlowDto("赣州","22222","11111","11111","7");
        SectionTopFlowDto b7 = new SectionTopFlowDto("景德镇","22222","11111","11111","8");
        SectionTopFlowDto b8 = new SectionTopFlowDto("萍乡","22222","11111","11111","9");
        SectionTopFlowDto b9 = new SectionTopFlowDto("新余","22222","11111","11111","10");
        SectionTopFlowDto b10 = new SectionTopFlowDto("鹰潭","22222","11111","11111","11");
        cityFlowList.add(b0);cityFlowList.add(b1);cityFlowList.add(b2);cityFlowList.add(b3);cityFlowList.add(b4);cityFlowList.add(b5);
        cityFlowList.add(b6);cityFlowList.add(b7);cityFlowList.add(b8);cityFlowList.add(b9);cityFlowList.add(b10);

        SectionRightDto result = new SectionRightDto();
        result.setFlow(flow);
        result.setFee(fees);
        result.setAccident(accident);
        result.setBoundaryFlowList(boundaryFlowList);
        result.setCityFlowList(cityFlowList);

        return JsonResult.ok(result);
    }
}
