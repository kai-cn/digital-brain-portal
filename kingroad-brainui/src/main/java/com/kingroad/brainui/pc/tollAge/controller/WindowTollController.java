package com.kingroad.brainui.pc.tollAge.controller;

import com.kingroad.brainui.pc.cacheEntity.toll.*;
import com.kingroad.brainui.pc.tollAge.dto.DayFlowDto;
import com.kingroad.brainui.pc.tollAge.dto.TollLaneDto;
import com.kingroad.brainui.pc.tollAge.dto.TollOftenFlushDataDto;
import com.kingroad.brainui.pc.tollAge.dto.TollStableDto;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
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
        List<DayFlowDto> carWeekFlow = new ArrayList<>();
        List<DayFlowDto> truckWeekFlow = new ArrayList<>();
        for (int i = 0; i < 7; i++) {
            DayFlowDto dayFlowDto = new DayFlowDto();
            dayFlowDto.setDay("2021.12." + 1 + i);
            dayFlowDto.setFlow(1 + i + "0000");
            carWeekFlow.add(dayFlowDto);
            dayFlowDto.setDay("2021.12." + 1 + i);
            dayFlowDto.setFlow(2 + i + "0000");
            truckWeekFlow.add(dayFlowDto);
        }
        tollCarFlowWeek1.setCarWeekFlow(carWeekFlow);
        tollCarFlowWeek1.setTruckWeekFlow(truckWeekFlow);

        tollStableDto.setCacheTollCarFlowWeek(tollCarFlowWeek1);
        tollStableDto.setCacheTollYesterdayFee(tollYesterdayFee1);
        tollStableDto.setLEFT_VIDEO_URL("adaidnoqcoqhoq");
        tollStableDto.setRIGHT_VIDEO_URL("adaedjeaicxac");

        return JsonResult.ok(tollStableDto);
    }


    @GetMapping("/oftenFlushData")
    public JsonResult<TollOftenFlushDataDto> getTollOftenFlushData(String tollCode) {
        TollOftenFlushDataDto tollOftenFlushDataDto = new TollOftenFlushDataDto();

        CacheTollInfo tollInfo = RedisCacheConvertUtils.getCacheByKey(tollCode, CacheTollInfo.class);
        CacheTollLaneStatus cacheByKey = RedisCacheConvertUtils.getCacheByKey(tollCode, CacheTollLaneStatus.class);
        List<TollLaneDto> lanes = cacheByKey.getTollCode();
        CacheTollInAndOutFlow carFlow = RedisCacheConvertUtils.getCacheByKey(tollCode, CacheTollInAndOutFlow.class);

        //以下为测试数据
        tollInfo.setSECTION_NAME("吉安");
        tollInfo.setTOLLGATE_CODE("G1517360310040");
        tollInfo.setRIGHT_VIDEO_TYPE("1");
        tollInfo.setSTATION_CODE("3611804");
        tollInfo.setLANECOUNT("5");
        tollInfo.setOUT_LANE_CLOSE_NUMBER("0");
        tollInfo.setIN_LANE_OPEN_NUMBER("2");
        tollInfo.setOUT_LANE_OPEN_NUMBER("3");
        tollInfo.setLEFT_VIDEO_URL("c0df1925aa21421f9266de21dd192609");
        tollInfo.setTOLLGATE_NAME("");
        tollInfo.setRIGHT_VIDEO_URL("2e79ee57226d4af8ad8b598ad32a1212");
        tollInfo.setLEFT_VIDEO_TYPE("1");
        tollInfo.setIN_LANE_CLOSE_NUMBER("0");
        tollInfo.setORGCODE("020110016");
        tollInfo.setORGNAME("南昌东管理中心");
        tollInfo.setDURATION("40分钟");


        int ETCLaneNumber = 0;
        int mixtureLaneNumber = 0;
        int MTCLaneNumber = 0;

        for (TollLaneDto toll : lanes) {
            String type = toll.getLANE_TYPE();
            switch (type) {
                case "ETC车道":
                    ETCLaneNumber++;
                    break;
                case "混合车道":
                    mixtureLaneNumber++;
                    break;
                case "MTC车道":
                    MTCLaneNumber++;
                    break;
            }
        }

        tollOftenFlushDataDto.setInLaneOpenNumber(tollInfo.getIN_LANE_OPEN_NUMBER());
        tollOftenFlushDataDto.setInLaneCloseNumber(tollInfo.getIN_LANE_CLOSE_NUMBER());
        tollOftenFlushDataDto.setOutLaneOpenNumber(tollInfo.getOUT_LANE_OPEN_NUMBER());
        tollOftenFlushDataDto.setOutLaneCloseNumber(tollInfo.getOUT_LANE_CLOSE_NUMBER());
        tollOftenFlushDataDto.setLanesList(lanes);
        tollOftenFlushDataDto.setETCLaneNumber(Integer.toString(ETCLaneNumber));
        tollOftenFlushDataDto.setMixtureLaneNumber(Integer.toString(mixtureLaneNumber));
        tollOftenFlushDataDto.setMTCLaneNumber(Integer.toString(MTCLaneNumber));
        tollOftenFlushDataDto.setCacheTollInAndOutFlow(carFlow);
        return JsonResult.ok(tollOftenFlushDataDto);
    }

}
