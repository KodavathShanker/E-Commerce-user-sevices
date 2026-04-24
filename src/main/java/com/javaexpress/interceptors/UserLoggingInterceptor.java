package com.javaexpress.interceptors;

import java.time.Instant;


import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

//2nd step this interceptor we should register into our webmvc configurer. by interceptor config class
//1st step creating interceptor is not sufficient , we need to do register.  
//below methods perform and trigger before and after reaching controller observe once giving post request.

@Component
@Slf4j
public class UserLoggingInterceptor implements HandlerInterceptor {

	private  static final Logger log = LoggerFactory.getLogger(UserLoggingInterceptor.class);
	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
			throws Exception {
		log.info("preHandle");
//		return HandlerInterceptor.super.preHandle(request, response, handler);
		long startTime = System.currentTimeMillis();
		request.setAttribute("startTime", startTime);
		
		log.info("[REQUEST] Method: {}, URI: {}, IP:{}, Start Time: {} ", request.getMethod(), request.getRequestURL(), request.getRemoteAddr(),
				Instant.ofEpochMilli(startTime));
		return true;
	}
	@Override
	public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler,
			@Nullable ModelAndView modelAndView) throws Exception {
		log.info("postHandle");
//		HandlerInterceptor.super.postHandle(request, response, handler, modelAndView);
		long startTime = (long)request.getAttribute("startTime");
		long duration = System.currentTimeMillis() - startTime;
		
		log.info("[RESPONSE] Status :{}, URI : {}, Duration: {} ms",response.getStatus(), request.getRequestURI(), duration);
	
	}
	
	@Override
	public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler,
			@Nullable Exception ex) throws Exception {
		log.info("afterCompletion");
//		HandlerInterceptor.super.afterCompletion(request, response, handler, ex);
		
		if(ex != null) {
			log.error("[ERROR] EXCEPTION OCCURED for URI : {}, Error: {} ", request.getRequestURI(), ex.getMessage());
			
		}
	}
	
	// now we have production ready code.
	
}
