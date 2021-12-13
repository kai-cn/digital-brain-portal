package top.x951.generator.freemarker.impl;

import java.util.List;

import org.springframework.stereotype.Component;

import freemarker.template.TemplateModelException;
import top.x951.common.exception.BusinessException;
import top.x951.generator.freemarker.CustomTemplateMethod;

/**
 * freemarker 断言模板方法
 * 
 * @author waltfe
 * @create 2021年3月18日
 */
@Component
public class AssertTemplateMethod implements CustomTemplateMethod {


	@Override
	@SuppressWarnings("rawtypes")
	public Object exec(List args) throws TemplateModelException {
		
		try {
			boolean condition = (boolean)args.get(0);
			if(condition) {
				return args.get(1).toString();
			}
		} catch (Exception e) {
			throw new BusinessException("模板内调用断言方法异常", e);
		}
		
		return null;
		
	}

	@Override
	public String getName() {
		return "assert";
	}

}
