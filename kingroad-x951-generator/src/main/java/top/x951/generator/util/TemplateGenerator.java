package top.x951.generator.util;

import java.io.InputStreamReader;
import java.io.StringWriter;
import java.util.Locale;

import com.alibaba.fastjson.util.IOUtils;

import freemarker.template.Configuration;
import freemarker.template.Template;

public class TemplateGenerator {

	private static Configuration configuration;

	static {
		configuration = new Configuration(Configuration.getVersion());
		configuration.setEncoding(Locale.getDefault(), "utf-8");
	}

	public static String generateTemplate(String filePath, Object data) throws Exception {

		InputStreamReader reader = null;
		StringWriter writer = null;
		
		try {
			
			// 读取文件流
			reader = new InputStreamReader(ResourceRenderer.resourceLoader(filePath));
			// 读取模板
			Template template = new Template(null, reader, configuration);
			// 写出流
			writer = new StringWriter();
			// 生成模板
			template.process(data, writer);
			// 获取结果
			String result = writer.toString();
			
			return result;
			
		} finally {
			// 关闭流
			IOUtils.close(reader);
			IOUtils.close(writer);
		}

	
	}

}
