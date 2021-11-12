package com.kingroad.brainui.enums;

import com.kingroad.brainui.resultutils.JsonResult;

public enum JsonResultCodeEnum {

	success(JsonResult.STATUS_CODE_OK, "OK", "成功"),
	
	error(JsonResult.STATUS_CODE_ERROR, "ERROR", "失败"),
	
	flash(JsonResult.STATUS_CODE_FLASH, "FLASH", "再次请求刷新");
	
	private Integer code;
	
	private String msg;
	
	private String schema;

	public String getSchema() {
		return schema;
	}

	public void setSchema(String schema) {
		this.schema = schema;
	}

	public Integer getCode() {
		return code;
	}

	public void setCode(Integer code) {
		this.code = code;
	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}

	private JsonResultCodeEnum(Integer code, String msg, String schema) {
		this.code = code;
		this.msg = msg;
		this.schema = schema;
	}
}
