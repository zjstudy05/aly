package com.example.aspectj.annotation.dao.impl;

import com.example.aspectj.annotation.dao.TeamDao;
import org.springframework.stereotype.Repository;
@Repository("teamDao")
public class TeamDaoImpl implements TeamDao {

   @Override
    public void race() {
//    System.out.println("我想新增功能1。打印随机数1-----"+Math.random());
        System.out.println("dao: dao实现类.");
//       System.out.println("我想新增功能2。打印随机数2-----"+Math.random());
    }

    @Override
    public void add() {
        System.out.println("dao: 执行add方法.");
    }

    @Override
    public void delete() {
        System.out.println("dao: 执行delete方法.");
    }

    @Override
    public void select(int id) {
        System.out.println("dao: 执行select方法. 传递进来的Id="+id);
    }

    @Override
    public String update(int id) {
        System.out.println("dao: 执行update方法. 传递进来的Id="+id);
        return "我是原来方法中update的返回值";
    }


}
