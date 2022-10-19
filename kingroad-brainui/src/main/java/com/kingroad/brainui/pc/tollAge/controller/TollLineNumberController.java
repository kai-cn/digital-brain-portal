package com.kingroad.brainui.pc.tollAge.controller;

import com.kingroad.brainui.pc.cacheEntity.toll.CacheTollInfo;
import com.kingroad.brainui.pc.cacheEntity.toll.TollCache;
import com.kingroad.brainui.pc.tollAge.dto.TollLaneDto;
import com.kingroad.brainui.pc.tollAge.dto.TollOftenFlushDataDto;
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
import java.util.Map;

@Slf4j
@Api(tags = "收费站弹窗")
@RestController
@RequestMapping("pc/lineNumber")
public class TollLineNumberController {

    @Deprecated
    @GetMapping("/getDifLineNumToll")
    @ApiOperation("获取车道总数量对应不上的收费站（已废弃）")
    public JsonResult<List<String>> getTollOftenFlushData() {

        Map<String, TollCache> cacheMap = RedisCacheConvertUtils.getCacheToMap(TollCache.class);
        //获取收费站详细信息
        Map<String, CacheTollInfo> cacheToMap = RedisCacheConvertUtils.getCacheToMap(CacheTollInfo.class);
        //获取收费站车道信息
        Map<String, List<TollLaneDto>> tollLineMap = RedisCacheConvertUtils.getCacheListToMap(TollLaneDto.class);

        for (String k : tollLineMap.keySet()) {
            List<TollLaneDto> laneDtos = tollLineMap.get(k);
            List<TollLaneDto> laneDtos1 = new ArrayList<>();
            laneDtos.forEach(l -> {
                if (!l.getLaneType().equals("土建车道")) {
                    laneDtos1.add(l);
                }
            });
            tollLineMap.put(k,laneDtos1);
        }

        List<String> errorNum = new ArrayList<>();
        for (String k : cacheMap.keySet()) {
            CacheTollInfo cacheTollInfo = cacheToMap.get(k);
            int lineCount = Integer.parseInt(cacheTollInfo.getInLaneCloseNumber()) + Integer.parseInt(cacheTollInfo.getInLaneOpenNumber())
                    + Integer.parseInt(cacheTollInfo.getOutLaneCloseNumber()) + Integer.parseInt(cacheTollInfo.getOutLaneOpenNumber());
            if (lineCount != tollLineMap.get(k).size()) {
                errorNum.add(cacheMap.get(k).getTollName());
            }
        }

        return JsonResult.ok(errorNum);
    }
}
