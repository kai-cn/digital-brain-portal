package com.kingroad.brainui.pc.tollAge.controller;

import com.kingroad.brainui.pc.cacheEntity.basics.TollYdBdCache;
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

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Slf4j
@Api(tags = "收费站弹窗")
@RestController
@RequestMapping("pc/windowToll")
public class WindowTollController {


    @GetMapping("/stableData")
    @ApiOperation("获取固定的数据")
    public JsonResult<TollStableDto> stableData(String tollCode) {

//        CacheTollYesterdayFee tollYesterdayFee = RedisCacheConvertUtils.getCacheByKey(tollCode, CacheTollYesterdayFee.class);
        CacheTollCarFlowWeek tollCarFlowWeek = RedisCacheConvertUtils.getCacheByKey(tollCode, CacheTollCarFlowWeek.class);
        CacheTollInfo cacheTollInfo = RedisCacheConvertUtils.getCacheByKey(tollCode, CacheTollInfo.class);


        //以下为测试数据
        CacheTollYesterdayFee tollYesterdayFee1 = new CacheTollYesterdayFee();
        tollYesterdayFee1.setYesterdayMoney(new BigDecimal("500000"));
        tollYesterdayFee1.setYesterdayETCMoney(new BigDecimal("400000"));
        tollYesterdayFee1.setYesterdayOtherMoney(new BigDecimal("100000"));

        TollStableDto tollStableDto = new TollStableDto();
        tollStableDto.setCacheTollYesterdayFee(tollYesterdayFee1);
//        tollStableDto.setCacheTollCarFlowWeek(tollCarFlowWeek);
        tollStableDto.setLeftVideoUrl(cacheTollInfo.getLEFT_VIDEO_URL());
        tollStableDto.setRightVideoUrl(cacheTollInfo.getRIGHT_VIDEO_URL());



        String[] time = new String[7];
        String[] carFlow = new String[7];
        String[] truckFlow = new String[7];
        for (int i = 0; i < 7; i++) {
            time[i] = "2021.12." + 1 + i;
            carFlow[i] = 2 + i + "0000";
            truckFlow[i] = 1 + i + "0000";
        }

        tollStableDto.setTime(time);
        tollStableDto.setCarFlow(carFlow);
        tollStableDto.setTruckFlow(truckFlow);
        tollStableDto.setTollName("拿山站");
        tollStableDto.setOrgName("南昌西管理中心");
//        tollStableDto.setCacheTollYesterdayFee(tollYesterdayFee1);
        tollStableDto.setLeftVideoUrl("c0df1925aa21421f9266de21dd192609");
        tollStableDto.setRightVideoUrl("2e79ee57226d4af8ad8b598ad32a1212");

        return JsonResult.ok(tollStableDto);
    }


    @GetMapping("/oftenFlushData")
    @ApiOperation("获取频繁刷新的数据")
    public JsonResult<TollOftenFlushDataDto> getTollOftenFlushData(String tollCode) {
        TollOftenFlushDataDto tollOftenFlushDataDto = new TollOftenFlushDataDto();

//        CacheTollInfo tollInfo = RedisCacheConvertUtils.getCacheByKey(tollCode, CacheTollInfo.class);
        CacheTollLaneStatus cacheByKey = RedisCacheConvertUtils.getCacheByKey(tollCode, CacheTollLaneStatus.class);
//        List<TollLaneDto> lanes = cacheByKey.getTollCode();
        List<TollLaneDto> lanes = new ArrayList<>();
        CacheTollInAndOutFlow carFlow = RedisCacheConvertUtils.getCacheByKey(tollCode, CacheTollInAndOutFlow.class);
        Map<String, TollYdBdCache> ydBdCacheMap = RedisCacheConvertUtils.getCacheToMap(TollYdBdCache.class);

        CacheTollInfo tollInfo = new CacheTollInfo();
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
        tollInfo.setDURATION("");


        TollLaneDto tollLaneDto = new TollLaneDto();
        tollLaneDto.setLaneStatus("0");
        tollLaneDto.setLaneType("ETC车道");
        tollLaneDto.setType("1");
        tollLaneDto.setShowLaneCode("001");
        tollLaneDto.setLaneFlow("103");
        lanes.add(tollLaneDto);
        TollLaneDto tollLaneDto1 = new TollLaneDto();
        tollLaneDto1.setLaneStatus("0");
        tollLaneDto1.setLaneType("MTC车道");
        tollLaneDto1.setType("3");
        tollLaneDto1.setShowLaneCode("002");
        tollLaneDto1.setLaneFlow("135");
        lanes.add(tollLaneDto1);
        TollLaneDto tollLaneDto2 = new TollLaneDto();
        tollLaneDto2.setLaneStatus("0");
        tollLaneDto2.setLaneType("ETC车道");
        tollLaneDto2.setType("1");
        tollLaneDto2.setShowLaneCode("101");
        tollLaneDto2.setLaneFlow("163");
        lanes.add(tollLaneDto2);
        TollLaneDto tollLaneDto3 = new TollLaneDto();
        tollLaneDto3.setLaneStatus("0");
        tollLaneDto3.setLaneType("ETC车道");
        tollLaneDto3.setType("1");
        tollLaneDto3.setShowLaneCode("102");
        tollLaneDto3.setLaneFlow("123");
        lanes.add(tollLaneDto3);
        TollLaneDto tollLaneDto4 = new TollLaneDto();
        tollLaneDto4.setLaneStatus("0");
        tollLaneDto4.setLaneType("混合车道");
        tollLaneDto4.setType("2");
        tollLaneDto4.setShowLaneCode("103");
        tollLaneDto4.setLaneFlow("191");
        lanes.add(tollLaneDto4);

        int ETCLaneNumber = 0;
        int mixtureLaneNumber = 0;
        int MTCLaneNumber = 0;

        for (TollLaneDto toll : lanes) {
            String type = toll.getLaneType();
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

        if (ydBdCacheMap.isEmpty()) {
            tollOftenFlushDataDto.setYdType("1");
            tollOftenFlushDataDto.setDirection("");
            tollOftenFlushDataDto.setDuration("");
            tollOftenFlushDataDto.setLength("");
        }

        CacheTollInAndOutFlow cacheTollInAndOutFlow = new CacheTollInAndOutFlow();
        cacheTollInAndOutFlow.setInCarFlow("477");
        cacheTollInAndOutFlow.setOutCarFlow("248");
        cacheTollInAndOutFlow.setInCarFlowRank("135");
        cacheTollInAndOutFlow.setOutCarFlowRank("246");

        tollOftenFlushDataDto.setInLaneOpenNumber(tollInfo.getIN_LANE_OPEN_NUMBER());
        tollOftenFlushDataDto.setInLaneCloseNumber(tollInfo.getIN_LANE_CLOSE_NUMBER());
        tollOftenFlushDataDto.setOutLaneOpenNumber(tollInfo.getOUT_LANE_OPEN_NUMBER());
        tollOftenFlushDataDto.setOutLaneCloseNumber(tollInfo.getOUT_LANE_CLOSE_NUMBER());
        tollOftenFlushDataDto.setLanesList(lanes);
        tollOftenFlushDataDto.setEtcLaneNumber(Integer.toString(ETCLaneNumber));
        tollOftenFlushDataDto.setMixtureLaneNumber(Integer.toString(mixtureLaneNumber));
        tollOftenFlushDataDto.setMtcLaneNumber(Integer.toString(MTCLaneNumber));
        tollOftenFlushDataDto.setCacheTollInAndOutFlow(cacheTollInAndOutFlow);
        return JsonResult.ok(tollOftenFlushDataDto);
    }

}
