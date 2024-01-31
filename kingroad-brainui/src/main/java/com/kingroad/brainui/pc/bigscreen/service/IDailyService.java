package com.kingroad.brainui.pc.bigscreen.service;

import com.kingroad.brainui.pc.bigscreen.domain.DailyInfo;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * IDailyService Description
 *
 * @author Alec
 * @date 2024-01-23 14:54
 */
public interface IDailyService {

    /**
     * 日报文件下载
     * @param request req
     * @param response resp
     * @param date 日期
     */
    void download(HttpServletRequest request, HttpServletResponse response, String date);

    DailyInfo getDailyInfo(String date);

    DailyInfo getTodayDaily();

    void saveOrUpdateDailyInfo(String dateStr, boolean isUpdateFlow);
}
