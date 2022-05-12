package com.kingroad.brainui.sso.client;

import com.alibaba.fastjson.JSONObject;
import com.dtflys.forest.annotation.Get;
import com.dtflys.forest.annotation.Headers;
import com.dtflys.forest.annotation.Post;
import com.dtflys.forest.annotation.Query;
/**
 * app登录服务
 * @author Qiuchen
 * 2021年9月15日
 */
public interface IAppLoginService {

	/**
	 * 登录
	 * @param body
	 * @return
	 */
	@Headers({ "Connection:close"})
	@Get(url = "${apploginUrl}/appPasswordLogin")
	public JSONObject appLogin(@Query("loginName") String loginName, @Query("passWord") String passWord, @Query("clientId") String clientId);
	
	/**
	 * APP发送短信验证码接口
	 * @param phone 
	 * @param type 登录：APP_LOGIN,忘记密码：APP_PWD）
	 * @param clientId
	 * @return
	 */
	@Headers({ "Connection:close"})
	@Post(url = "${apploginUrl}/appPhoneSendSms")
	public JSONObject appPhoneSendSms(@Query("phone") String phone, @Query("type") String type, @Query("clientId") String clientId);
	
	/**
	 * APP端验证短信码接口
	 * @param phone
	 * @param sendSmsCode 短信验证码
	 * @param type 登录：APP_LOGIN,忘记密码：APP_PWD）
	 * @param clientId
	 * @return
	 */
	@Headers({ "Connection:close"})
	@Post(url = "${apploginUrl}/appPhoneSendSmsVer")
	public JSONObject appPhoneSendSmsVer(@Query("phone") String phone, @Query("sendSmsCode") String sendSmsCode, @Query("type") String type, @Query("clientId") String clientId);
	
	/**
	 * APP端重置密码接口
	 * @param phone
	 * @param newPwd 新密码(base64加密)
	 * @param pNewPwd 确认密码(base64加密)
	 * @param clientId
	 * @return
	 */
	@Headers({ "Connection:close"})
	@Post(url = "${apploginUrl}/appResetPwd")
	public JSONObject appResetPwd(@Query("phone") String phone, @Query("newPwd") String newPwd,  @Query("pNewPwd") String pNewPwd, @Query("clientId") String clientId);
}
