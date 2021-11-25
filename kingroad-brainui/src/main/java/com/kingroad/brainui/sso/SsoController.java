package com.kingroad.brainui.sso;

import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Base64;
import java.util.Date;

import javax.validation.constraints.NotEmpty;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.alibaba.fastjson.JSONObject;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import com.kingroad.brainui.config.sign.SignProperty;
import com.kingroad.brainui.exception.BusinessException;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.sso.client.IAppLoginService;
import com.kingroad.brainui.sso.dto.AppVersionDto;
import com.kingroad.brainui.sso.dto.SsoDto;
import com.kingroad.brainui.utils.AES_Base64Util;
import com.kingroad.brainui.utils.MD5Util;

@Api(tags = "验证")
@Slf4j
@Controller
@RequestMapping("sso")
public class SsoController {
	
	@Autowired
	private SignProperty signProperty;

	private String userkey = "username";
	
	private String tKey = "datetime";
	
	@Value("${sso.mobile-url}")
	private String url;
	
	@Value("${sso.mobile-error-url}")
	private String errorUrl;
	
	@Value("${sso.app-login-client}")
	private String clientId;


	@Value("${app.android.version}")
	private String androidVersion;

	@Value("${app.android.url}")
	private String androidUrl;

	@Value("${app.ios.version}")
	private String iosVersion;

	@Value("${app.ios.url}")
	private String iosUrl;
	
	@Autowired
	private IAppLoginService appLoginService;
	
	@PostMapping("mobile")
	@ApiOperation("oa进入验证")
	public String mobile(SsoDto dto) {
		try {
			AES_Base64Util.decode(dto.getUsername(), userkey);
			String timecode = AES_Base64Util.decode(dto.getT(), tKey);
			Date date = parseDate(timecode);
			if(date == null || date.before(new Date(System.currentTimeMillis() - 5 * 60 *1000))) {
				return "redirect:" + errorUrl;
			}
			String time = String.valueOf(System.currentTimeMillis());
			String sign = MD5Util.encryptHex(time + signProperty.getSalt());
			return "redirect:" + url + "?t="+time+"&sign="+sign;
		} catch (Exception e) {
			e.printStackTrace();
			return "redirect:" + errorUrl;
		}
	}
	
	@GetMapping("login")
	@ResponseBody
	@ApiOperation("app登录验证")
	public JsonResult<?> login(String userName, String password){
		try {
			checkUser(userName, password);
			return JsonResult.ok(userName + "&" + MD5Util.encryptHex(userName + signProperty.getSalt()));
		} catch (Exception e) {
			e.printStackTrace();
			return JsonResult.error("登录失败, 请联系开发者");
		}
	}
	
	@GetMapping("getTokenUrl")
	@ResponseBody
	@ApiOperation("token换url")
	public JsonResult<?> checkToken(String token){
		int indexOf = token.indexOf("&");
		if(indexOf < 0) {
			return JsonResult.error("请先登录");
		}
		String userName = token.substring(0, indexOf);
		String aes = token.substring(indexOf + 1);
		try {
			String decode = MD5Util.encryptHex(userName + signProperty.getSalt());
			if(aes.equals(decode)) {
				String time = String.valueOf(System.currentTimeMillis());
				String sign = MD5Util.encryptHex(time + signProperty.getSalt());
				return JsonResult.ok(url + "?t="+time+"&sign="+sign+"&webview=true");
			}
			return JsonResult.error("请先登录");
		} catch (Exception e) {
			log.error(e.getMessage());
			return JsonResult.error("请先登录");
		}
	}
	
	/**
	 * 验证用户登录
	 * @param userName
	 * @param password
	 * @throws UnsupportedEncodingException 
	 */
	private void checkUser(String userName, String password) throws UnsupportedEncodingException {
		if(StringUtils.isBlank(userName) || StringUtils.isBlank(password)) {
			throw new BusinessException("登录失败, 请检查用户密码");
		}
		String psw = new String(Base64.getEncoder().encode(password.getBytes()));
		JSONObject appLogin = appLoginService.appLogin(userName, psw, clientId);
		if(!appLogin.getBoolean("success")) {
			throw new BusinessException(appLogin.getString("msg"));
		}
	}

