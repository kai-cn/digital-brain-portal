package top.x951.generator.mould;

import top.x951.generator.dto.MouldData;

public abstract class CodeMould {

	/**
	 * 获取模板类型
	 * @return
	 */
	public abstract MouldTypeEnum getMouldType(); 
	
	/**
	 * 获取模板路径
	 * @return
	 */
	public abstract String getMouldClassPath();
	
	/**
	 * 获取模板输出路径
	 * @return
	 */
	public abstract String getOutputPath(MouldData mouldData);
	
}
