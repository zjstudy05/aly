package com.example.ssm.config;


import org.mybatis.spring.SqlSessionFactoryBean;
import org.mybatis.spring.mapper.MapperScannerConfigurer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
public class MyBatisConfig {
    @Bean("sqlSessionFactory")
    public SqlSessionFactoryBean getSqlSessionFactoryBean(
            @Autowired DataSource ds) {
        SqlSessionFactoryBean sf = new SqlSessionFactoryBean();
        sf.setDataSource(ds);
        //方式1：采用包扫描方式为实体类配置别名
        sf.setTypeAliasesPackage("com.example.ssm.model");
        //方式2：采用包扫描方式为实体类配置别名
//        // 获取MyBatis的Configuration对象
//       Configuration configuration = new Configuration();
//        // 为整个包下的实体类取别名，默认别名为类名首字母小写（如 myUser）
//        configuration.getTypeAliasRegistry().registerAliases("com.example.ssm.entity");
//        // 将Configuration设置到SqlSessionFactoryBean中
//        sf.setConfiguration(configuration);
        return sf;
    }

    @Bean
    public MapperScannerConfigurer getMapperScannerConfigurer() {
        MapperScannerConfigurer msc = new MapperScannerConfigurer();
        msc.setBasePackage("com.example.ssm.dao");//扫描的mapper接口
        return msc;
    }
}
