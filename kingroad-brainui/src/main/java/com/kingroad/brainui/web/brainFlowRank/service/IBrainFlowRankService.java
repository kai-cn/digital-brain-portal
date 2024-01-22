package com.kingroad.brainui.web.brainFlowRank.service;

import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.web.brainFlowRank.dto.QueryListDto;
import com.kingroad.brainui.web.brainFlowRank.dto.ResultListDto;
import com.kingroad.brainui.web.brief.dto.QueryFeeDto;
import org.springframework.validation.annotation.Validated;

import java.util.List;
import java.util.TreeMap;

/**
 * IBrainFlowRankService Description
 *
 * @author Alec
 * @date 2024-01-17 14:44
 */
public interface IBrainFlowRankService {

    JsonResult<List<ResultListDto>> sendPostGetList(TreeMap<String, Object> param, String methodName, String msg, Boolean order, Boolean top);

    /**
     * 更多实得收费
     * @param dto
     * @return
     */
    JsonResult<List<ResultListDto>> getRealFee(@Validated QueryFeeDto dto);

    /**
     * 路段详情
     * @param dto dto
     * @return json
     */
    List<ResultListDto> getSectionDetail(QueryListDto dto);

    /**
     * 处理路段管辖范围
     * @param json
     * @return
     */
    JSONObject getSectionRange(JSONObject json);
}
