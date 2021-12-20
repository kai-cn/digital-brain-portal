package com.kingroad.brainui.pc.electromechanical.controller;

import com.kingroad.brainui.commons.CacheUtil;
import com.kingroad.brainui.pc.cacheEntity.business.CacheElectromechanical;
import com.kingroad.brainui.pc.cacheEntity.business.inside.EleBreakdownDetailDto;
import com.kingroad.brainui.pc.cacheEntity.business.inside.EleStatisticsDto;
import com.kingroad.brainui.pc.cacheEntity.business.inside.EleTroublePointDto;
import com.kingroad.brainui.pc.electromechanical.dto.ElectromechanicalDto;
import com.kingroad.brainui.pc.electromechanical.dto.PatrolCarDto;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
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
@Api(tags = "机电业务")
@RestController
@RequestMapping("pc/electromechanical")
public class ElectromechanicalController {
    @Autowired
    private CacheUtil cache;

//    @GetMapping("/count")
//    @ApiOperation("机电数据统计")
    public JsonResult<ElectromechanicalDto> getElectromechanical(){
        CacheElectromechanical cache = RedisCacheConvertUtils.getCache(CacheElectromechanical.class);

        ElectromechanicalDto result = new ElectromechanicalDto();
        EleStatisticsDto statistics = cache.getStatistics();
        EleBreakdownDetailDto breakdownDetail = cache.getBreakdownDetail();
        result.setStatistics(statistics);
        result.setBreakdownDetail(breakdownDetail);

        /*EleStatisticsDto statisticsDto = new EleStatisticsDto("97.7%","268","196");
        EleBreakdownDetailDto breakdownDto = new EleBreakdownDetailDto("134","134","134");
        ElectromechanicalDto result = new ElectromechanicalDto(statisticsDto,breakdownDto);*/
        return JsonResult.ok(result);
    }

    @GetMapping("/detail")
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

    @GetMapping("/patrolCar")
    @ApiOperation("机电巡查车辆")
    public JsonResult<List<PatrolCarDto>> getElectromechanicalCar(){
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

        List<PatrolCarDto> result = new ArrayList<>();
        PatrolCarDto patrolCarDto = new PatrolCarDto("赣A9999","吉安管理中心","030000011","116.31995637051689","27.960477044132954","45","1");
        PatrolCarDto patrolCarDto2 = new PatrolCarDto("赣A8888","吉安管理中心","030000011","116.31995637051689","27.960477044132954","45","1");
        result.add(patrolCarDto);
        result.add(patrolCarDto2);
        return JsonResult.ok(result);
    }
}
