package com.example.ssm.dao;

import java.util.List;

import com.example.ssm.model.MyUser;
import org.springframework.stereotype.Repository;


@Repository
public interface UserMapper {
	public List<MyUser> selectByUname(MyUser myUser);
	public int register(MyUser myUser);
	public List<MyUser> login(MyUser myUser);
	public int updatePwd(MyUser myUser);
}
