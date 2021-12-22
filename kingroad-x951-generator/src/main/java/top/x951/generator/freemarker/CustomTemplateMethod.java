package top.x951.generator.freemarker;

import freemarker.template.TemplateMethodModelEx;

public interface CustomTemplateMethod extends TemplateMethodModelEx{
	
	/**
	 * 获取方法名
	 * @return
	 */
	public String getName();

}
