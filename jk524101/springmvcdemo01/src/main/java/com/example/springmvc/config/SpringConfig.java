package com.example.springmvc.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.ViewResolver;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

@Configuration
@ComponentScan("com.example.springmvc")
@EnableWebMvc
public class SpringConfig implements WebMvcConfigurer {
    @Bean//解析器
    public ViewResolver viewResolverv() {
        InternalResourceViewResolver resolver = new InternalResourceViewResolver();
       resolver.setPrefix("/WEB-INF/jsp/");
       resolver.setSuffix(".jsp");
        return resolver;
    }
//     配置静态资源处理器---默认情况下dispatcherServlet会拦截所有请求，包括静态资源，如CSS、JS、图片等
//     配置静态资源--让Spring MVC处理静态资源，如CSS、JS、图片等
//     实现WebMvcConfigurer 接口并重写addResourceHandlers方法
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/static/**")
                .addResourceLocations("/static/");
    }
}
