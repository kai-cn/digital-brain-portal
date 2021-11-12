package com.kingroad.brainui.config.sign;

import java.io.ByteArrayOutputStream;
import java.security.NoSuchAlgorithmException;
import java.util.TreeSet;

import javax.servlet.ServletInputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import com.alibaba.fastjson.JSON;

import com.kingroad.brainui.exception.BusinessException;
import com.kingroad.brainui.utils.MD5Util;

@Component
public class SignInterceptor implements HandlerInterceptor {

	@Autowired
	private SignProperty signProperty;

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
			throws Exception {

		if (!signProperty.isActive()) {
			return true;
		}
		// 获取签名
		String sign = request.getHeader("sign");
		affirm(StringUtils.isNotEmpty(sign), "签名验证不通过!");

		
		TreeSet<String> keys = new TreeSet<>();

		switch (request.getMethod().toUpperCase()) {
		case "GET":
		case "DELETE":
			keys.addAll(request.getParameterMap().keySet());
			break;
		default:
			ServletInputStream ips = request.getInputStream();
			ByteArrayOutputStream ops = null;
			try {
				ops = new ByteArrayOutputStream();
				byte[] bytes = new byte[2048];
				int length;
				while ((length = ips.read(bytes)) != -1) {
					ops.write(bytes, 0, length);
				}
				keys.addAll(JSON.parseObject(ops.toString()).keySet());
			} finally {
				IOUtils.closeQuietly(ops);
			}
			break;
		}

		// 校验签名
		checkSign(keys, sign);

		return true;

	}

	// 校验签名
	private void checkSign(TreeSet<String> keys, String sign) throws BusinessException {

		// 安排续生成字符串
		StringBuilder builder = new StringBuilder();
		keys.forEach(builder::append);
		try {
			String result = MD5Util.encryptHex(builder.toString() + signProperty.getSalt());
			affirm(result.equals(sign), "签名验证不通过!");
		} catch (NoSuchAlgorithmException e) {
			throw new BusinessException("签名验证异常!", e);
		}

	}

	// 断言
	private static void affirm(boolean flag, String errorMsg) {
		if (!flag) {
			throw new BusinessException(errorMsg);
		}
	}

}
