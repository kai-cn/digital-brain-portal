package com.kingroad.brainui.pc.tollAge.controller;

import com.kingroad.brainui.pc.cacheEntity.toll.CacheTollCarFlowWeek;
import com.kingroad.brainui.pc.cacheEntity.toll.CacheTollInfo;
import com.kingroad.brainui.pc.cacheEntity.toll.CacheTollYesterdayFee;
import com.kingroad.brainui.pc.tollAge.dto.DayFlow;
import com.kingroad.brainui.pc.tollAge.dto.TollStableDto;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.formula.functions.T;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Api(tags = "收费站弹窗")
@RestController
@RequestMapping("pc/windowToll")
public class WindowTollController {


    @GetMapping("/stableData")
    @ApiOperation("获取固定的数据")
    public JsonResult<TollStableDto> stableData(String tollCode) {

        CacheTollYesterdayFee tollYesterdayFee = RedisCacheConvertUtils.getCacheByKey(tollCode, CacheTollYesterdayFee.class);
        CacheTollCarFlowWeek tollCarFlowWeek = RedisCacheConvertUtils.getCacheByKey(tollCode, CacheTollCarFlowWeek.class);
        CacheTollInfo cacheTollInfo = RedisCacheConvertUtils.getCacheByKey(tollCode, CacheTollInfo.class);

        TollStableDto tollStableDto = new TollStableDto();
        tollStableDto.setCacheTollYesterdayFee(tollYesterdayFee);
        tollStableDto.setCacheTollCarFlowWeek(tollCarFlowWeek);
        tollStableDto.setLEFT_VIDEO_URL(cacheTollInfo.getLEFT_VIDEO_URL());
        tollStableDto.setRIGHT_VIDEO_URL(cacheTollInfo.getRIGHT_VIDEO_URL());

        //以下为测试数据
        CacheTollYesterdayFee tollYesterdayFee1 = new CacheTollYesterdayFee();
        CacheTollCarFlowWeek tollCarFlowWeek1 = new CacheTollCarFlowWeek();
        tollYesterdayFee1.setYesterdayMoney("500000");
        tollYesterdayFee1.setYesterdayETCMoney("400000");
        tollYesterdayFee1.setYesterdayOtherMoney("100000");
        List<DayFlow> carWeekFlow = new ArrayList<>();
        List<DayFlow> truckWeekFlow = new ArrayList<>();
        for (int i = 0; i < 7; i++) {
            DayFlow dayFlow = new DayFlow();
            dayFlow.setDay("2021.12." + 1 + i);
            dayFlow.setFlow(1 + i + "0000");
            carWeekFlow.add(dayFlow);
            dayFlow.setDay("2021.12." + 1 + i);
            dayFlow.setFlow(2 + i + "0000");
            truckWeekFlow.add(dayFlow);
        }
        tollCarFlowWeek1.setCarWeekFlow(carWeekFlow);
        tollCarFlowWeek1.setTruckWeekFlow(truckWeekFlow);

        tollStableDto.setCacheTollCarFlowWeek(tollCarFlowWeek1);
        tollStableDto.setCacheTollYesterdayFee(tollYesterdayFee1);
        tollStableDto.setLEFT_VIDEO_URL("adaidnoqcoqhoq");
        tollStableDto.setRIGHT_VIDEO_URL("adaedjeaicxac");

        return JsonResult.ok(tollStableDto);
    }


//    @GetMapping("/oftenFlushData")
//    public JsonResult<aa> xx() {
//
//        return null;
//    }

}
