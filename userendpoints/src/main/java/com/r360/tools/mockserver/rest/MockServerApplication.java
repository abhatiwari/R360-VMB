package com.r360.tools.mockserver.rest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurationSupport;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;

@SpringBootApplication
@EnableAutoConfiguration
public class MockServerApplication {
	public static void main(String[] args) {
		SpringApplication.run(MockServerApplication.class, args);
	}
	
	@Configuration
	public class CustomWebConfiguration extends WebMvcConfigurationSupport {
	     
	    @Bean
	    public RequestMappingHandlerMapping 
	      requestMappingHandlerMapping() {
	  
	        RequestMappingHandlerMapping handlerMapping
	          = super.requestMappingHandlerMapping();
	        handlerMapping.setUseSuffixPatternMatch(false);
	        return handlerMapping;
	    }
	}
}
