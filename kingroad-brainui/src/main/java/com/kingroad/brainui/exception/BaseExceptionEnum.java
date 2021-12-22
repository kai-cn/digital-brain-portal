package com.kingroad.brainui.exception;

/**
 * 自定义异常枚举
 * @type: BaseExceptionEnum
 * @author Yan2020
 * @date：2020年11月16日
 *
 */
public enum BaseExceptionEnum {

	/**
	 * 无效的身份令牌
	 */
	INVALID_ACCESS_TOKEN(604, "无效的身份令牌!");

	private BaseExceptionEnum(int code, String errorMessage) {
		this.code = code;
		this.errorMessage = errorMessage;
	}

	private int code;

	private String errorMessage;

	public int getCode() {
		return code;
	}

	public String getErrorMessage() {
		return errorMessage;
	}

}
