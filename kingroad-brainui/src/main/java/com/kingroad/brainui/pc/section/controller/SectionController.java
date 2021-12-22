package com.kingroad.brainui.pc.section.controller;

import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.pc.cacheEntity.basics.SectionCache;
import com.kingroad.brainui.pc.cacheEntity.section.*;
import com.kingroad.brainui.pc.cacheEntity.section.inside.BoundaryCityInsideDto;
import com.kingroad.brainui.pc.cacheEntity.section.inside.FirstInsideDto;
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
        /*List<SectionInfoDto> list = new ArrayList<>();
        Map<String, SectionCache> sectionMap = RedisCacheConvertUtils.getCacheToMap(SectionCache.class);
        Map<String, SectionTodayFlowCache> cacheToMap = RedisCacheConvertUtils.getCacheToMap(SectionTodayFlowCache.class);
        for (String key:cacheToMap.keySet()) {
            SectionInfoDto sectionInfoDto = new SectionInfoDto();
            SectionTodayFlowCache cacheDto = cacheToMap.get(key);
            sectionInfoDto.setNum(cacheDto.getNum());
            sectionInfoDto.setRank(cacheDto.getRank());
            sectionInfoDto.setUpdateTime(cacheDto.getUpdateTime());
            sectionInfoDto.setSectionCode(key);
            for (String sectionKey:sectionMap.keySet()) {
                if (key.equals(sectionKey)){
                    SectionCache sectionCache = sectionMap.get(sectionKey);
                    sectionInfoDto.setSectionName(sectionCache.getSectionName());
                    sectionInfoDto.setOrgCode(sectionCache.getOrgCode());
                    sectionInfoDto.setOrgName(sectionCache.getOrgName());
                }
            }
            list.add(sectionInfoDto);
        }
        result.setSectionInfoList(list);
        result.setUpdateTime(list.get(0).getUpdateTime());*/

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

        List<SectionInfoDto> list = new ArrayList<>();
        Map<String, SectionCache> sectionMap = RedisCacheConvertUtils.getCacheToMap(SectionCache.class);
        Map<String, SectionTodayAccidentCache> cacheToMap = RedisCacheConvertUtils.getCacheToMap(SectionTodayAccidentCache.class);
        for (String key:cacheToMap.keySet()) {
            SectionInfoDto sectionInfoDto = new SectionInfoDto();
            SectionTodayAccidentCache cacheDto = cacheToMap.get(key);
            sectionInfoDto.setNum(cacheDto.getNum());
            sectionInfoDto.setRank(cacheDto.getRank());
            sectionInfoDto.setUpdateTime(cacheDto.getUpdateTime());
            sectionInfoDto.setSectionCode(key);
            for (String sectionKey:sectionMap.keySet()) {
                if (key.equals(sectionKey)){
                    SectionCache sectionCache = sectionMap.get(sectionKey);
                    sectionInfoDto.setSectionName(sectionCache.getSectionName());
                    sectionInfoDto.setOrgCode(sectionCache.getOrgCode());
                    sectionInfoDto.setOrgName(sectionCache.getOrgName());
                }
            }
            list.add(sectionInfoDto);
        }
        result.setSectionInfoList(list);
        result.setUpdateTime(list.get(0).getUpdateTime());

        /*SectionInfoDto a1 = new SectionInfoDto("200R50046360791002","金抚","030000006","抚吉高速","30","1","12:00");
        SectionInfoDto a2= new SectionInfoDto("200R50046360791003","金抚1","030000007","抚吉高速1","20","2","12:00");
        SectionInfoDto a3 = new SectionInfoDto("200R50046360791004","金抚2","030000008","抚吉高速2","10","3","12:00");

        List<SectionInfoDto> sectionInfoDtoList = new ArrayList<>();
        sectionInfoDtoList.add(a1);
        sectionInfoDtoList.add(a2);
        sectionInfoDtoList.add(a3);
        result.setSectionInfoList(sectionInfoDtoList);
        result.setUpdateTime(sectionInfoDtoList.get(0).getUpdateTime());*/
        return result;
    }

    public SectionResultDto yesterdayFeesList() {
        SectionResultDto result = new SectionResultDto();

        List<SectionInfoDto> list = new ArrayList<>();
        Map<String, SectionCache> sectionMap = RedisCacheConvertUtils.getCacheToMap(SectionCache.class);
        Map<String, SectionYesterdayFeeCache> cacheToMap = RedisCacheConvertUtils.getCacheToMap(SectionYesterdayFeeCache.class);
        for (String key:cacheToMap.keySet()) {
            SectionInfoDto sectionInfoDto = new SectionInfoDto();
            SectionYesterdayFeeCache cacheDto = cacheToMap.get(key);
            sectionInfoDto.setNum(cacheDto.getNum());
            sectionInfoDto.setRank(cacheDto.getRank());
            sectionInfoDto.setSectionCode(key);
            for (String sectionKey:sectionMap.keySet()) {
                if (key.equals(sectionKey)){
                    SectionCache sectionCache = sectionMap.get(sectionKey);
                    sectionInfoDto.setSectionName(sectionCache.getSectionName());
                    sectionInfoDto.setOrgCode(sectionCache.getOrgCode());
                    sectionInfoDto.setOrgName(sectionCache.getOrgName());
                }
            }
            list.add(sectionInfoDto);
        }
        result.setSectionInfoList(list);

        /*SectionInfoDto a1 = new SectionInfoDto("200R50046360791002","金抚","030000006","抚吉高速","99999","1","");
        SectionInfoDto a2= new SectionInfoDto("200R50046360791003","金抚1","030000007","抚吉高速1","88888","2","");
        SectionInfoDto a3 = new SectionInfoDto("200R50046360791004","金抚2","030000008","抚吉高速2","77777","3","");

        List<SectionInfoDto> sectionInfoDtoList = new ArrayList<>();
        sectionInfoDtoList.add(a1);
        sectionInfoDtoList.add(a2);
        sectionInfoDtoList.add(a3);
        result.setSectionInfoList(sectionInfoDtoList);*/
        return result;
    }

    @GetMapping("/rightBoard")
    @ApiOperation("路段_右侧板块/大屏左-省界地市")
    public JsonResult<SectionRightDto> rightBoard() {
        /*SectionRightDto result = new SectionRightDto();

        SectionYesterdayFirstCache cache = RedisCacheConvertUtils.getCache(SectionYesterdayFirstCache.class);
        BoundaryCityFlowRankCache cache1 = RedisCacheConvertUtils.getCache(BoundaryCityFlowRankCache.class);
        result.setFlow(cache.getFlow());
        result.setAccident(cache.getAccident());
        result.setFee(cache.getFee());
        result.setBoundaryFlowList(cache1.getBoundaryFlowList());
        result.setCityFlowList(cache1.getCityFlowList());*/
        FirstInsideDto flow = new FirstInsideDto("99999","9999","200R50046360791000","金抚");
        FirstInsideDto fees = new FirstInsideDto("88888","8888","200R50046360791001","金抚1");
        FirstInsideDto accident = new FirstInsideDto("77777","8888","200R50046360791002","金抚2");
        List<BoundaryCityInsideDto> boundaryFlowList = new ArrayList<>();
        BoundaryCityInsideDto a0 = new BoundaryCityInsideDto("赣-浙省界","27777","13333","14444","1");
        BoundaryCityInsideDto a1 = new BoundaryCityInsideDto("赣-皖省界","26666","12222","14444","2");
        BoundaryCityInsideDto a2 = new BoundaryCityInsideDto("赣-鄂省界","25555","12222","13333","3");
        BoundaryCityInsideDto a3 = new BoundaryCityInsideDto("赣-湘省界","24444","11111","13333","4");
        BoundaryCityInsideDto a4 = new BoundaryCityInsideDto("赣-粤省界","23333","11111","12222","5");
        BoundaryCityInsideDto a5 = new BoundaryCityInsideDto("赣-闽省界","22222","11111","11111","6");
        boundaryFlowList.add(a0);boundaryFlowList.add(a1);boundaryFlowList.add(a2);
        boundaryFlowList.add(a3);boundaryFlowList.add(a4);boundaryFlowList.add(a5);

        List<BoundaryCityInsideDto> cityFlowList = new ArrayList<>();
        BoundaryCityInsideDto b0 = new BoundaryCityInsideDto("南昌","27777","13333","14444","1");
        BoundaryCityInsideDto b1 = new BoundaryCityInsideDto("九江","26666","12222","14444","2");
        BoundaryCityInsideDto b2 = new BoundaryCityInsideDto("上饶","25555","12222","13333","3");
        BoundaryCityInsideDto b3 = new BoundaryCityInsideDto("抚州","24444","11111","13333","4");
        BoundaryCityInsideDto b4 = new BoundaryCityInsideDto("宜春","23333","11111","12222","5");
        BoundaryCityInsideDto b5 = new BoundaryCityInsideDto("吉安","22222","11111","11111","6");
        BoundaryCityInsideDto b6 = new BoundaryCityInsideDto("赣州","22222","11111","11111","7");
        BoundaryCityInsideDto b7 = new BoundaryCityInsideDto("景德镇","22222","11111","11111","8");
        BoundaryCityInsideDto b8 = new BoundaryCityInsideDto("萍乡","22222","11111","11111","9");
        BoundaryCityInsideDto b9 = new BoundaryCityInsideDto("新余","22222","11111","11111","10");
        BoundaryCityInsideDto b10 = new BoundaryCityInsideDto("鹰潭","22222","11111","11111","11");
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
