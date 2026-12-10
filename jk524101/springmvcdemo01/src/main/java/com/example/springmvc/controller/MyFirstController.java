package com.example.springmvc.controller;


import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;



@Controller
public class MyFirstController {

    @RequestMapping("/firstController")
    public String handleRequest(HttpServletRequest request,
                                HttpServletResponse response,
                                Model model) {
        model.addAttribute("msg","Hello,SpringMVC 注解方式");
        System.out.println("进入MyFirstController类中");
        return "first";
//        return "/WEB-INF/jsp/first.jsp";
//        return "second.jsp";
    }
}
