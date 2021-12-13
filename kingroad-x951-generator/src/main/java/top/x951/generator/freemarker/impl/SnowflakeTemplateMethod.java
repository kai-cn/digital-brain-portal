package top.x951.generator.freemarker.impl;

import java.util.List;

import org.springframework.stereotype.Component;

import freemarker.template.TemplateModelException;
import top.x951.generator.freemarker.CustomTemplateMethod;
import top.x951.generator.util.Sequence;

/**
 * freemarker 雪花算法模板方法
 * 
 * @author waltfe
 * @create 2021年3月18日
 */
@Component
public class SnowflakeTemplateMethod implements CustomTemplateMethod {

	private Sequence sequence;

	@Override
	@SuppressWarnings("rawtypes")
	public Object exec(List args) throws TemplateModelException {
		if (sequence == null) {
			sequence = new Sequence();
		}
		return sequence.nextId() + "";
	}

	@Override
	public String getName() {
		return "snowflake";
	}

}
