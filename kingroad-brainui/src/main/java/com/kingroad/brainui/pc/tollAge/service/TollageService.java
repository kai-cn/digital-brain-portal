package com.kingroad.brainui.pc.tollAge.service;

import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.tollAge.dto.FlowQueryDto;
import com.kingroad.brainui.resultutils.JsonResult;

import javax.servlet.http.HttpServletResponse;

public interface TollageService {

    /**
     * 表单数据查询
     * @param permissionInfo
     * @param dto
     * @param pageSize
     * @param pageNum
     * @return
     */
    JsonResult<JSONObject> queryFlowFormData(PermissionDto permissionInfo, FlowQueryDto dto, Integer pageSize, Integer pageNum);

    /**
     * 导出数据到Excel
     * @param permissionInfo
     * @param dto
     * @param response
     */
    void exportExcel(PermissionDto permissionInfo, FlowQueryDto dto, HttpServletResponse response);
}
