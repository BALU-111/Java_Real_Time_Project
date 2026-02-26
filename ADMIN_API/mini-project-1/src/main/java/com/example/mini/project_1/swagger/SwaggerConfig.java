//package com.example.mini.project_1.swagger;
//
//import org.springframework.context.annotation.Configuration;
//
//import springfox.documentation.builders.PathSelectors;
//import springfox.documentation.builders.RequestHandlerSelectors;
//import springfox.documentation.spi.DocumentationType;
//import springfox.documentation.spring.web.plugins.Docket;
//import springfox.documentation.swagger2.annotations.EnableSwagger2;
//
//@Configuration
//@EnableSwagger2 // for swaggerr documentation you need swagger2 dependency in your pom.xml
//public class SwaggerConfig {// for swagger ui page u need swagger ui dependency in your pom.xml
//
//	public Docket docapp() {
//
//		return new Docket(DocumentationType.SWAGGER_2)
//				.select()
//				.apis(RequestHandlerSelectors.basePackage("com.example.min.project-1.controller"))
//				.paths(PathSelectors.any())
//				.build();
//
//	}
//
//}
