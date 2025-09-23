package com.kingroad.brainui.sso.service.impl;

import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.StrUtil;
import com.kingroad.brainui.sso.service.ISsoService;
import com.kingroad.brainui.utils.MD5Util;
import com.kuiren.auth.User;
import com.kuiren.uums.domain.TUser;
import com.kuiren.uums.service.LoginService;
import com.kuiren.uums.service.UserService;
import com.kuiren.uums.util.DESUtil;
import com.mgicode.authorization.service.IAuthTokenService;
import com.mgicode.frame.vo.UserToken;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * SsoServiceImpl Description
 *
 * @author Alec
 * @date 2025-09-22 14:10
 */
@Slf4j
@Service
public class SsoServiceImpl implements ISsoService {

    @Value("${des.secretKey}")
    private String secretKey;

    @Value("${com.kuiren.sso.clientId}")
    private String clientId;

    private final String secretStr = "mTz2cRd26yapwU18RKRghvqWV9dJaNzj";

    @Resource
    private UserService userService;

    @Resource
    private IAuthTokenService tokenManager;

    @Resource
    private LoginService loginService;

    @Override
    public void loginForSso(HttpServletRequest request, HttpServletResponse response, String mobile, String timestamp, String token) {
        response.setCharacterEncoding("UTF-8");
        if(StrUtil.isEmpty(token) || StrUtil.isEmpty(mobile) || StrUtil.isEmpty(timestamp))
        {
            sendError(response, "参数不全！");
            return;
        }else if (!NumberUtil.isNumber(timestamp))
        {
            sendError(response, "时间戳参数无效！");
            return;
        }
        else if (NumberUtil.isNumber(timestamp))
        {
            long time = Long.parseLong(timestamp);
            if(System.currentTimeMillis() - time > 1000 * 60)
            {
                sendError(response, "token已过期！");
                return;
            }
        }

        String secToken = MD5Util.md5(mobile + secretStr + timestamp);
        log.info("secToken:{}", secToken);
        if(!token.equals(secToken))
        {
            sendError(response, "token验证失败！");
            return;
        }

        String mobileNum = mobile;
        if(NumberUtil.isNumber(mobile))
        {
            mobileNum = DESUtil.encrypt(secretKey, mobile);
            log.info("加密后的手机号：{}", mobileNum);
        }else
        {
            log.info("解密后的手机号：{}", DESUtil.decrypt(secretKey, mobile));
        }

        TUser user = userService.selectByPhone(mobileNum);
        if (null == user)
        {
            sendError(response, "未找到用户信息！");
        }else
        {
            if (StringUtils.isEmpty(user.getUserState()) || user.getUserState().equals("USERSTATE_PROHIBIT") || user.getLocking().equals("locking")) {
                sendError(response, "该账号已被禁用或锁定，请联系管理员解除限制");
                return;
            }

            User lgoinUser = loginService.authDealForRMI(user);
            UserToken ut = tokenManager.createToken(user.getId(), lgoinUser, clientId);
            String tokenStr;
            if (ut != null) {
                tokenStr = ut.getToken();
            } else {
                tokenStr = request.getSession().getId();
            }

            String redirectUrl = "http://36.200.20.10:8092/?token=" + tokenStr;
            try {
                response.sendRedirect(redirectUrl);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    private void sendError(HttpServletResponse response, String errorMsg) {
        try {
            response.setContentType("application/json");
            response.getWriter().println(errorMsg);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
