package com.kingroad.brainui.pc.bigScreen.controller;

import com.kingroad.brainui.pc.bigScreen.dto.HighwayAssetsDto;
import com.kingroad.brainui.pc.bigScreen.dto.PersonnelDto;
import com.kingroad.brainui.pc.cacheEntity.basics.CacheDutyInfo;
import com.kingroad.brainui.pc.cacheEntity.business.inside.ConstructManageDto;
import com.kingroad.brainui.pc.cacheEntity.business.inside.MonthInvestmentAmountDto;
import com.kingroad.brainui.pc.cacheEntity.servicearea.CacheAllCarFlow;
import com.kingroad.brainui.pc.safetySupervision.dto.BigScreenConstructDto;
import com.kingroad.brainui.pc.safetySupervision.dto.BigScreenInvestmentDto;
import com.kingroad.brainui.pc.safetySupervision.dto.BigScreenOnlineDto;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaPopupVehicleDto;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaRightBoardDto;
import com.kingroad.brainui.pc.servicearea.service.ServiceAreaService;
import com.kingroad.brainui.pc.servicearea.service.ServiceAreaVehicleService;
import com.kingroad.brainui.pc.tollAge.dto.BigScreenLeftFlowDataDto;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/12/15 09:15
 */
@Slf4j
@Api(tags = "大屏首页")
@RestController
@RequestMapping("bigScreen")
public class BigScreenController {

    @Autowired
    private ServiceAreaService service;

    @Autowired
    private ServiceAreaVehicleService serviceAreaVehicleService;

    @GetMapping("/getHighwayAssets")
    @ApiOperation("公路资产")
    public JsonResult<HighwayAssetsDto> getHighwayAssets() {
        HighwayAssetsDto result = new HighwayAssetsDto("5292", "6234", "84.9", "4667", "177", "96", "288");

        return JsonResult.ok(result);
    }

    @GetMapping("/getPersonnelOnDuty")
    @ApiOperation("值班人员")
    public JsonResult<List<PersonnelDto>> getPersonnelOnDuty() {
        CacheDutyInfo cache = RedisCacheConvertUtils.getCache(CacheDutyInfo.class);
        System.out.println(cache);
        List<PersonnelDto> list = new ArrayList<>();
        list.add(new PersonnelDto("1", "刘朝东", "游科春", "孔秋珍", "1"));
        list.add(new PersonnelDto("2", "周洪达", "", "邓丽", "2"));
        return JsonResult.ok(list);
    }

    @GetMapping("/getServiceOperate")
    @ApiOperation("右侧服务区运营")
    public JsonResult<ServiceAreaRightBoardDto> getServiceOperate() {
        ServiceAreaRightBoardDto serviceAreaRightBoardDto = service.rightBoard();
        return JsonResult.ok(serviceAreaRightBoardDto);
    }

    @GetMapping("/getBigScreenVehicle")
    @ApiOperation("左下两客一危")
    public JsonResult<ServiceAreaPopupVehicleDto> getBigScreenVehicle() {
        ServiceAreaPopupVehicleDto bigScreenVehicle = serviceAreaVehicleService.getBigScreenVehicle();
        return JsonResult.ok(bigScreenVehicle);
    }

    @GetMapping("/online")
    @ApiOperation("大屏机电养护在线率")
    public JsonResult<BigScreenOnlineDto> getOnline() {
        /*Map<String, CacheEquipmentOnline> cacheToMap = RedisCacheConvertUtils.getCacheToMap(CacheEquipmentOnline.class);
        CacheEquipmentOnline cache = RedisCacheConvertUtils.getCache(CacheEquipmentOnline.class);
        BigScreenOnlineDto result = new BigScreenOnlineDto();
        if(cacheToMap.size()==0){
            return JsonResult.ok(result);
        }
        result.setGantryOnlinRate(cache.getGantryOnlinRate());
        result.setLaneOnlinRate(cache.getLaneOnlinRate());
        result.setBoardOnlinRate(cache.getBoardOnlinRate());
        result.setVedioOnlinRate(cache.getVedioOnlinRate());*/

        BigScreenOnlineDto result = new BigScreenOnlineDto();
        result.setGantryOnlinRate("87.7%");
        result.setLaneOnlinRate("72.4%");
        result.setBoardOnlinRate("93.8%");
        result.setVedioOnlinRate("68.5%");
        return JsonResult.ok(result);
    }


