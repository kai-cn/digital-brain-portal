package com.kingroad.brainui.pc.maintain.controller;

import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.pc.cacheEntity.business.*;
import com.kingroad.brainui.pc.cacheEntity.business.inside.SafPointDto;
import com.kingroad.brainui.pc.electromechanical.dto.ElectromechanicalPointDto;
import com.kingroad.brainui.pc.maintain.dto.*;
import com.kingroad.brainui.pc.safetySupervision.dto.RescueCarDto;
import com.kingroad.brainui.pc.safetySupervision.dto.RescueDetailDto;
import com.kingroad.brainui.pc.safetySupervision.dto.RescueDto;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import com.kingroad.brainui.utils.ReflectBeanUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@Api(tags = "pc底部详情")
@RestController
@RequestMapping("pc")
public class MaintainController {
    @Autowired
    private CacheUtil cache;

    @GetMapping("/safetySupervision/rescueDetail")
    @ApiOperation("安监救援详情")
    public JsonResult<List<RescueDto>> getRescueDetail(){
        List<RescueDto> result = new ArrayList<>();

        //事故点(故障点)
        List<RescueDetailDto> pointList = new ArrayList<>();
        CacheRescueDetail cache = RedisCacheConvertUtils.getCache(CacheRescueDetail.class);
        List<SafPointDto> accidentPoint = cache.getAccidentPoint();
        List<SafPointDto> collect = accidentPoint.stream().filter(dto -> dto.getLatitude() != null && !dto.getDetail().getDispatch_statusname().equals("结束")).collect(Collectors.toList());
        for (SafPointDto dto : collect) {
            RescueDetailDto rescueDetailDto = new RescueDetailDto();
            rescueDetailDto.setPointType("1");
            rescueDetailDto.setRescueNo(dto.getDetail().getRescueno());
            ReflectBeanUtil.copy(dto,rescueDetailDto);
            pointList.add(rescueDetailDto);
        }
        List<SafPointDto> troublePoint = cache.getTroublePoint();
        List<SafPointDto> collect2 = troublePoint.stream().filter(dto -> dto.getLatitude() != null && !dto.getDetail().getDispatch_statusname().equals("结束")).collect(Collectors.toList());
        for (SafPointDto dto : collect2) {
            RescueDetailDto rescueDetailDto = new RescueDetailDto();
            rescueDetailDto.setPointType("2");
            rescueDetailDto.setRescueNo(dto.getDetail().getRescueno());
            ReflectBeanUtil.copy(dto,rescueDetailDto);
            pointList.add(rescueDetailDto);
        }
        //车辆
        Map<String, CacheRescueCar> cacheToMap = RedisCacheConvertUtils.getCacheToMap(CacheRescueCar.class);
        List<RescueCarDto> carList = cacheToMap.entrySet().stream().map(entry -> {
            RescueCarDto dto = ReflectBeanUtil.copy(entry.getValue(), RescueCarDto.class);
            dto.setCarNo(entry.getKey());
            return dto;
        }).collect(Collectors.toList());
        carList.removeIf(carDto -> carDto.getStatus().equals("0"));


        List<RescueDto> list1 = ReflectBeanUtil.copyList(pointList, RescueDto.class);
        for (RescueDto dto : list1) {
            dto.setType("2");
        }
        List<RescueDto> list2 = ReflectBeanUtil.copyList(carList, RescueDto.class);
        for (RescueDto dto : list2) {
            dto.setType("1");
        }
        result.addAll(list1);
        result.addAll(list2);

        return JsonResult.ok(result);
    }


//    @GetMapping("/safetySupervision/rescueCar")
//    @ApiOperation("安监救援车辆")
    public JsonResult<List<RescueCarDto>> getRescueCar(){
        Map<String, CacheRescueCar> cacheToMap = RedisCacheConvertUtils.getCacheToMap(CacheRescueCar.class);

        List<RescueCarDto> result = cacheToMap.entrySet().stream().map(entry -> {
            RescueCarDto dto = ReflectBeanUtil.copy(entry.getValue(), RescueCarDto.class);
            dto.setCarNo(entry.getKey());
            return dto;
        }).collect(Collectors.toList());

        /*List<RescueCarDto> result = new ArrayList<>();
        RescueCarDto rescueCarDto = new RescueCarDto("赣A6666","金抚","200R50046360791000","116.31995637051689","27.960477044132954","45","1");
        result.add(rescueCarDto);*/
        return JsonResult.ok(result);
    }