	private Date parseDate(String dateStr) throws ParseException {
		SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
		return format.parse(dateStr);
	}

/*	public static void main(String[] args) throws NoSuchAlgorithmException {
		String time = String.valueOf(System.currentTimeMillis());
		String sign = MD5Util.encryptHex(time + "1x401lc91h5==cl+");
		System.out.println("?t="+time+"&sign="+sign);
	}*/

	@GetMapping("getAppVersion/{appType}")
	@ResponseBody
	@ApiOperation("app版本验证")
	public JsonResult<AppVersionDto> login(@ApiParam(value = "app类型['ios','android']", required = true) @PathVariable("appType") String appType){
		switch (appType.toLowerCase()) {
			case "ios" :
				return JsonResult.ok( new AppVersionDto(iosVersion,iosUrl));
			case "android" :
				return JsonResult.ok( new AppVersionDto(androidVersion,androidUrl));
			default:
				return JsonResult.error("未知的app类型");
		}
	}
	
	@GetMapping("appPhoneSendSms")
	@ResponseBody
	@ApiOperation("发送验证码")
	public JsonResult<?> appPhoneSendSms(@ApiParam(value = "手机号码", required = true) @NotEmpty String phone, @ApiParam(value = "验证码类型[1:登录, 2:修改密码]", required = true) @NotEmpty String type){
		if(StringUtils.isBlank(phone)) {
			throw new BusinessException("发送验证码失败, 请先输入手机号码");
		}
		JSONObject json = appLoginService.appPhoneSendSms(phone, "2".equals(type) ? "APP_PWD" : "APP_LOGIN", clientId);
		if(!json.getBoolean("success")) {
			throw new BusinessException(json.getString("msg"));
		}
		return JsonResult.ok();
	}
	
	@GetMapping("appPhoneSendSmsVer")
	@ResponseBody
	@ApiOperation("验证手机和验证码是否匹配")
	public JsonResult<?> appPhoneSendSmsVer(@ApiParam(value = "手机号码", required = true) @NotEmpty String phone, @ApiParam(value = "手机验证码", required = true) @NotEmpty String sendSmsCode){
		JSONObject json = appLoginService.appPhoneSendSmsVer(phone, sendSmsCode, "APP_PWD", clientId);
		if(!json.getBoolean("success")) {
			throw new BusinessException(json.getString("msg"));
		}
		return JsonResult.ok();
	}
	
	@GetMapping("appResetPwd")
	@ResponseBody
	@ApiOperation("重置密码")
	public JsonResult<?> appResetPwd(@ApiParam(value = "手机号码", required = true) @NotEmpty String phone, @ApiParam(value = "新密码", required = true) @NotEmpty String newPwd){
		String pwd = new String(Base64.getEncoder().encode(newPwd.getBytes()));
		JSONObject json = appLoginService.appResetPwd(phone, pwd, pwd, clientId);
		if(!json.getBoolean("success")) {
			throw new BusinessException(json.getString("msg"));
		}
		return JsonResult.ok();
	}
	
	@GetMapping("phoneLogin")
	@ResponseBody
	@ApiOperation("手机号验证码登录")
	public JsonResult<?> phoneLogin(@ApiParam(value = "手机号码", required = true) @NotEmpty String phone, @ApiParam(value = "手机验证码", required = true) @NotEmpty String sendSmsCode){
		JSONObject json = appLoginService.appPhoneSendSmsVer(phone, sendSmsCode, "APP_LOGIN", clientId);
		if(!json.getBoolean("success")) {
			throw new BusinessException(json.getString("msg"));
		}
		try {
			return JsonResult.ok(phone + "&" + MD5Util.encryptHex(phone + signProperty.getSalt()));
		} catch (NoSuchAlgorithmException e) {
			e.printStackTrace();
			return JsonResult.error("登录失败, 请联系开发者");
		}
	}
}
