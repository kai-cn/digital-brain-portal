package com.kingroad.brainui.pc.tollAge.service;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.tollAge.dto.FlowQueryDto;
import com.kingroad.brainui.pc.tollAge.dto.MonthTollFlowDetailDto;
import com.kingroad.brainui.pc.tollAge.dto.TrafficFlowOrg;
import com.kingroad.brainui.pc.tollAge.dto.TrafficFlowOrgForm;
import com.kingroad.brainui.resultutils.JsonResult;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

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

    /**
     * 管理中心异常数据查询
     * @param dto
     * @return
     */
    JsonResult<TrafficFlowOrg> queryOrgData(FlowQueryDto dto);

    /**
     * 管理中心异常数据表单查询
     * @param dto
     * @return
     */
    JsonResult<List<TrafficFlowOrgForm>> queryOrgFormData(FlowQueryDto dto);

    /**
     * 导出管理中心异常收费站/门架数据
     * @param dto
     * @param response
     */
    void exportOrgExcel(FlowQueryDto dto, HttpServletResponse response);

    /**
     * 查询差额差幅字典
     * @return
     */
    JSONArray queryDict();

    /**
     * 查询某月最高流量日期与数值
     * @param monthDate 格式:yyyy-MM
     * @return
     */
    JSONObject queryTopFlowAndDate(String monthDate);

    /**
     * 按日期查询车流量
     * @param dayTime 格式:yyyy-MM-dd
     * @return
     */
    String queryDayFlow(String dayTime);

    /**
     * 选定月份出入口总流量(31日)
     * @param historyMonth 格式:yyyy-MM
     * @return
     */
    JsonResult<MonthTollFlowDetailDto> queryMonthTollFlowDetail(String historyMonth);
}
