package com.kingroad.brainui.exception;

import java.util.Set;

import javax.validation.ConstraintViolation;
import javax.validation.ConstraintViolationException;
import javax.validation.ValidationException;

import org.hibernate.validator.internal.engine.ConstraintViolationImpl;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.validation.BindException;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.NoHandlerFoundException;

import lombok.extern.slf4j.Slf4j;
import shz.p.PRException;
import shz.p.Response;
import com.kingroad.brainui.resultutils.JsonResult;

/**
 * 自定义异常处理器
 * @type: ExceptionAdvicer
 * @author Yan2020
 * @date：2020年11月16日
 *
 */
@Slf4j
@RestControllerAdvice
@ConditionalOnClass(RestControllerAdvice.class)
public class ExceptionAdvicer {

	/**
	 * RequstParam实体类 参数验证异常
	 *
	 * @return
	 */
	@ExceptionHandler(BindException.class)
	public JsonResult<?> handle(BindException e) {

		if (e.hasFieldErrors()) {
			FieldError fieldError = e.getFieldError();
			fieldError.getField();
			return JsonResult.error(fieldError.getField() + fieldError.getDefaultMessage());
		} else {
			ObjectError error = e.getAllErrors().get(0);
			return JsonResult.error(error.getObjectName() + error.getDefaultMessage());
		}

	}

	/**
	 * RequstBody实体类参数验证异常
	 *
	 * @return
	 */
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public JsonResult<?> handle(MethodArgumentNotValidException e) {
		FieldError fieldError = e.getBindingResult().getFieldError();
		if(fieldError.contains(ConstraintViolationImpl.class)) {
			ConstraintViolationImpl<?> unwrap = fieldError.unwrap(ConstraintViolationImpl.class);
			String template = unwrap.getMessageTemplate();
			if(template != null && template.indexOf("javax.validation.constraints.Pattern.message") != -1) {
				return JsonResult.error(fieldError.getField() + "校验不通过");
			}
		}
		return JsonResult.error(fieldError.getField() + fieldError.getDefaultMessage());
	}

	/**
	 * RequstParam参数列表 参数验证异常
	 *
	 * @return
	 */
	@ExceptionHandler(ValidationException.class)
    public JsonResult<?> handle(ValidationException e) {
        if(e instanceof ConstraintViolationException){
            ConstraintViolationException exs = (ConstraintViolationException) e;
            Set<ConstraintViolation<?>> violations = exs.getConstraintViolations();
            for (ConstraintViolation<?> item : violations) {
                //返回验证不通过的信息
            	StringBuffer buffer = new StringBuffer();
            	item.getPropertyPath().forEach(node -> {
            		buffer.setLength(0);
            		buffer.append(node.toString());
            	});
            	buffer.append(item.getMessage());
            	return JsonResult.error(buffer.toString());
            }
        }
        return JsonResult.error("参数校验不通过!") ;
    }

	/**
	 * 自定义逻辑异常
	 *
	 * @return
	 */
	@ExceptionHandler(BaseException.class)
	public JsonResult<?> handle(BaseException e) {
		log.error(e.getMessage(), e);
		if(e instanceof ResultDataNotFoundException) {
			return JsonResult.flash(e.getCode(), e.getMessage());
		}
		return JsonResult.error(e.getCode(), e.getMessage());
	}

	@ExceptionHandler(NoHandlerFoundException.class)
	public JsonResult<?> handle(NoHandlerFoundException e) {
		log.error(e.getMessage(), e);
		return JsonResult.error(404, "路径不存在，请检查路径是否正确");
	}

	@ExceptionHandler(DuplicateKeyException.class)
	public JsonResult<?> handle(DuplicateKeyException e) {
		log.error(e.getMessage(), e);
		return JsonResult.error("数据库中已存在该记录");
	}

	@ExceptionHandler(HttpRequestMethodNotSupportedException.class)
	public JsonResult<?> handle(HttpRequestMethodNotSupportedException e) {
		StringBuffer sb = new StringBuffer();
		sb.append("不支持");
		sb.append(e.getMethod());
		sb.append("请求方法，");
		sb.append("支持以下");
		String[] methods = e.getSupportedMethods();
		if (methods != null) {
			for (String str : methods) {
				sb.append(str);
				sb.append("、");
			}
		}
		sb.setLength(sb.length() - 1);
		log.error(sb.toString(), e);
		return JsonResult.error(405, sb.toString());
	}

	@ExceptionHandler(Exception.class)
	public JsonResult<?> handle(Exception e) {
		log.error(e.getMessage(), e);
		return JsonResult.error("请求失败:请求发生异常!");
	}

    /**
     * mp-jdbc工具包异常类
     */
    @ExceptionHandler(PRException.class)
    public JsonResult<?> handle(PRException e) {
        Response<?> fail = PRException.exceptionCaught(e, log::error);
        return JsonResult.error(fail.getCode(), fail.getMsg());
    }

}
