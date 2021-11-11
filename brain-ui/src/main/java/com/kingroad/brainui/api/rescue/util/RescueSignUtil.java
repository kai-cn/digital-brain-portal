package com.kingroad.brainui.api.rescue.util;

import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.TreeMap;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.util.Base64Utils;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;

import com.kingroad.brainui.exception.BusinessException;
import com.kingroad.brainui.resultutils.JsonResult;
import com.kingroad.brainui.utils.MD5Util;

/**
 * 救援API签名工具类
 * 
 * @author waltfe
 * @create 2021年4月6日
 */
public class RescueSignUtil {
	
	public static final String OK = "OK";

	// 参数加密盐
	private static final String SALT = "uroad123";
	// 上传加密秘钥
	private static final String SECRET_KEY = "c7456d777a9c79d55e2f7ef2";

	// 加密实例
	private static Cipher encryptCipher;
	// 解密密实例
	private static Cipher decryptCipher;

	static {
		try {

			// 生成秘钥对象
			byte[] keyBytes = SECRET_KEY.getBytes(StandardCharsets.UTF_8);
			SecretKey key = new SecretKeySpec(keyBytes, "DESede");

			// 获得一个Cipher实例
			encryptCipher = Cipher.getInstance("DESede/ECB/PKCS5Padding");
			// 加载这个加密算法 
			encryptCipher.init(Cipher.ENCRYPT_MODE, key);

			// 获得一个Cipher实例
			decryptCipher = Cipher.getInstance("DESede/ECB/PKCS5Padding");
			// 加载这个解密算法 
			decryptCipher.init(Cipher.DECRYPT_MODE, key);

		} catch (NoSuchAlgorithmException | NoSuchPaddingException | InvalidKeyException e) {
			e.printStackTrace();
		}
	}

	/**
	 * 数据签名
	 * 
	 * @param data
	 * @return
	 */
	private static String dataSign(String data) throws BusinessException {
		try {
			byte[] resultBytes = encryptCipher.doFinal(data.getBytes(StandardCharsets.UTF_8));
			return Base64Utils.encodeToString(resultBytes);
		} catch (IllegalBlockSizeException | BadPaddingException e) {
			throw new BusinessException("上传签名失败", e);
		}
	}

	/**
	 * 参数签名
	 * 
	 * @param param
	 * @param salt
	 * @return
	 * @throws UnsupportedEncodingException
	 */
	private static String paramSign(TreeMap<String, Object> param) throws BusinessException {
		try {
			return MD5Util.encryptHex(JSON.toJSONString(param) + SALT);
		} catch (NoSuchAlgorithmException e) {
			throw new BusinessException("参数签名失败", e);
		}
	}

	/**
	 * 解密
	 * 
	 * @param data
	 * @return
	 */
	private static String decrypt(String data) {
		try {
			byte[] resultBytes = decryptCipher.doFinal(Base64Utils.decodeFromString(data));
			return new String(resultBytes);
		} catch (IllegalBlockSizeException | BadPaddingException e) {
			throw new BusinessException("签名解密失败", e);
		}
	}
	
	/**
	 * 解析结果
	 * @param response
	 * @return
	 */
	public static JsonResult<?> parseResponse(String response) {
		JSONObject result = parseResponseToJsonObject(response);
		if(OK.equalsIgnoreCase(result.getString("status"))) {
			return JsonResult.ok(result.get("data"));
		} else {
			return JsonResult.error(result.getString("msg"));
		}
	}

	/**
	 * 获取签名参数
	 * 
	 * @param param
	 * @return
	 */
	public static String sign(TreeMap<String, Object> param) {
		param.put("sign", paramSign(param));
		return dataSign(JSON.toJSONString(param));
	}
	
	/**
	 * 解密数据生成json对象
	 * @param response
	 * @return
	 */
	public static JSONObject parseResponseToJsonObject(String response) {
		return JSON.parseObject(decrypt(response));
	}

	public static boolean isSuccess(String status) {
		return OK.equals(status);
	}
}
