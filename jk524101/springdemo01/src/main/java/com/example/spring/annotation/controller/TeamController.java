package com.example.spring.annotation.controller;

import com.example.spring.annotation.service.TeamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;


@Controller
public class TeamController {
@Autowired
    private TeamService teamService;
    public  void teamRace(){
        teamService.race();
        System.out.println("执行Controller类中的方法");
    }
}
