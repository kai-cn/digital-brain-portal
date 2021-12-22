package com.kingroad.brainui.web.video.util;

import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.TreeMap;
import java.util.stream.Collectors;

import com.alibaba.fastjson.JSON;

import com.kingroad.brainui.exception.BusinessException;
import com.kingroad.brainui.utils.MD5Util;

/**
 * 摄像头服务签名工具类
 * 
 * @author waltfe
 *
 */
public class CameraSignUtils {

	/**
	 * 签名
	 * 
	 * @param header
	 * @param param
	 * @return
	 */
	public static void sign(TreeMap<String, String> header, TreeMap<String, Object> param) {

		StringBuilder builder = new StringBuilder();

		// 头部排序
		List<String> list = header.values().stream().sorted().collect(Collectors.toList());
		list.forEach(str -> builder.append(str.replace("[", "").replace("]", "")).append('&'));

		// 拼接参数
		String jsonStr = JSON.toJSONString(param).replaceAll(" ", "").replaceAll("\n", "");
		builder.append(jsonStr);

		try {
			String sign = MD5Util.encryptHex(builder.toString());
			header.put("signature", sign);
			header.remove("secretKey");
		} catch (NoSuchAlgorithmException e) {
			throw new BusinessException("摄像头服务签名失败!", e);
		}

	}

}
