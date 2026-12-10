package com.example.springmvc.controller;

import com.example.springmvc.entity.User;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.Arrays;
import java.util.List;

/*
本案例主要演示如何获取请求参数
 */
@Controller
public class GetParameterController {
    @RequestMapping("/login1")
    @ResponseBody
    //从HttpServletRequest中获取参数
    public String login1(HttpServletRequest request){
        String username = request.getParameter("uname");
        String password = request.getParameter("upwd");
        String age = request.getParameter("uage");
        System.out.println(username+"-"+password+"-"+age);
        System.out.println(username+"-"+password+"-"+(age+10));
        return "login1:"+username+"-"+password+"-"+age;

    }

    // 直接填写参数获取值-----要求参数名和方法参数名一致, 同时修改了pom.xml。
    @RequestMapping("/login2")
    @ResponseBody
    public String login2(@RequestParam("uname") String uname,
                         @RequestParam("upwd")String upwd,
                         Integer uage){
        System.out.println(uname+"-"+upwd+"-"+uage);
        System.out.println(uname+"-"+upwd+"-"+(uage+10));
        return "login2:"+uname+"-"+upwd+"-"+uage;
    }
    // 直接填写参数获取值-----当参数名和方法参数名不一致时的解决办法
    @RequestMapping("/login3")
    @ResponseBody
    public String login3( String username,
                          String password,
                         Integer uage){
        System.out.println(username+"-"+password+"-"+uage);
        return "login3:"+username+"-"+password+"-"+uage;
    }

    // 从对象中直接获取---要求创建包含相应参数的实体类
    @RequestMapping("/login4")
    @ResponseBody
    public String login4(User user){
        System.out.println(user.toString());
        return "login4:"+user.toString();
    }

    // 从数组中获取值-----例如获取用户的多个爱好信息
    @RequestMapping("/login5")
    @ResponseBody
    public String login5(  String[] hobbies){
        for(String hobby:hobbies){
            System.out.println(hobby);
        }
        return "login5:"+ Arrays.toString(hobbies);
    }
  // 获取集合中的值-----例如获取用户多门课程信息
    @RequestMapping("/login6")
    @ResponseBody
    public String login6( List<String> courses){
        for(String course:courses){
            System.out.println(course);
        }
        return "login6:"+courses.toString();
    }
    //获取复杂pojo对象的值---例如获取用户和地址
@RequestMapping("/login7")
@ResponseBody
    public String login7(User user){
        System.out.println(user.toString());
        return "login7:"+user.toString();
    }
    //获取Json格式的请求参数
@RequestMapping("/login8")
@ResponseBody
    public String login8( String json){
        System.out.println(json);
        return "login8:"+json;
    }
}
