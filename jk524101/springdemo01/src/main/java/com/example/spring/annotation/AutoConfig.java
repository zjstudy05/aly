package com.example.spring.annotation;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

// 该类 替代  spring配置文件。例如demo_application.xml
@Configuration    // 该类是一个配置类
@ComponentScan("com.example.spring.annotation")  // 扫描指定包中的类，检查是否有注解，根据注解创建对象，并赋值
public class AutoConfig {
}
