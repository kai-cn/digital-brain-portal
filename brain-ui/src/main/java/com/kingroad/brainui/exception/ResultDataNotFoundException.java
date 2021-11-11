package com.kingroad.brainui.exception;

import com.kingroad.brainui.resultutils.JsonResult;

public class ResultDataNotFoundException extends BaseException {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -1471115052934468048L;

	public ResultDataNotFoundException() {
        super();
    }

    public ResultDataNotFoundException(String message) {
        super(message);
    }

    public ResultDataNotFoundException(Integer code, String message) {
        super(code, message);
    }
    
    public ResultDataNotFoundException(BaseExceptionEnum e) {
    	super(e.getCode(), e.getErrorMessage());
    }
    
    public ResultDataNotFoundException(String message, Throwable cause) {
    	super(message, cause);
    }
    
    public ResultDataNotFoundException(Integer code, String message, Throwable cause) {
    	super(code, message, cause);
    }

    @Override
    public Integer getCode() {
        Integer code = super.getCode();
        if (code == null) {
            code = JsonResult.STATUS_CODE_FLASH;
        }
        return code;
    }

    @Override
    public String getMessage() {
        String message = super.getMessage();
        if (message == null) {
            message = "数据变更";
        }
        return message;
    }
}