    @GetMapping("/construct")
    @ApiOperation("大屏建管工程")
    public JsonResult<BigScreenConstructDto> getConstruct() {
        /*Map<String, CacheConstructManage> cacheToMap = RedisCacheConvertUtils.getCacheToMap(CacheConstructManage.class);
        CacheConstructManage cache = RedisCacheConvertUtils.getCache(CacheConstructManage.class);
        BigScreenConstructDto result = new BigScreenConstructDto();
        if(cacheToMap.size()==0){
            ConstructManageDto dto = new ConstructManageDto();
            result.setProposeNum(dto);
            result.setUnderConstruct(dto);
            return JsonResult.ok(result);
        }
        result.setTotalMileage(cache.getTotalMileage());
        result.setProposeNum(cache.getProposeConstruct());
        result.setUnderConstruct(cache.getUnderConstruct());*/

        BigScreenConstructDto result = new BigScreenConstructDto();
        ConstructManageDto constructDetailDto = new ConstructManageDto("3", "3", "0");
        result.setTotalMileage("1076");
        result.setProposeNum(constructDetailDto);
        result.setUnderConstruct(constructDetailDto);
        return JsonResult.ok(result);
    }


    @GetMapping("/investment")
    @ApiOperation("大屏投资进度")
    public JsonResult<BigScreenInvestmentDto> getInvestment() {
        /*Map<String, CacheInvestmentProgress> cacheToMap = RedisCacheConvertUtils.getCacheToMap(CacheInvestmentProgress.class);
        CacheInvestmentProgress cache = RedisCacheConvertUtils.getCache(CacheInvestmentProgress.class);
        BigScreenInvestmentDto result = new BigScreenInvestmentDto();
        if(cacheToMap.size()==0){
            List<MonthInvestmentAmountDto> list = new ArrayList<>();
            MonthInvestmentAmountDto dto = new MonthInvestmentAmountDto();
            list.add(dto);
            list.add(dto);
            list.add(dto);
            list.add(dto);
            list.add(dto);
            list.add(dto);
            list.add(dto);
            list.add(dto);
            list.add(dto);
            list.add(dto);
            list.add(dto);
            list.add(dto);
            result.setMonthInvestmentAmountDto(list);
            return JsonResult.ok(result);
        }
        result.setTotalInvestmentAmount(cache.getTotalInvestmentAmount());
        result.setMonthInvestmentAmountDto(cache.getMonthInvestmentAmount());*/

        List<MonthInvestmentAmountDto> list = new ArrayList<>();
        MonthInvestmentAmountDto dto1 = new MonthInvestmentAmountDto("一月", "90");
        MonthInvestmentAmountDto dto2 = new MonthInvestmentAmountDto("二月", "100");
        MonthInvestmentAmountDto dto3 = new MonthInvestmentAmountDto("三月", "20");
        MonthInvestmentAmountDto dto4 = new MonthInvestmentAmountDto("四月", "50");
        MonthInvestmentAmountDto dto5 = new MonthInvestmentAmountDto("五月", "80");
        MonthInvestmentAmountDto dto6 = new MonthInvestmentAmountDto("六月", "60");
        MonthInvestmentAmountDto dto7 = new MonthInvestmentAmountDto("七月", "90");
        MonthInvestmentAmountDto dto8 = new MonthInvestmentAmountDto("八月", "100");
        MonthInvestmentAmountDto dto9 = new MonthInvestmentAmountDto("九月", "20");
        MonthInvestmentAmountDto dto10 = new MonthInvestmentAmountDto("十月", "50");
        MonthInvestmentAmountDto dto11 = new MonthInvestmentAmountDto("十一月", "80");
        MonthInvestmentAmountDto dto12 = new MonthInvestmentAmountDto("十二月", "60");
        list.add(dto1);
        list.add(dto2);
        list.add(dto3);
        list.add(dto4);
        list.add(dto5);
        list.add(dto6);
        list.add(dto7);
        list.add(dto8);
        list.add(dto9);
        list.add(dto10);
        list.add(dto11);
        list.add(dto12);
        BigScreenInvestmentDto result = new BigScreenInvestmentDto();
        result.setTotalInvestmentAmount("296.6");
        result.setMonthInvestmentAmountDto(list);
        return JsonResult.ok(result);
    }

