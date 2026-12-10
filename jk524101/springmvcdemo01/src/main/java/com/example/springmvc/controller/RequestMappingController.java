package com.example.springmvc.controller;


import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;



@Controller // 在springMVC项目中Controller类前面的注解必须使用@Controller，不能使用@Service， 否则报404错误
//原因是前端控制器DispatcherServlet只会识别标记为@Controller或@RestController的类,若用@Service标记，Ioc容器会创建对象，但DispatcherServlet不会识别
public class RequestMappingController {
@RequestMapping("/fun1")
@ResponseBody
    public String fun1(){
        return "{'info':'fun1'}";
    }
    @RequestMapping(value = "/fun2", method = RequestMethod.POST)
    @ResponseBody
    public String fun2(){
        return "{'info':'fun2'}";
    }
@GetMapping("/fun3")
@ResponseBody
    public String fun3(){
        return "{'info':'fun3'}";
    }


@ResponseBody
    public String fun4(){
        return "{'info':'fun4'}";
    }


    @ResponseBody
    public String fun5(int id){
        System.out.println("id="+id);
        return "{'info':'fun5---"+id+"'}";
    }

// RESTful风格

    @ResponseBody
    public String fun6( int id){
        System.out.println("查询id:"+id);
        return "{'info':'fun6---"+id+"'}";
    }


    @ResponseBody
    public String fun7( int id){
        System.out.println("删除id:"+id);
        return "{'info':'fun7'}";
    }
}
