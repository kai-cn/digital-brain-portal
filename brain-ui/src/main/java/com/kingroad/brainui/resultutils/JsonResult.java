package com.kingroad.brainui.resultutils;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.experimental.Accessors;

import java.net.HttpURLConnection;

/**
 * 通用JSON格式接口返回数据
 *
 * @param <T>
 * @author Yan2020
 * @type: JsonResult
 * @date：2020年11月16日
 */
@Data
@ApiModel
@Accessors(chain = true)
public class JsonResult<T> {
	
	public static final int STATUS_CODE_OK = 200;
	public static final int STATUS_CODE_ERROR = 500;
	public static final int STATUS_CODE_FLASH = 700;
	
	@ApiModelProperty("状态码")
	private Integer code;

	@ApiModelProperty("返回信息")
	private String msg;
	
	@ApiModelProperty("返回数据")
	private T data;
	
	public static <T> JsonResult<T> ok() {
		return ok(null);
	}
	
	public static <T> JsonResult<T> ok(T data) {
		JsonResult<T> result = new JsonResult<>();
		result.setCode(STATUS_CODE_OK);
		result.setData(data);
		return result;
	}
	
	public static <T> JsonResult<T> error(String msg) {
		return error(STATUS_CODE_ERROR, msg);
	}
	
	public static <T> JsonResult<T> error(Integer code, String msg) {
		JsonResult<T> result = new JsonResult<>();
		result.setCode(code == null ? STATUS_CODE_ERROR : code);
		result.setMsg(msg);
		return result;
	}
	
	public static <T> JsonResult<T> flash(String msg){
		return flash(STATUS_CODE_FLASH, msg);
	}
	
	
	public static <T> JsonResult<T> flash(Integer code, String msg){
		return flash(code, msg, null);
	}
	
	public static <T> JsonResult<T> flash(Integer code, String msg, T data) {
		JsonResult<T> result = new JsonResult<>();
		result.setCode(code == null ? STATUS_CODE_FLASH : code);
		result.setMsg(msg);
		result.setData(data);
		return result;
	}

	public boolean isSuccess() {
		return STATUS_CODE_OK == getCode();
	}

	public static <T> JsonResult<T> fail(String format, Object... args) {
	    String msg = args == null || args.length == 0 ? format : String.format(format, args);
	    return error(HttpURLConnection.HTTP_BAD_REQUEST, msg);
	}

	public static <T> JsonResult<T> error() {
	    return error("服务器异常，请联系管理员");
	}
}
