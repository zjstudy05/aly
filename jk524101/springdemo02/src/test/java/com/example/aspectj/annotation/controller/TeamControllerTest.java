package com.example.aspectj.annotation.controller;

import com.example.aspectj.annotation.config.AutoConfig;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import static org.junit.jupiter.api.Assertions.*;

class TeamControllerTest {


    @Test
    void race() {
        ApplicationContext ac=new AnnotationConfigApplicationContext(AutoConfig.class);
        TeamController tc=ac.getBean(TeamController.class);
        tc.race();

    }

    @Test
    void add() {
        ApplicationContext ac=new AnnotationConfigApplicationContext(AutoConfig.class);
        TeamController tc=ac.getBean(TeamController.class);
        tc.add();
    }

    @Test
    void delete() {
        ApplicationContext ac=new AnnotationConfigApplicationContext(AutoConfig.class);
        TeamController tc=ac.getBean(TeamController.class);
        tc.delete();
    }

    @Test
    void select() {
        ApplicationContext ac=new AnnotationConfigApplicationContext(AutoConfig.class);
        TeamController tc=ac.getBean(TeamController.class);
        tc.select(5);
    }

    @Test
    void update() {
        ApplicationContext ac=new AnnotationConfigApplicationContext(AutoConfig.class);
        TeamController tc=ac.getBean(TeamController.class);
        tc.update(6);
    }
}