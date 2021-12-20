//package com.kingroad.brainui.pc.electromechanical.controller;
//
//import com.kingroad.brainui.commons.CacheUtil;
//import com.kingroad.brainui.pc.cacheEntity.business.CacheElectromechanical;
//import com.kingroad.brainui.pc.cacheEntity.business.inside.EleBreakdownDetailDto;
//import com.kingroad.brainui.pc.cacheEntity.business.inside.EleStatisticsDto;
//import com.kingroad.brainui.pc.electromechanical.dto.ElectromechanicalDto;
//import com.kingroad.brainui.resultutils.JsonResult;
//import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
//import io.swagger.annotations.Api;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//@Slf4j
//@Api(tags = "机电业务")
//@RestController
//@RequestMapping("pc/electromechanical")
//public class ElectromechanicalController {
//    @Autowired
//    private CacheUtil cache;
//
////    @GetMapping("/count")
////    @ApiOperation("机电数据统计")
//    public JsonResult<ElectromechanicalDto> getElectromechanical(){
//        CacheElectromechanical cache = RedisCacheConvertUtils.getCache(CacheElectromechanical.class);
//
//        ElectromechanicalDto result = new ElectromechanicalDto();
//        EleStatisticsDto statistics = cache.getStatistics();
//        EleBreakdownDetailDto breakdownDetail = cache.getBreakdownDetail();
//        result.setStatistics(statistics);
//        result.setBreakdownDetail(breakdownDetail);
//
//        /*EleStatisticsDto statisticsDto = new EleStatisticsDto("97.7%","268","196");
//        EleBreakdownDetailDto breakdownDto = new EleBreakdownDetailDto("134","134","134");
//        ElectromechanicalDto result = new ElectromechanicalDto(statisticsDto,breakdownDto);*/
//        return JsonResult.ok(result);
//    }
//
//}
