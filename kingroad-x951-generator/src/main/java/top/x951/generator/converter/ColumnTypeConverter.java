package top.x951.generator.converter;

import java.util.List;

public abstract class ColumnTypeConverter {

	/**
	 * 获取支持的类型
	 * @return
	 */
	public abstract List<String> getSupportTypes();
	
	/**
	 * 获取JAVA类型
	 * @return
	 */
	public abstract String getJavaTypeName();
	
	/**
	 * 获取Java包路径(java.lang包下则返回NULL)
	 * @return
	 */
	public abstract String getPackagePath();
	
}
