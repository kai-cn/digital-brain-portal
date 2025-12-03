package com.kingroad.brainui.web.brainFlowRank.service;

import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.web.brainFlowRank.dto.QueryListDto;
import com.kingroad.brainui.web.brainFlowRank.dto.ResultListDto;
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
    JsonResult<List<ResultListDto>> getRealFee(@Validated QueryListDto dto);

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

    /**
     * 高德OD溯源
     * @param param body参数
     * @param isTop 是否前五
     * @return list
     */
    List<JSONObject> getOdFlow(TreeMap<String, Object> param, boolean isTop);

    /**
     * 高德OD拥堵
     * @param param body参数
     * @param isTop 是否前五
     * @return list
     */
    List<JSONObject> getCongestFlow(TreeMap<String, Object> param, boolean isTop, PermissionDto permissionInfo);

    /**
     * 高德OD拥堵溯源
     * @param param
     * @return
     */
    JSONObject getCongestSource(TreeMap<String, Object> param);

}
