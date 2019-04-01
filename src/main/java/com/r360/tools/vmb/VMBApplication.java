package com.r360.tools.mockserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableAutoConfiguration
public class MockServerApplication {
	public static void main(String[] args) {
		SpringApplication.run(MockServerApplication.class, args);
	}
}
