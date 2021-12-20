package com.kingroad.brainui.pc.maintain.controller;

import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.pc.cacheEntity.business.inside.*;
import com.kingroad.brainui.pc.maintain.dto.MaintainDetailDto;
import com.kingroad.brainui.pc.maintain.dto.MaintainDto;
import com.kingroad.brainui.pc.maintain.dto.PatrolCarDto;
import com.kingroad.brainui.pc.maintain.dto.PatrolRouteDto;
import com.kingroad.brainui.pc.safetySupervision.dto.RescueCarDto;
import com.kingroad.brainui.pc.safetySupervision.dto.RescueDetailDto;
import com.kingroad.brainui.resultutils.JsonResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Api(tags = "pc底部详情")
@RestController
@RequestMapping("pc")
public class MaintainController {
    @Autowired
    private CacheUtil cache;

//    @GetMapping("/count")
//    @ApiOperation("养护数据统计")
    public JsonResult<MaintainDto> getMaintain(){
        /*CacheMaintain cache = RedisCacheConvertUtils.getCache(CacheMaintain.class);
        MaintainDto result = new MaintainDto();
        result.setStatistics(cache.getStatistics());
        result.setRoad(cache.getRoad());
        result.setBridge(cache.getBridge());
        result.setTunnel(cache.getTunnel());*/

        MainStatisticsDto statisticsDto = new MainStatisticsDto("86%","2936","826");
        MainRoadDto percentageDto = new MainRoadDto("94.56","91.58","100","99.97","95.32","95.91");
        MainClassDto classDto = new MainClassDto("10","10","10","10","10","10");
        MainClassDto classDto2 = new MainClassDto("9","9","9","9","9","9");
        MaintainDto result = new MaintainDto(statisticsDto,percentageDto,classDto,classDto2);
        return JsonResult.ok(result);
    }

    @GetMapping("/safetySupervision/rescueDetail")
    @ApiOperation("安监救援详情")
    public JsonResult<List<RescueDetailDto>> getRescueDetail(){
        /*List<RescueDetailDto> result = new ArrayList<>();
        CacheRescueDetail cache = RedisCacheConvertUtils.getCache(CacheRescueDetail.class);
        List<SafPointDto> accidentPoint = cache.getAccidentPoint();
        for (SafPointDto dto : accidentPoint) {
            RescueDetailDto rescueDetailDto = new RescueDetailDto();
            rescueDetailDto.setType("1");
            rescueDetailDto.setSectionCode(dto.getSectionCode());
            rescueDetailDto.setSectionName(dto.getSectionName());
            rescueDetailDto.setLongitude(dto.getLongitude());
            rescueDetailDto.setLatitude(dto.getLatitude());
            rescueDetailDto.setStatus(dto.getStatus());
            result.add(rescueDetailDto);
        }
        List<SafPointDto> troublePoint = cache.getTroublePoint();
        for (SafPointDto dto : troublePoint) {
            RescueDetailDto rescueDetailDto = new RescueDetailDto();
            rescueDetailDto.setType("2");
            rescueDetailDto.setSectionCode(dto.getSectionCode());
            rescueDetailDto.setSectionName(dto.getSectionName());
            rescueDetailDto.setLongitude(dto.getLongitude());
            rescueDetailDto.setLatitude(dto.getLatitude());
            rescueDetailDto.setStatus(dto.getStatus());
            result.add(rescueDetailDto);
        }*/

        List<RescueDetailDto> result = new ArrayList<>();
        List<RescueDetailDto> accidentPoint = new ArrayList<>();
        List<RescueDetailDto> troublePoint = new ArrayList<>();
        RescueDetailDto dto = new RescueDetailDto("1","金抚","200R50046360791000","116.31995637051689","27.960477044132954","1");
        RescueDetailDto dto2 = new RescueDetailDto("2","金抚","200R50046360791000","116.31995637051689","27.960477044132954","1");
        accidentPoint.add(dto);
        accidentPoint.add(dto);
        troublePoint.add(dto2);
        result.addAll(accidentPoint);
        result.addAll(troublePoint);
        return JsonResult.ok(result);
    }


    @GetMapping("/safetySupervision/rescueCar")
    @ApiOperation("安监救援车辆")
    public JsonResult<List<RescueCarDto>> getRescueCar(){
        /*Map<String, CacheRescueCar> cacheToMap = RedisCacheConvertUtils.getCacheToMap(CacheRescueCar.class);
        List<RescueCarDto> result = new ArrayList<>();
        for (String key:cacheToMap.keySet()) {
            RescueCarDto rescueCarDto = new RescueCarDto();
            rescueCarDto.setCarNo(key);
            rescueCarDto.setOrgCode(cacheToMap.get(key).getOrgCode());
            rescueCarDto.setOrgName(cacheToMap.get(key).getOrgName());
            rescueCarDto.setLongitude(cacheToMap.get(key).getLongitude());
            rescueCarDto.setLatitude(cacheToMap.get(key).getLatitude());
            rescueCarDto.setAngle(cacheToMap.get(key).getAngle());
            rescueCarDto.setStatus(cacheToMap.get(key).getStatus());
            result.add(rescueCarDto);
        }*/

        List<RescueCarDto> result = new ArrayList<>();
        RescueCarDto rescueCarDto = new RescueCarDto("赣A6666","金抚","200R50046360791000","116.31995637051689","27.960477044132954","45","1");
        result.add(rescueCarDto);
        return JsonResult.ok(result);
    }