    @GetMapping("/maintain/detail")
    @ApiOperation("养护详细信息")
    public JsonResult<List<MaintainDetailDto>> getMaintainDetail(){
        List<MaintainDetailDto> result = new ArrayList<>();

        //维修点
        Map<String, List<CacheMaintainDetail>> cacheListToMap = RedisCacheConvertUtils.getCacheListToMap(CacheMaintainDetail.class);
        List<MaintainPointDto> pointList = new ArrayList<>();
        for (String key : cacheListToMap.keySet()) {
            List<MaintainPointDto> list = ReflectBeanUtil.copyList(cacheListToMap.get(key), MaintainPointDto.class);
            pointList.addAll(list);
        }

        //车辆
        Map<String, CacheMaintainCar> cacheToMap2 = RedisCacheConvertUtils.getCacheToMap(CacheMaintainCar.class);
        List<PatrolCarDto> carList = cacheToMap2.entrySet().stream().map(entry -> {
            PatrolCarDto dto = ReflectBeanUtil.copy(entry.getValue(),PatrolCarDto.class);
            dto.setCarNo(entry.getKey());
            return dto;
        }).collect(Collectors.toList());

        //巡查路线
        JSONObject json = cache.getJsonByHash(ElectromechanicalConstantPC.CACHE_MAINTAIN_ROUTE);
        List<PatrolRouteDto> routeList = new ArrayList<>();
        for (String key : json.keySet()) {
            PatrolRouteDto patrolRouteDto = new PatrolRouteDto();
            patrolRouteDto.setRoadCode(key);
            patrolRouteDto.setIsPatrol(json.getString(key));
            routeList.add(patrolRouteDto);
        }

        List<MaintainDetailDto> list1 = ReflectBeanUtil.copyList(pointList, MaintainDetailDto.class);
        for (MaintainDetailDto dto : list1) {
            dto.setType("2");
        }
        List<MaintainDetailDto> list2 = ReflectBeanUtil.copyList(carList, MaintainDetailDto.class);
        for (MaintainDetailDto dto : list2) {
            dto.setType("1");
        }
        List<MaintainDetailDto> list3 = ReflectBeanUtil.copyList(routeList, MaintainDetailDto.class);
        for (MaintainDetailDto dto : list3) {
            dto.setType("3");
        }

        result.addAll(list1);
        result.addAll(list2);
        result.addAll(list3);

        return JsonResult.ok(result);
    }

//    @GetMapping("/maintain/patrolCar")
//    @ApiOperation("养护巡查车辆")
    public JsonResult<List<PatrolCarDto>> getPatrolCar(){
        Map<String, CacheMaintainCar> cacheToMap = RedisCacheConvertUtils.getCacheToMap(CacheMaintainCar.class);
        List<PatrolCarDto> result = cacheToMap.entrySet().stream().map(entry -> {
            PatrolCarDto dto = ReflectBeanUtil.copy(entry.getValue(),PatrolCarDto.class);
            dto.setCarNo(entry.getKey());
            return dto;
        }).collect(Collectors.toList());

        return JsonResult.ok(result);
    }

//    @GetMapping("/maintain/patrolRoute")
//    @ApiOperation("养护巡查路线")
    public JsonResult<List<PatrolRouteDto>> getPatrolRoute(){
        JSONObject json = cache.getJsonByHash(ElectromechanicalConstantPC.CACHE_MAINTAIN_ROUTE);
        List<PatrolRouteDto> result = new ArrayList<>();
        for (String key : json.keySet()) {
            PatrolRouteDto patrolRouteDto = new PatrolRouteDto();
            patrolRouteDto.setRoadCode(key);
            patrolRouteDto.setIsPatrol(json.getString(key));
            result.add(patrolRouteDto);
        }

        return JsonResult.ok(result);
    }

