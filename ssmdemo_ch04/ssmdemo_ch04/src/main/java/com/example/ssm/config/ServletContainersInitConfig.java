package com.example.ssm.config;


import jakarta.servlet.Filter;
import jakarta.servlet.MultipartConfigElement;
import jakarta.servlet.ServletRegistration;
import org.springframework.web.filter.CharacterEncodingFilter;
import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;


//web容器配置类
public class ServletContainersInitConfig extends AbstractAnnotationConfigDispatcherServletInitializer {


    //加载springmvc配置类，产生springmvc容器（本质还是spring容器）
    @Override
    protected Class<?>[] getServletConfigClasses() {
        return new Class[]{SpringMvcConfig.class};
    }

    //加载spring配置类
    @Override
    protected Class<?>[] getRootConfigClasses() {
        return new Class[]{SpringConfig.class};
    }

    //设置由springmvc控制器处理的请求映射路径
    @Override
    protected String[] getServletMappings() {
        return new String[]{"/"};
    }

    //开启文件上传支持（Servlet 3.0+ 的 multipart 配置），否则 MultipartFile 收不到文件
    @Override
    protected void customizeRegistration(ServletRegistration.Dynamic registration) {
        // 单个文件最大 10MB，整个请求最大 20MB，写入磁盘的阈值为 0（全部先写临时文件）
        registration.setMultipartConfig(
                new MultipartConfigElement("", 10 * 1024 * 1024, 20 * 1024 * 1024, 0));
    }

    //统一请求编码为 UTF-8，否则表单提交的中文（用户名、姓名、单位等）会乱码
    @Override
    protected Filter[] getServletFilters() {
        CharacterEncodingFilter encodingFilter = new CharacterEncodingFilter();
        encodingFilter.setEncoding("UTF-8");
        encodingFilter.setForceEncoding(true);
        return new Filter[]{encodingFilter};
    }

}
