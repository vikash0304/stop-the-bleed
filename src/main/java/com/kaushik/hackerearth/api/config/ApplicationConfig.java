package com.kaushik.hackerearth.api.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import springfox.documentation.builders.ApiInfoBuilder;
import springfox.documentation.builders.PathSelectors;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.service.ApiInfo;
import springfox.documentation.service.Tag;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;
import springfox.documentation.swagger2.annotations.EnableSwagger2;

/**
 * @author vikash
 *
 */
@Configuration
@EnableSwagger2
public class ApplicationConfig {
	@Bean
	public Docket api() {
		return new Docket(DocumentationType.SWAGGER_2).apiInfo(apiInfo())
				.tags(new Tag("user", "API for handling user information"),
						new Tag("bleed", "API for handling bleed information"),
						new Tag("incident-registry", "API for handling incident-registry"))
				.select().apis(RequestHandlerSelectors.basePackage("com.kaushik.hackerearth.api"))
				.paths(PathSelectors.any()).build();

	}

	/**
	 * Method required for Swagger implementation
	 * 
	 * @return {@link ApiInfo}
	 */
	private ApiInfo apiInfo() {
		return new ApiInfoBuilder().title("Stop the Bleed API")
				.description("API for Hacker Earth Stop the Bleed").version("1.0").build();
	}

}
