package com.example.ssm.config;

import com.example.ssm.interceptor.LoginInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.StringHttpMessageConverter;
import org.springframework.web.multipart.support.StandardServletMultipartResolver;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.ViewResolverRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.charset.StandardCharsets;
import java.util.List;

//springmvc配置类，本质上还是一个spring配置类
@Configuration
@ComponentScan("com.example.ssm")
@EnableWebMvc
public class SpringMvcConfig  implements WebMvcConfigurer {
    @Override
    public void configureViewResolvers(ViewResolverRegistry registry) {

        registry.jsp("/WEB-INF/jsp/",".jsp");
    }
    // 配置所有静态资源可见
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/static/**").addResourceLocations("classpath:/static/", "file:src/main/webapp/static/");
    }

    // 注册登录拦截器，名片相关操作必须先登录
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new LoginInterceptor()).addPathPatterns("/card/**");
    }

    // 文件上传解析器：addCard/updateCard 表单使用 enctype="multipart/form-data"
    @Bean("multipartResolver")
    public StandardServletMultipartResolver multipartResolver() {
        return new StandardServletMultipartResolver();
    }

    //在Spring MVC中，使用 @ResponseBody 直接返回中文字符串时出现乱码，是因为Spring默认采用 ISO-8859-1 编码来处理响应结果，而该编码不支持中文字符。
    // 注意：必须用 extendMessageConverters 追加/替换，如果改用 configureMessageConverters 会覆盖掉默认的 Jackson 转换器，
    // 导致 @RequestBody 接收 JSON 时报 415。
    @Override
    public void extendMessageConverters(List<HttpMessageConverter<?>> converters) {
        for (int i = 0; i < converters.size(); i++) {
            if (converters.get(i) instanceof StringHttpMessageConverter) {
                converters.set(i, new StringHttpMessageConverter(StandardCharsets.UTF_8));
                return;
            }
        }
        converters.add(new StringHttpMessageConverter(StandardCharsets.UTF_8));
    }
}
