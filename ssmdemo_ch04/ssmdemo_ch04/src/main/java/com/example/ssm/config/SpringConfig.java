package com.example.ssm.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;

@Configuration
@Import({DruidConfig.class,MyBatisConfig.class})  //前2个类中创建了Bean,需要交给Ioc容器管理
@EnableTransactionManagement
@ComponentScan("com.example.ssm")
public class SpringConfig {
    @Bean("transactionManager")
    public DataSourceTransactionManager getDataSourceTransactionManager(
            @Autowired DataSource ds) {
        DataSourceTransactionManager dtm = new DataSourceTransactionManager();
        dtm.setDataSource(ds);
        return dtm;
    }
}
