package top.x951.generator.service;

import io.swagger.models.Swagger;
import top.x951.generator.dto.GenerateInfo;
import top.x951.generator.dto.WebGenerateInfo;

/**
 * 代码生成
 * @author Yan2020
 *
 */
public interface CodeGenerateService {

	/***
	 * 生成代码并返回存储路径
	 * @param generateInfo
	 * @return
	 */
	public void generate(GenerateInfo generateInfo);

	/**
	 * 生成web代码
	 * @param generateInfo
	 */
	public String generateWeb(WebGenerateInfo generateInfo);
	
	/**
	 * 获取API信息
	 * @param groupName
	 * @return
	 */
	public Swagger getApiInfo(String groupName);
	
}
