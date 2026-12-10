package com.example.ssm.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.servlet.HandlerInterceptor;

import com.example.ssm.controller.NoLoginException;

/**
 * 登录拦截器：未登录访问 /card/** 时抛出 NoLoginException，
 * 由 GlobalExceptionHandleController 统一跳转到 error.jsp
 */
public class LoginInterceptor implements HandlerInterceptor {

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
			throws Exception {
		HttpSession session = request.getSession();
		if (session.getAttribute("userLogin") == null) {
			throw new NoLoginException("未登录，没有权限访问！");
		}
		return true;
	}
}
