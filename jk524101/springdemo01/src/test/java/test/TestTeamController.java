package test;

import com.example.spring.annotation.AutoConfig;
import com.example.spring.annotation.controller.TeamController;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class TestTeamController {
    public static void main(String[] args) {
        // 创建ioc容器
        // 2.1 读取配置类
        ApplicationContext ac =new AnnotationConfigApplicationContext(AutoConfig.class);
        TeamController tc=ac.getBean(TeamController.class);
        tc.teamRace();
    }
}