    @GetMapping("/electromechanical/detail")
    @ApiOperation("机电详细信息")
    public JsonResult<List<ElectromechanicalDetailDto>> getElectromechanicalDetail(){
        List<ElectromechanicalDetailDto> result = new ArrayList<>();

        //故障点
        Map<String, List<CacheElectromechanicalDetail>> cacheListToMap = RedisCacheConvertUtils.getCacheListToMap(CacheElectromechanicalDetail.class);
        List<ElectromechanicalPointDto> pointList = new ArrayList<>();
        for (String key : cacheListToMap.keySet()) {
            List<ElectromechanicalPointDto> list = ReflectBeanUtil.copyList(cacheListToMap.get(key), ElectromechanicalPointDto.class);
            pointList.addAll(list);
        }
        for (ElectromechanicalPointDto dto : pointList) {
            if(dto.getDeviceId().equals("NCXGLZX20211206109560")){
                dto.setLongitude(String.valueOf(Double.parseDouble(dto.getLongitude())+0.100001));
                dto.setLatitude(String.valueOf(Double.parseDouble(dto.getLatitude())+0.100001));
            }
            if(dto.getDeviceId().equals("JDZGLZX20211206069266")){
                dto.setLongitude(String.valueOf(Double.parseDouble(dto.getLongitude())+0.100001));
                dto.setLatitude(String.valueOf(Double.parseDouble(dto.getLatitude())+0.100001));
            }
            if(dto.getDeviceId().equals("JDZGLZX20211206069993")){
                dto.setLongitude(String.valueOf(Double.parseDouble(dto.getLongitude())-0.100001));
                dto.setLatitude(String.valueOf(Double.parseDouble(dto.getLatitude())-0.100001));
            }
            if(dto.getDeviceId().equals("NCDGLZX20211206093533")){
                dto.setLongitude(String.valueOf(Double.parseDouble(dto.getLongitude())+0.100001));
                dto.setLatitude(String.valueOf(Double.parseDouble(dto.getLatitude())+0.100001));
            }
            if(dto.getDeviceId().equals("NCDGLZX20211206097020")){
                dto.setLongitude(String.valueOf(Double.parseDouble(dto.getLongitude())+0.100001));
                dto.setLatitude(String.valueOf(Double.parseDouble(dto.getLatitude())+0.100001));
            }
            if(dto.getDeviceId().equals("GZGLZX20211207162845")){
                dto.setLongitude(String.valueOf(Double.parseDouble(dto.getLongitude())+0.100001));
                dto.setLatitude(String.valueOf(Double.parseDouble(dto.getLatitude())+0.100001));
            }
            //
            if(dto.getDeviceId().equals("GZGLZX20211207153838")){
                dto.setLongitude(String.valueOf(Double.parseDouble(dto.getLongitude())+0.050001));
                dto.setLatitude(String.valueOf(Double.parseDouble(dto.getLatitude())+0.200001));
            }
            if(dto.getDeviceId().equals("GZGLZX20211207154348")){
                dto.setLatitude(String.valueOf(Double.parseDouble(dto.getLatitude())+0.300001));
            }
            if(dto.getDeviceId().equals("GZGLZX20211207154892")){
                dto.setLatitude(String.valueOf(Double.parseDouble(dto.getLatitude())+0.350001));
            }
        }
        //车辆
        Map<String, CacheElectromechanicalCar> cacheToMap = RedisCacheConvertUtils.getCacheToMap(CacheElectromechanicalCar.class);
        List<com.kingroad.brainui.pc.electromechanical.dto.PatrolCarDto> carList = cacheToMap.entrySet().stream().map(entry -> {
            com.kingroad.brainui.pc.electromechanical.dto.PatrolCarDto dto = ReflectBeanUtil.copy(entry.getValue(), com.kingroad.brainui.pc.electromechanical.dto.PatrolCarDto.class);
            dto.setCarNo(entry.getKey());
            return dto;
        }).collect(Collectors.toList());
        carList.removeIf(carDto -> carDto.getCarNo().equals("赣A99999"));

        List<ElectromechanicalDetailDto> list1 = ReflectBeanUtil.copyList(pointList, ElectromechanicalDetailDto.class);
        for (ElectromechanicalDetailDto dto : list1) {
            if("1".equals(dto.getLevel())){
                dto.setType("2");//轻微
            }else if("2".equals(dto.getLevel())){
                dto.setType("3");//一般
            }else{
                dto.setType("4");//严重
            }
        }
        List<ElectromechanicalDetailDto> list2 = ReflectBeanUtil.copyList(carList, ElectromechanicalDetailDto.class);
        for (ElectromechanicalDetailDto dto : list2) {
            dto.setType("0");
        }
        result.addAll(list1);
        result.addAll(list2);
        return JsonResult.ok(result);
    }

//    @GetMapping("/electromechanical/patrolCar")
//    @ApiOperation("机电巡查车辆")
    public JsonResult<List<com.kingroad.brainui.pc.electromechanical.dto.PatrolCarDto>> getElectromechanicalCar(){
        Map<String, CacheElectromechanicalCar> cacheToMap = RedisCacheConvertUtils.getCacheToMap(CacheElectromechanicalCar.class);
        List<com.kingroad.brainui.pc.electromechanical.dto.PatrolCarDto> result = cacheToMap.entrySet().stream().map(entry -> {
            com.kingroad.brainui.pc.electromechanical.dto.PatrolCarDto dto = ReflectBeanUtil.copy(entry.getValue(), com.kingroad.brainui.pc.electromechanical.dto.PatrolCarDto.class);
            dto.setCarNo(entry.getKey());
            return dto;
        }).collect(Collectors.toList());

        return JsonResult.ok(result);
    }


}
