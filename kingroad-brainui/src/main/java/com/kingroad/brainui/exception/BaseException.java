package com.kingroad.brainui.exception;

/**
 * 自定义基础异常
 * @type: BaseException
 * @author Yan2020
 * @date：2020年11月16日
 *
 */
public abstract class BaseException extends RuntimeException {
	
	private static final long serialVersionUID = 1742372764673553151L;
	
	private Integer code;

    public BaseException() {}

    public BaseException(String message) {
        super(message);
    }
    
    public BaseException(String message, Throwable cause) {
    	super(message, cause);
    }

    public BaseException(Integer code, String message) {
        super(message);
        this.code = code;
    }
    
    public BaseException(Integer code, String message, Throwable cause) {
    	super(message, cause);
    	this.code = code;
    }

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }
    
}
