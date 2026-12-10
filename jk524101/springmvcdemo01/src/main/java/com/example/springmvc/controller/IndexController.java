package com.example.springmvc.controller;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

/**“@Controller”表示IndexController的实例是一个控制器
 * @Controller相当于@Controller("indexController")
 * 或@Controller(value = "indexController")
 */
@Controller

@RequestMapping("/index")
public class IndexController {
    @RequestMapping(value = "/login",method= RequestMethod.GET)
    public String login() {
        System.out.println("执行的是login方法");
        return "login";//跳转到“/WEB-INF/jsp/login.jsp”
    }
    @RequestMapping("/register")
    public String register() {
        System.out.println("执行的是register方法");
        return "register";
    }
}
