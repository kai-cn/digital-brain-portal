package com.kingroad.brainui.utils;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import org.springframework.util.Base64Utils;

/**
 * MD5工具类
 * @author waltfe
 * @date 2021年4月8日
 */
public class MD5Util {

	public static String encryptHex(String param) throws NoSuchAlgorithmException {
		MessageDigest md = MessageDigest.getInstance("MD5");
		StringBuilder sb = new StringBuilder();
		for (byte item : md.digest(param.getBytes(StandardCharsets.UTF_8))) {
			sb.append(Integer.toHexString((item & 0xFF) | 0x100), 1, 3);
		}
		return sb.toString();
	}
	
	public static String encryptBase64(String param) throws NoSuchAlgorithmException {
		MessageDigest md = MessageDigest.getInstance("MD5");
		byte[] bytes = md.digest(param.getBytes(StandardCharsets.UTF_8));
		return Base64Utils.encodeToString(bytes);
	}

	public static String encryptHexStr(String param) {
		try {
			MessageDigest md = MessageDigest.getInstance("MD5");
			byte[] messageDigest = md.digest(param.getBytes());
			StringBuilder hexString = new StringBuilder();
			for (byte b : messageDigest) {
				hexString.append(String.format("%02x", b));
			}
			return hexString.toString();
		} catch (NoSuchAlgorithmException e) {
			throw new RuntimeException(e);
		}
	}

	public static String md5(String str) {
		StringBuilder sbr = new StringBuilder();
		try {
			MessageDigest md = MessageDigest.getInstance("MD5");
			md.update(str.getBytes(StandardCharsets.UTF_8));

			String temp;
			for (byte b : md.digest()) {
				temp = Integer.toHexString(b & 0xFF);
				if (temp.length() == 1) {
					sbr.append("0");
				}
				sbr.append(temp);
			}
		} catch (NoSuchAlgorithmException e) {
			throw new RuntimeException(e);
		}
		return sbr.toString();
	}
}
