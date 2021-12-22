package top.x951.generator.mould.impl.base.java;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import top.x951.generator.dto.MouldData;
import top.x951.generator.mould.CodeMould;
import top.x951.generator.mould.MouldTypeEnum;
import top.x951.generator.util.PathConstant;

@Configuration
public class BaseJavaMouldConifg {

	public class BaseJava2CodeMould extends CodeMould {

		public BaseJava2CodeMould(String mouldFileName, String packageName, String classSuffix) {
			this.mouldFileName = mouldFileName;
			this.packageName = packageName;
			this.classSuffix = classSuffix;
		}
		
		public BaseJava2CodeMould(String mouldFileName, String packageName, String classPrefix, String classSuffix) {
			this.mouldFileName = mouldFileName;
			this.packageName = packageName;
			this.classPrefix = classPrefix;
			this.classSuffix = classSuffix;
		}

		private String mouldFileName;

		private String packageName;
		
		private String classPrefix = "";

		private String classSuffix;
		
		@Override
		public String getOutputPath(MouldData mouldData) {
			String entityClassName = mouldData.getEntityClassName();
			return PathConstant.JAVA_PATH + mouldData.getPackagePath() + "/" + packageName + "/"
					+ classPrefix + entityClassName + classSuffix;
		}

		@Override
		public MouldTypeEnum getMouldType() {
			return MouldTypeEnum.JAVA3;
		}

		@Override
		public String getMouldClassPath() {
			return "classpath:generator/templates/java3/" + mouldFileName;
		}
		

	}

	@Bean
	public CodeMould java_entity() {
		return new BaseJava2CodeMould("pojo/BaseEntity.java", "entity", ".java");
	}
	
	@Bean
	public CodeMould java_controller() {
		return new BaseJava2CodeMould("BaseController.java", "controller", "Controller.java");
	}
	
	@Bean
	public CodeMould java_service() {
		return new BaseJava2CodeMould("BaseService.java", "service", "I", "Service.java");
	}
	
	@Bean
	public CodeMould java_serviceImpl() {
		return new BaseJava2CodeMould("BaseServiceImpl.java", "service/impl", "ServiceImpl.java");
	}
	
	@Bean
	public CodeMould java_mapper() {
		return new BaseJava2CodeMould("BaseMapper.java", "mapper", "Mapper.java");
	}
	
	@Bean
	public CodeMould java_xml() {
		return new BaseJava2CodeMould("BaseMapper.xml", "mapper/xml", "Mapper.xml");
	}
	
	@Bean
	public CodeMould java_insertRo() {
		return new BaseJava2CodeMould("pojo/BaseInsertRo.java", "pojo/ro", "InsertRo.java");
	}
	
	@Bean
	public CodeMould java_updateRo() {
		return new BaseJava2CodeMould("pojo/BaseUpdateRo.java", "pojo/ro", "UpdateRo.java");
	}
	
	@Bean
	public CodeMould java_queryRo() {
		return new BaseJava2CodeMould("pojo/BaseQueryRo.java", "pojo/ro", "QueryRo.java");
	}
	
	@Bean
	public CodeMould java_baseVo() {
		return new BaseJava2CodeMould("pojo/BaseVo.java", "pojo/vo", "Vo.java");
	}
	
}
