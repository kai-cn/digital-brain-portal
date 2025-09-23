package com.kingroad.brainui.sso.service;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * ISsoService Description
 *
 * @author Alec
 * @date 2025-09-22 14:08
 */
public interface ISsoService {

    /**
     * 登录
     *
     * @param request 请求
     * @param response 响应
     * @param mobile 手机号
     * @param timestamp 时间戳
     * @param token token
     */
    void loginForSso(HttpServletRequest request, HttpServletResponse response, String mobile, String timestamp, String token);
}
