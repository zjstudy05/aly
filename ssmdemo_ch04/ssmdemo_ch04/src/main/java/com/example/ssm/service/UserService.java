package com.example.ssm.service;


import com.example.ssm.model.MyUser;
import jakarta.servlet.http.HttpSession;
import org.springframework.ui.Model;


public interface UserService {
	public String checkUname(MyUser myUser);
	public String register(MyUser myUser);
	public String login(MyUser myUser, Model model, HttpSession session);
	public String updatePwd(MyUser myUser, HttpSession session);
}
