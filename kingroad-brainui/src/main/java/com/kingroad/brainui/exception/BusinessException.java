package com.kingroad.brainui.exception;

import com.kingroad.brainui.resultutils.JsonResult;

/**
 * 自定义逻辑异常
 * @type: BusinessException
 * @author Yan2020
 * @date：2020年11月16日
 *
 */
public class BusinessException extends BaseException {
	
    private static final long serialVersionUID = 5450935008012318697L;
    
    public BusinessException() {
        super();
    }

    public BusinessException(String message) {
        super(message);
    }

    public BusinessException(Integer code, String message) {
        super(code, message);
    }
    
    public BusinessException(BaseExceptionEnum e) {
    	super(e.getCode(), e.getErrorMessage());
    }
    
    public BusinessException(String message, Throwable cause) {
    	super(message, cause);
    }
    
    public BusinessException(Integer code, String message, Throwable cause) {
    	super(code, message, cause);
    }

    @Override
    public Integer getCode() {
        Integer code = super.getCode();
        if (code == null) {
            code = JsonResult.STATUS_CODE_ERROR;
        }
        return code;
    }

    @Override
    public String getMessage() {
        String message = super.getMessage();
        if (message == null) {
            message = "系统错误";
        }
        return message;
    }
}
