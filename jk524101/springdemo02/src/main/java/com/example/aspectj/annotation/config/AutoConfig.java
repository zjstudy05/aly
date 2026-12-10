package com.example.aspectj.annotation.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@Configuration
@ComponentScan("com.example.aspectj.annotation")//容器帮我见对象，所有的对象都帮我建
@EnableAspectJAutoProxy
public class AutoConfig {
}