    @GetMapping("/leftFlowData")
    @ApiOperation("获取大屏左侧车流量数据")
    public JsonResult<BigScreenLeftFlowDataDto> getBigScreenLeftFlowData() {

//        获取省界车流量缓存
//        BoundaryCityFlowRankCache boundaryCityFlowRankCache = RedisCacheConvertUtils.getCache(BoundaryCityFlowRankCache.class);
//        List<BoundaryCityInsideDto> boundaryFlowList = boundaryCityFlowRankCache.getBoundaryFlowList();
//        int flowIn = boundaryFlowList.stream().mapToInt(dto -> Integer.parseInt(dto.getFlowIn())).sum();
//        int flowOut = boundaryFlowList.stream().mapToInt(dto -> Integer.parseInt(dto.getFlowOut())).sum();
////
//        RedisCacheConvertUtils.getCacheWithSuffix(() ->BoundaryCityFlowRankCache.class,"123");
//        //获取收费站客车货车车流量缓存
//        Map<String, CacheTollDayFlow> carFlowMap = RedisCacheConvertUtils.getCacheToMap(CacheTollDayFlow.class);
//        //获取收费站出入口车流量缓存
//        Map<String, CacheTollInAndOutFlow> inAndOutFlowMap = RedisCacheConvertUtils.getCacheToMap(CacheTollInAndOutFlow.class);

        CacheAllCarFlow cache = RedisCacheConvertUtils.getCache(CacheAllCarFlow.class);

        int carFlow = 2987776;
        int truckFlow = 1324335;
        int flow = 4312111;
        DecimalFormat decimalFormat = new DecimalFormat("0.0");
        String car = (decimalFormat.format((double) carFlow * 10 / (double) flow));
        String truck = (decimalFormat.format((double) truckFlow * 10 / (double) flow));
        BigScreenLeftFlowDataDto bigScreenLeftFlowDataDtoTest = new BigScreenLeftFlowDataDto();
        bigScreenLeftFlowDataDtoTest.setDayFlow(cache.getCurPassFlow() + cache.getCurServFlow());
        bigScreenLeftFlowDataDtoTest.setCarFlow(String.valueOf(carFlow));
        bigScreenLeftFlowDataDtoTest.setTruckFlow(String.valueOf(truckFlow));
        bigScreenLeftFlowDataDtoTest.setProportion(car + ":" + truck);
        bigScreenLeftFlowDataDtoTest.setInProvince("234325");
        bigScreenLeftFlowDataDtoTest.setOutProvince("126854");
        bigScreenLeftFlowDataDtoTest.setEtcFlow("2608976");
        bigScreenLeftFlowDataDtoTest.setMtcFlow("1632423");
        bigScreenLeftFlowDataDtoTest.setTollInFlow("3908276");
        bigScreenLeftFlowDataDtoTest.setTollOutFlow("2342544");

        return JsonResult.ok(bigScreenLeftFlowDataDtoTest);
    }


}
