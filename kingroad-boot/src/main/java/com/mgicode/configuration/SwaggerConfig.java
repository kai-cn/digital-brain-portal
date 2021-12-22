package com.mgicode.configuration;

import java.util.Collections;
import java.util.List;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.github.xiaoymin.knife4j.spring.annotations.EnableKnife4j;

import springfox.documentation.builders.ApiInfoBuilder;
import springfox.documentation.builders.PathSelectors;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.service.ApiInfo;
import springfox.documentation.service.ApiKey;
import springfox.documentation.service.AuthorizationScope;
import springfox.documentation.service.Contact;
import springfox.documentation.service.SecurityReference;
import springfox.documentation.service.SecurityScheme;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spi.service.contexts.SecurityContext;
import springfox.documentation.spring.web.plugins.Docket;
import springfox.documentation.swagger2.annotations.EnableSwagger2WebMvc;

@Configuration
@EnableKnife4j
@EnableSwagger2WebMvc
public class SwaggerConfig {

	@Bean
	@ConditionalOnProperty(name = "swagger.show", havingValue = "true")
	public Docket kingroadApi() {
		return new Docket(DocumentationType.SWAGGER_2).apiInfo(apiInfo1()).groupName("锦路API").select()
				.apis(RequestHandlerSelectors.basePackage("com")).paths(PathSelectors.any()).build();
	}

	private ApiInfo apiInfo1() {
		return new ApiInfoBuilder().title("swagger-bootstrap-ui RESTful APIs").description("swagger-bootstrap-ui")
				.termsOfServiceUrl("http://localhost:8080/")
				.contact(new Contact("彭仁夔", "mgicode.com", "sjkjs155@126.com")).version("1.0").build();
	}

	@Bean
	@ConditionalOnProperty(name = "swagger.show", havingValue = "true")
	public Docket mechatronicsApi() {
		List<SecurityContext> securityContexts = securityContexts();
		List<? extends SecurityScheme> securitySchemes = securitySchemes();
		return new Docket(DocumentationType.SWAGGER_2).securityContexts(securityContexts)
				.securitySchemes(securitySchemes).apiInfo(apiInfo2()).groupName("数字大脑API").select()
				.apis(RequestHandlerSelectors.basePackage("com.kingroad")).paths(PathSelectors.any()).build();
	}
	
	@Bean
	@ConditionalOnProperty(name = "swagger.show", havingValue = "true")
	public Docket mechatronicsNewApi() {
		List<SecurityContext> securityContexts = securityContexts();
		List<? extends SecurityScheme> securitySchemes = securitySchemes();
		return new Docket(DocumentationType.SWAGGER_2).securityContexts(securityContexts)
				.securitySchemes(securitySchemes).apiInfo(apiInfo2()).groupName("数字大脑API(新)").select()
				.apis(RequestHandlerSelectors.basePackage("com.kingroad.brainui.pc")).paths(PathSelectors.any()).build();
	}

	private ApiInfo apiInfo2() {
		return new ApiInfoBuilder().title("swagger-bootstrap-ui RESTful APIs").description("swagger-bootstrap-ui")
				.termsOfServiceUrl("http://localhost:8080/").contact(new Contact("迪越", "diyue.com", "diyue.com"))
				.version("1.0").build();
	}

	// 构建securityContexts
	private static List<SecurityContext> securityContexts() {

		AuthorizationScope authorizationScope = new AuthorizationScope("global", "accessEverywhere");
		AuthorizationScope[] authorizationScopes = new AuthorizationScope[1];
		authorizationScopes[0] = authorizationScope;
		SecurityReference securityReference = new SecurityReference("authorization", authorizationScopes);

		return Collections.singletonList(
				SecurityContext.builder().securityReferences(Collections.singletonList(securityReference))
						.forPaths(PathSelectors.regex("/.*")).build());
	}

	// 构建securitySchemes
	private static List<? extends SecurityScheme> securitySchemes() {
		return Collections.singletonList(new ApiKey("authorization", "authorization", "header"));
	}

}