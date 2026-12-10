package test;

import com.example.spring.demo.Chinese;
import com.example.spring.demo.Russian;
import com.example.spring.demo.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestPerson {
    public static void main(String[] args) {
        // 创建ioc容器
        //1.1 读取xml配置获取
        ApplicationContext ac =new ClassPathXmlApplicationContext("demo-application.xml");
        //1.2 从ioc容器获取对象
        Chinese c1=ac.getBean(Chinese.class);
        c1.drink();
        Russian r2=ac.getBean(Russian.class);
        r2.drink();
        Student s1=ac.getBean(Student.class);
        System.out.println(s1.toString());
    }
}
