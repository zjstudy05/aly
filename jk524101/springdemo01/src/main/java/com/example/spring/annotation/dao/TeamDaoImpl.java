package com.example.spring.annotation.dao;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class TeamDaoImpl implements TeamDao {
@Value("张三")
private String name;
	@Override
	public void race() {
		// TODO Auto-generated method stub
		System.out.println("dao实现类: 跑的快123---"+name);
	}

}
