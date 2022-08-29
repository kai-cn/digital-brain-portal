package com.kingroad.brainui.pc.bridge.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.pc.bridge.dto.AxleTableDto;
import com.kingroad.brainui.pc.bridge.dto.CacheWeighDataList;
import com.kingroad.brainui.pc.bridge.dto.CacheWeighDataRatio;
import com.kingroad.brainui.pc.bridge.dto.CacheWeighTrafficFlow;
import com.kingroad.brainui.pc.bridge.service.IBridgeService;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * BridgeServiceImpl Description
 *
 * @author 59986
 * @date 2022-08-29 10:27
 */
@Service
public class BridgeServiceImpl implements IBridgeService {

    @Override
    public CacheWeighTrafficFlow getTrafficFlow(String bridgeCode) {
        CacheWeighTrafficFlow cacheWeighTrafficFlow =
                RedisCacheConvertUtils.getCacheWithSuffix(() -> RedisCacheConvertUtils.getCache(CacheWeighTrafficFlow.class),
                        ":" + bridgeCode);
        return cacheWeighTrafficFlow;
    }

    @Override
    public CacheWeighDataRatio getDataRatio(String bridgeCode) {
        CacheWeighDataRatio ratio =
                RedisCacheConvertUtils.getCacheWithSuffix(() -> RedisCacheConvertUtils.getCache(CacheWeighDataRatio.class),
                        ":" + bridgeCode);
        if(null != ratio)
        {
            List<AxleTableDto> axleNumTable = ratio.getAxleNumTable();
            if(CollectionUtil.isNotEmpty(axleNumTable))
            {
                axleNumTable.sort(Comparator.comparingInt(AxleTableDto::getAxleNum));
                List<String> axleNumList = new ArrayList<>();
                List<Integer> totalNumList = new ArrayList<>();
                List<Integer> overloadNumList = new ArrayList<>();
                List<String> overloadRadioList = new ArrayList<>();
                List<String> maxLoadRateList = new ArrayList<>();
                List<Integer> loadRate50UpList = new ArrayList<>();
                for (AxleTableDto axleTableDto : axleNumTable) {
                    axleNumList.add(axleTableDto.getAxleNum() + "轴");
                    totalNumList.add(axleTableDto.getTotalNum());
                    overloadNumList.add(axleTableDto.getOverloadNum());
                    overloadRadioList.add(axleTableDto.getOverloadRadio());
                    maxLoadRateList.add(axleTableDto.getMaxLoadRate());
                    loadRate50UpList.add(axleTableDto.getLoadRate50Up());
                }
                List<Object> yList = new ArrayList<>();
                yList.add(totalNumList);
                yList.add(overloadNumList);
                yList.add(overloadRadioList);
                yList.add(maxLoadRateList);
                yList.add(loadRate50UpList);

                JSONObject lineObj = new JSONObject();
                lineObj.put("xAxis", axleNumList);
                lineObj.put("yAxis", yList);

                ratio.setLineJson(lineObj);
            }
        }
        return ratio;
    }

    @Override
    public List<CacheWeighDataList> getDataList(String bridgeCode) {
        List<CacheWeighDataList> list =
                RedisCacheConvertUtils.getCacheWithSuffix(() -> RedisCacheConvertUtils.getJsonByListCache(CacheWeighDataList.class),
                        ":" + bridgeCode);
        return list;
    }

}