    @GetMapping("/maintain/detail")
    @ApiOperation("养护详细信息")
    public JsonResult<MaintainDetailDto> getMaintainDetail(){
        /*CacheMaintainDetail cache = RedisCacheConvertUtils.getCache(CacheMaintainDetail.class);
        MaintainDetailDto result = new MaintainDetailDto();
        result.setMaintenanceOperation(cache.getMaintenanceOperation());*/

        MaintainDetailDto result = new MaintainDetailDto();
        List<MaintenanceOperationDto> pointList = new ArrayList<>();
        MaintenanceOperationDto dto = new MaintenanceOperationDto("金抚","200R50046360791000","116.31995637051689","27.960477044132954");
        pointList.add(dto);
        result.setMaintenanceOperation(pointList);
        return JsonResult.ok(result);
    }

    @GetMapping("/maintain/patrolCar")
    @ApiOperation("养护巡查车辆")
    public JsonResult<List<PatrolCarDto>> getPatrolCar(){
        /*Map<String, CacheMaintainCar> cacheToMap = RedisCacheConvertUtils.getCacheToMap(CacheMaintainCar.class);
        List<PatrolCarDto> result = new ArrayList<>();
        cacheToMap.forEach((k,v) -> {
            PatrolCarDto dto = new PatrolCarDto();
            dto.setCarNo(k);
            dto.setOrgCode(v.getOrgCode());
            dto.setOrgName(v.getOrgName());
            dto.setLongitude(v.getLongitude());
            dto.setAngle(v.getAngle());
            dto.setStatus(v.getStatus());
            result.add(dto);
        });*/

        List<PatrolCarDto> result = new ArrayList<>();
        PatrolCarDto patrolCarDto = new PatrolCarDto("赣A9999","吉安管理中心","030000011","116.31995637051689","27.960477044132954","45","1");
        result.add(patrolCarDto);
        return JsonResult.ok(result);
    }

    @GetMapping("/maintain/patrolRoute")
    @ApiOperation("养护巡查路线")
    public JsonResult<List<PatrolRouteDto>> getPatrolRoute(){
        /*JSONObject json = cache.getJsonByHash(ElectromechanicalConstantPC.CACHE_MAINTAIN_ROUTE);
        List<PatrolRouteDto> result = new ArrayList<>();
        for (String key : json.keySet()) {
            PatrolRouteDto patrolRouteDto = new PatrolRouteDto();
            patrolRouteDto.setRoadCode(key);
            patrolRouteDto.setStatus(json.getString(key));
            result.add(patrolRouteDto);
        }*/

        List<PatrolRouteDto> result = new ArrayList<>();
        PatrolRouteDto patrolRouteDto = new PatrolRouteDto("200R50046360791000","0");
        PatrolRouteDto patrolRouteDto2 = new PatrolRouteDto("200R50046360791001","1");
        result.add(patrolRouteDto);
        result.add(patrolRouteDto2);
        return JsonResult.ok(result);
    }

    @GetMapping("/electromechanical/detail")
    @ApiOperation("机电详细信息")
    public JsonResult<List<EleTroublePointDto>> getElectromechanicalDetail(){
        /*CacheElectromechanicalDetail cache = RedisCacheConvertUtils.getCache(CacheElectromechanicalDetail.class);
        List<EleTroublePointDto> result = cache.getPoint();*/

        List<EleTroublePointDto> result = new ArrayList<>();
        EleTroublePointDto pointDto = new EleTroublePointDto("0","吉安管理中心","030000011","116.31995637051689","27.960477044132954","1");
        EleTroublePointDto pointDto2 = new EleTroublePointDto("1","九江管理中心","030000011","116.31995637051689","27.960477044132954","1");
        EleTroublePointDto pointDto3 = new EleTroublePointDto("2","南昌管理中心","030000011","116.31995637051689","27.960477044132954","1");
        result.add(pointDto);
        result.add(pointDto2);
        result.add(pointDto3);
        return JsonResult.ok(result);
    }

    @GetMapping("/electromechanical/patrolCar")
    @ApiOperation("机电巡查车辆")
    public JsonResult<List<com.kingroad.brainui.pc.electromechanical.dto.PatrolCarDto>> getElectromechanicalCar(){
        /*Map<String, CacheElectromechanicalCar> cacheToMap = RedisCacheConvertUtils.getCacheToMap(CacheElectromechanicalCar.class);
        List<PatrolCarDto> result = new ArrayList<>();
        cacheToMap.forEach((k,v) -> {
            PatrolCarDto patrolCarDto = new PatrolCarDto();
            patrolCarDto.setCarNo(k);
            patrolCarDto.setOrgName(v.getOrgName());
            patrolCarDto.setOrgCode(v.getOrgCode());
            patrolCarDto.setLongitude(v.getLongitude());
            patrolCarDto.setLatitude(v.getLatitude());
            patrolCarDto.setAngle(v.getAngle());
            patrolCarDto.setStatus(v.getStatus());
            result.add(patrolCarDto);
        });*/

        List<com.kingroad.brainui.pc.electromechanical.dto.PatrolCarDto> result = new ArrayList<>();
        com.kingroad.brainui.pc.electromechanical.dto.PatrolCarDto patrolCarDto = new com.kingroad.brainui.pc.electromechanical.dto.PatrolCarDto("赣A9999","吉安管理中心","030000011","116.31995637051689","27.960477044132954","45","1");
        com.kingroad.brainui.pc.electromechanical.dto.PatrolCarDto patrolCarDto2 = new com.kingroad.brainui.pc.electromechanical.dto.PatrolCarDto("赣A8888","吉安管理中心","030000011","116.31995637051689","27.960477044132954","45","1");
        result.add(patrolCarDto);
        result.add(patrolCarDto2);
        return JsonResult.ok(result);
    }


}
