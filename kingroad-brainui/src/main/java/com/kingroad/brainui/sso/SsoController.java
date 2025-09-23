package com.kingroad.brainui.sso;

import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.exception.BusinessException;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.sso.client.IAppLoginService;
import com.kingroad.brainui.sso.dto.AppVersionDto;
import com.kingroad.brainui.sso.dto.SsoDto;
import com.kingroad.brainui.sso.service.ISsoService;
import com.kingroad.brainui.utils.AES_Base64Util;
import com.kuiren.uums.service.impl.LoginServiceImpl;
import com.mgicode.authorization.service.IAuthTokenService;
import com.mgicode.frame.Constants;
import com.mgicode.frame.vo.User;
import com.mgicode.frame.vo.UserToken;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.validation.constraints.NotEmpty;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Base64;
import java.util.Date;

@Api(tags = "验证")
@Slf4j
@Controller
@RequestMapping("sso")
public class SsoController {
    private static final String userkey = "username";

    private static final String tKey = "datetime";

    @Value("${sso.mobile-url}")
    private String url;

    @Value("${sso.mobile-error-url}")
    private String errorUrl;

    @Value("${sso.app-login-client}")
    private String clientId;

    @Value("${sso.redirect-url}")
    private String redirectUrl;

    @Value("${app.android.version}")
    private String androidVersion;

    @Value("${app.android.url}")
    private String androidUrl;

    @Value("${app.ios.version}")
    private String iosVersion;

    @Value("${app.ios.url}")
    private String iosUrl;

    @SuppressWarnings("all")
    @Resource
    private IAppLoginService appLoginService;

    @Resource
    private LoginServiceImpl loginService;

    @Resource
    private IAuthTokenService authTokenService;

    @Resource
    private ISsoService ssoService;

    @GetMapping("getTokenUrl")
    @ResponseBody
    @ApiOperation("token换url")
    public JsonResult<?> checkToken(String token){
        if(StringUtils.isNotEmpty(token)){
            return JsonResult.ok(redirectUrl + "?token=" + token);
        }
        return JsonResult.error("请先登录");
    }

    @PostMapping("mobile")
    @ApiOperation("oa进入验证")
    public String mobile(SsoDto dto) {
        try {
            String userName = AES_Base64Util.decode(dto.getUsername(), userkey);
            String timecode = AES_Base64Util.decode(dto.getT(), tKey);
            Date date = parseDate(timecode);
            if (date == null || date.before(new Date(System.currentTimeMillis() - 5 * 60 * 1000))) {
                return "redirect:" + errorUrl;
            }
            String time = String.valueOf(System.currentTimeMillis());
            UserToken token = authTokenService.createToken(userName, new User(), clientId);

            return "redirect:" + url + "?t=" + time + "&" + Constants.TOKEN + "=" + token.getToken();
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return "redirect:" + errorUrl;
        }
    }

    @GetMapping("login")
    @ResponseBody
    @ApiOperation("app登录验证")
    public JsonResult<?> login(String userName, String password) {
        try {
            JSONObject appLoginResult = checkUser(userName, password);
            String token = appLoginResult.getJSONObject("data").getString("token");
            return JsonResult.ok(token);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return JsonResult.error("登录失败, 请联系开发者");
        }
    }

    /**
     * 验证用户登录
     *
     * @param userName 用户名
     * @param password 密码
     * @throws BusinessException 登录业务异常
     */
    private JSONObject checkUser(String userName, String password) throws BusinessException {
        if (StringUtils.isBlank(userName) || StringUtils.isBlank(password)) {
            throw new BusinessException("登录失败, 请检查用户密码");
        }
        String psw = new String(Base64.getEncoder().encode(password.getBytes()));
        JSONObject appLogin = appLoginService.appLogin(userName, psw, clientId);
        if (!appLogin.getBoolean("success")) {
            throw new BusinessException(appLogin.getString("msg"));
        }
        return appLogin;
    }

    private Date parseDate(String dateStr) throws ParseException {
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
        return format.parse(dateStr);
    }

    @GetMapping("getAppVersion/{appType}")
    @ResponseBody
    @ApiOperation("app版本验证")
    public JsonResult<AppVersionDto> login(@ApiParam(value = "app类型['ios','android']", required = true) @PathVariable("appType") String appType) {
        switch (appType.toLowerCase()) {
            case "ios":
                return JsonResult.ok(new AppVersionDto(iosVersion, iosUrl));
            case "android":
                return JsonResult.ok(new AppVersionDto(androidVersion, androidUrl));
            default:
                return JsonResult.error("未知的app类型");
        }
    }

    @GetMapping("appPhoneSendSms")
    @ResponseBody
    @ApiOperation("发送验证码")
    public JsonResult<?> appPhoneSendSms(@ApiParam(value = "手机号码", required = true) @NotEmpty String phone, @ApiParam(value = "验证码类型[1:登录, 2:修改密码]", required = true) @NotEmpty String type) {
        if (StringUtils.isBlank(phone)) {
            throw new BusinessException("发送验证码失败, 请先输入手机号码");
        }
        JSONObject json = appLoginService.appPhoneSendSms(phone, "2".equals(type) ? "APP_PWD" : "APP_LOGIN", clientId);
        if (!json.getBoolean("success")) {
            throw new BusinessException(json.getString("msg"));
        }
        return JsonResult.ok();
    }

    @GetMapping("appPhoneSendSmsVer")
    @ResponseBody
    @ApiOperation("验证手机和验证码是否匹配")
    public JsonResult<?> appPhoneSendSmsVer(@ApiParam(value = "手机号码", required = true) @NotEmpty String phone, @ApiParam(value = "手机验证码", required = true) @NotEmpty String sendSmsCode) {
        JSONObject json = appLoginService.appPhoneSendSmsVer(phone, sendSmsCode, "APP_PWD", clientId);
        if (!json.getBoolean("success")) {
            throw new BusinessException(json.getString("msg"));
        }
        return JsonResult.ok();
    }

    @GetMapping("appResetPwd")
    @ResponseBody
    @ApiOperation("重置密码")
    public JsonResult<?> appResetPwd(@ApiParam(value = "手机号码", required = true) @NotEmpty String phone, @ApiParam(value = "新密码", required = true) @NotEmpty String newPwd) {
        String pwd = new String(Base64.getEncoder().encode(newPwd.getBytes()));
        JSONObject json = appLoginService.appResetPwd(phone, pwd, pwd, clientId);
        if (!json.getBoolean("success")) {
            throw new BusinessException(json.getString("msg"));
        }
        return JsonResult.ok();
    }

    @GetMapping("phoneLogin")
    @ResponseBody
    @ApiOperation("手机号验证码登录")
    public JsonResult<?> phoneLogin(@ApiParam(value = "手机号码", required = true) @NotEmpty String phone, @ApiParam(value = "手机验证码", required = true) @NotEmpty String sendSmsCode) {
        JSONObject json = appLoginService.appPhoneSendSmsVer(phone, sendSmsCode, "APP_LOGIN", clientId);
        if (!json.getBoolean("success")) {
            throw new BusinessException(json.getString("msg"));
        }
        try {
            return JsonResult.ok(json.getJSONObject("data").getString("token"));
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return JsonResult.error("登录失败, 请联系开发者");
        }
    }

    @ApiOperation("手机号单点登录")
    @RequestMapping(method = {RequestMethod.GET,RequestMethod.POST},value = "loginForSso")
    public void loginForSso(HttpServletRequest request, HttpServletResponse response, String mobile, String timestamp, String token) {
        ssoService.loginForSso(request, response, mobile, timestamp, token);
    }
}
