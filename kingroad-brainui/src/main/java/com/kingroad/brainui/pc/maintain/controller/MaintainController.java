package com.kingroad.brainui.pc.maintain.controller;

import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.pc.cacheEntity.business.inside.MainClassDto;
import com.kingroad.brainui.pc.cacheEntity.business.inside.MainRoadDto;
import com.kingroad.brainui.pc.cacheEntity.business.inside.MainStatisticsDto;
import com.kingroad.brainui.pc.cacheEntity.business.inside.MaintenanceOperationDto;
import com.kingroad.brainui.pc.maintain.dto.MaintainDetailDto;
import com.kingroad.brainui.pc.maintain.dto.MaintainDto;
import com.kingroad.brainui.pc.maintain.dto.PatrolCarDto;
import com.kingroad.brainui.pc.maintain.dto.PatrolRouteDto;
import com.kingroad.brainui.resultutils.JsonResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Api(tags = "养护业务")
@RestController
@RequestMapping("pc/maintain")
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

    @GetMapping("/detail")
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

    @GetMapping("/patrolCar")
    @ApiOperation("养护巡查车辆")
    public JsonResult<Map<String,PatrolCarDto>> getPatrolCar(String carNo){
        /*Map<String, CacheMaintainCar> cacheToMap = RedisCacheConvertUtils.getCacheToMap(CacheMaintainCar.class);
        if(cacheToMap.isEmpty()){
            Map<String,PatrolCarDto> result = new HashMap<>();
            PatrolCarDto patrolCarDto = new PatrolCarDto();
            result.put("赣A12345",patrolCarDto);
            result.put("赣A66666",patrolCarDto);
            return JsonResult.ok(result);
        }
        Map<String,PatrolCarDto> result = new HashMap<>();
        if(!carNo.isEmpty()){
            cacheToMap.forEach((k,v) -> {
                if(carNo.equals(k)){
                    PatrolCarDto patrolCarDto = new PatrolCarDto();
                    patrolCarDto.setOrgName(v.getOrgName());
                    patrolCarDto.setOrgCode(v.getOrgCode());
                    patrolCarDto.setLongitude(v.getLongitude());
                    patrolCarDto.setLatitude(v.getLatitude());
                    patrolCarDto.setAngle(v.getAngle());
                    patrolCarDto.setStatus(v.getStatus());
                    result.put(k,patrolCarDto);
                }
            });
            return JsonResult.ok(result);
        }
        cacheToMap.forEach((k,v) -> {
            PatrolCarDto dto = new PatrolCarDto();
            dto.setOrgCode(v.getOrgCode());
            dto.setOrgName(v.getOrgName());
            dto.setLongitude(v.getLongitude());
            dto.setAngle(v.getAngle());
            dto.setStatus(v.getStatus());
            result.put(k,dto);
        });*/

        Map<String,PatrolCarDto> result = new HashMap<>();
        PatrolCarDto patrolCarDto = new PatrolCarDto("吉安管理中心","030000011","116.31995637051689","27.960477044132954","45","1");
        result.put("赣A12345",patrolCarDto);
        result.put("赣B12345",patrolCarDto);
        return JsonResult.ok(result);
    }

    @GetMapping("/patrolRoute")
    @ApiOperation("养护巡查路线")
    public JsonResult<Map<String,String>> getPatrolRoute(){
        /*JSONObject json = cache.getJsonByHash(ElectromechanicalConstantPC.CACHE_MAINTAIN_ROUTE);
        if(json == null || json.isEmpty()){
            Map<String,String> result = new HashMap<>();
            PatrolRouteDto patrolRouteDto = new PatrolRouteDto("0");
            result.put("S46",patrolRouteDto.getRoadCode());
            result.put("S47",patrolRouteDto.getRoadCode());
            return JsonResult.ok(result);
        }
        Map<String,String> result = new HashMap<>();
        for (String key : json.keySet()) {
            PatrolRouteDto route = json.getJSONObject(key).toJavaObject(PatrolRouteDto.class);
            result.put("key",route.getRoadCode());
        }*/

        Map<String,String> result = new HashMap<>();
        PatrolRouteDto patrolRouteDto = new PatrolRouteDto("1");
        result.put("S46",patrolRouteDto.getRoadCode());
        result.put("S47",patrolRouteDto.getRoadCode());
        return JsonResult.ok(result);
    }
}
