package com.kingroad.brainui.pc.electromechanical.controller;

import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.pc.cacheEntity.business.inside.EleBreakdownDetailDto;
import com.kingroad.brainui.pc.cacheEntity.business.inside.EleStatisticsDto;
import com.kingroad.brainui.pc.cacheEntity.business.inside.EleTroublePointDto;
import com.kingroad.brainui.pc.electromechanical.dto.ElectromechanicalDto;
import com.kingroad.brainui.pc.electromechanical.dto.PatrolCarDto;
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
@Api(tags = "机电业务")
@RestController
@RequestMapping("pc/electromechanical")
public class ElectromechanicalController {
    @Autowired
    private CacheUtil cache;

//    @GetMapping("/count")
//    @ApiOperation("机电数据统计")
    public JsonResult<ElectromechanicalDto> getElectromechanical(){
        /*Map<String, CacheElectromechanical> cacheToMap = RedisCacheConvertUtils.getCacheToMap(CacheElectromechanical.class);
        if(cacheToMap.size()==0){
            StatisticsDto statisticsDto = new StatisticsDto("0","0","0");
            BreakdownDto breakdownDto = new BreakdownDto("0","0","0");
            ElectromechanicalDto result = new ElectromechanicalDto(statisticsDto,breakdownDto);
            return JsonResult.ok(result);
        }
        ElectromechanicalDto result = new ElectromechanicalDto();
        StatisticsDto statisticsDto = new StatisticsDto();
        BreakdownDto breakdownDto = new BreakdownDto();
        cacheToMap.forEach((k,v) -> {
            Set<String> keys = cacheToMap.keySet();
            keys.forEach((key) -> {
                if("statistics".equals(key)){
                    statisticsDto.setOnlineEquipment(cacheToMap.get(k).getStatistics().getOnlineEquipment());
                    statisticsDto.setBreakdownCount(cacheToMap.get(k).getStatistics().getBreakdownCount());
                    statisticsDto.setMaintainCount(cacheToMap.get(k).getStatistics().getMaintainCount());
                }
                if("breakdownDetail".equals(key)){
                    breakdownDto.setSlightCount(cacheToMap.get(k).getBreakdownDetail().getSlightCount());
                    breakdownDto.setGeneralCount(cacheToMap.get(k).getBreakdownDetail().getGeneralCount());
                    breakdownDto.setSeriousCount(cacheToMap.get(k).getBreakdownDetail().getSeriousCount());
                }
            });
        });
        result.setStatistics(statisticsDto);
        result.setBreakdownDetail(breakdownDto);*/

        EleStatisticsDto statisticsDto = new EleStatisticsDto("97.7%","268","196");
        EleBreakdownDetailDto breakdownDto = new EleBreakdownDetailDto("134","134","134");
        ElectromechanicalDto result = new ElectromechanicalDto(statisticsDto,breakdownDto);
        return JsonResult.ok(result);
    }

    @GetMapping("/detail")
    @ApiOperation("机电详细信息")
    public JsonResult<Map<String,List<EleTroublePointDto>>> getElectromechanicalDetail(){
        /*JSONObject json = cache.getJsonByHash(ElectromechanicalConstantPC.CACHE_ELECTROMECHANICAL_DETAIL);
        if(json == null || json.isEmpty()){
            Map<String,List<EleTroublePointDto>> result = new HashMap<>();
            List<EleTroublePointDto> slight = new ArrayList<>();
            List<EleTroublePointDto> general = new ArrayList<>();
            List<EleTroublePointDto> serious = new ArrayList<>();
            EleTroublePointDto pointDto = new EleTroublePointDto("0","0","0","0","0","0");
            EleTroublePointDto pointDto2 = new EleTroublePointDto("1","0","0","0","0","0");
            EleTroublePointDto pointDto3 = new EleTroublePointDto("2","0","0","0","0","0");
            slight.add(pointDto);
            general.add(pointDto2);
            serious.add(pointDto3);
            result.put("slightPoint",slight);
            result.put("generalPoint",general);
            result.put("seriousPoint",serious);
            return JsonResult.ok(result);
        }
        Map<String,List<EleTroublePointDto>> result = new HashMap<>();
        List<EleTroublePointDto> slightPoint = json.getJSONArray("slightPoint").toJavaList(EleTroublePointDto.class);
        List<EleTroublePointDto> generalPoint = json.getJSONArray("generalPoint").toJavaList(EleTroublePointDto.class);
        List<EleTroublePointDto> seriousPoint = json.getJSONArray("seriousPoint").toJavaList(EleTroublePointDto.class);
        result.put("slightPoint",slightPoint);
        result.put("generalPoint",generalPoint);
        result.put("seriousPoint",seriousPoint);*/

        Map<String,List<EleTroublePointDto>> result = new HashMap<>();
        List<EleTroublePointDto> pointList = new ArrayList<>();
        EleTroublePointDto pointDto = new EleTroublePointDto("0","吉安管理中心","030000011","116.31995637051689","27.960477044132954","1");
        EleTroublePointDto pointDto2 = new EleTroublePointDto("1","九江管理中心","030000011","116.31995637051689","27.960477044132954","1");
        EleTroublePointDto pointDto3 = new EleTroublePointDto("2","南昌管理中心","030000011","116.31995637051689","27.960477044132954","1");
        pointList.add(pointDto);
        pointList.add(pointDto2);
        pointList.add(pointDto3);
        result.put("point",pointList);
        return JsonResult.ok(result);
    }

    @GetMapping("/patrolCar")
    @ApiOperation("机电巡查车辆")
    public JsonResult<Map<String,PatrolCarDto>> getElectromechanicalCar(String carNo){
        /*Map<String, CacheElectromechanicalCar> cacheToMap = RedisCacheConvertUtils.getCacheToMap(CacheElectromechanicalCar.class);
        if(cacheToMap.size()==0){
            Map<String,PatrolCarDto> result = new HashMap<>();
            PatrolCarDto patrolCarDto = new PatrolCarDto("0","0","0","0","0","0");
            result.put("赣Axxxx",patrolCarDto);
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
            PatrolCarDto patrolCarDto = new PatrolCarDto();
            patrolCarDto.setOrgName(v.getOrgName());
            patrolCarDto.setOrgCode(v.getOrgCode());
            patrolCarDto.setLongitude(v.getLongitude());
            patrolCarDto.setLatitude(v.getLatitude());
            patrolCarDto.setAngle(v.getAngle());
            patrolCarDto.setStatus(v.getStatus());
            result.put(k,patrolCarDto);
        });*/

        Map<String,PatrolCarDto> result = new HashMap<>();
        PatrolCarDto patrolCarDto = new PatrolCarDto("吉安管理中心","030000011","116.31995637051689","27.960477044132954","45","1");
        result.put("赣A12345",patrolCarDto);
        result.put("赣B12345",patrolCarDto);
        return JsonResult.ok(result);
    }
}
