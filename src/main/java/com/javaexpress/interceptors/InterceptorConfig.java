package com.javaexpress.interceptors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration  // this is a configuration
public class InterceptorConfig implements WebMvcConfigurer{

	@Autowired
	private UserLoggingInterceptor userLoggingInterceptor;
	@Override
	public void addInterceptors(InterceptorRegistry registry) {
		registry.addInterceptor(userLoggingInterceptor);
		
//		WebMvcConfigurer.super.addInterceptors(registry);
	}
	
	//later how to add specific endpoints.
}
