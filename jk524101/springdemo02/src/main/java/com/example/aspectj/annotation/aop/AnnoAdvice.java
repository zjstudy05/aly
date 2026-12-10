package com.example.aspectj.annotation.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
@Aspect
@Component
public class AnnoAdvice {
// 单独定义切点
@Pointcut("execution(* com.example.aspectj.annotation.controller.TeamController.add(..))")
public void mypoint1(){
}
    @Pointcut("execution(* com.example.aspectj.annotation.controller.TeamController.delete(..))")
    public void mypoint2(){
    }
    @Pointcut("execution(* com.example.aspectj.annotation.controller.TeamController.select(..))")
    public void mypoint3(){
    }
    @Pointcut("execution(* com.example.aspectj.annotation.controller.TeamController.update(..))")
    public void mypoint4(){
    }
//    @Pointcut("execution(* com.example.aspectj.annotation.controller.TeamController.*(..))")
//    public void mypoint5(){
//    }

    @Before("mypoint1()")
    public  void myAdvice(){
        System.out.println("我想新增功能1。打印随机数1-----"+Math.random());
        //
        System.out.println("我想新增功能2。打印随机数2-----"+Math.random());
    }

	//演示环绕方法，注意观察，功能在原有方法 执行 “前、后 ”分别有增加新功能。
    //注意：ProceedingJoinPoint 只能用在 @Around 环绕通知里，用 @After 会抛
    //IllegalArgumentException: ProceedingJoinPoint is only supported for around advice
    @Around("mypoint2()")
    public Object myAdvice2(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        System.out.println("我想新增功能1。打印今天日期1-----" + LocalDate.now());
        //
        Object result = proceedingJoinPoint.proceed();
        System.out.println("我想新增功能2。打印现在时间2-----" + LocalDateTime.now());
        return result;
    }

    //演示多个切入点，共用一个新功能
    @Before("mypoint3() ||mypoint1()")
    public void myAdvice3() {
        System.out.println("我想新增功能1。打印随机整数1-----" + (int) (Math.random() * 10));

        System.out.println("我想新增功能2。打印随机整数2-----" + (int) (Math.random() * 100));
    }

    // 演示在新功能方法中，获取 原有方法中的 传递的参数
//    JoinPoint对象描述了连接点方法的运行状态，可以获取到原始方法的调用参数
//
    @After("mypoint3()")
    public void myAdvice4(JoinPoint jp) {
        Object[] args = jp.getArgs();
        System.out.println("在新功能方法中获取参数：" + (Arrays.toString(args) + 2));
    }

    //    // 演示在新功能方法中，获取 原有方法中的 返回值
    @AfterReturning(pointcut = "mypoint4()",returning = "returnvalues")
    public void myAdvice5(JoinPoint jp, String returnvalues) {
        Object[] args = jp.getArgs();
        System.out.println("在新功能方法中获取参数：" + Arrays.toString(args));
        System.out.println("在新功能方法中获取原有方法的返回值：" + returnvalues);
    }
}
