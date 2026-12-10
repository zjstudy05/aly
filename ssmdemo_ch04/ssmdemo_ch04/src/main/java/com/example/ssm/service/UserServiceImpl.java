package com.example.ssm.service;

import java.util.List;


import com.example.ssm.dao.UserMapper;
import com.example.ssm.model.MyUser;
import com.example.ssm.util.MD5Util;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;


@Service
@SuppressWarnings("all")
public class UserServiceImpl implements UserService{
	@Autowired
	private UserMapper userMapper;
	/***
	 * 检查用户名是否可用
	 */
	@Override
	public String checkUname(MyUser myUser) {
		List<MyUser> userList = userMapper.selectByUname(myUser);
		if(userList.size() > 0)
			return "no";
		return "ok";
	}
	/**
	 * 实现注册功能
	 */
	@Override
	public String register(MyUser myUser) {
		//将明文变成密文
		myUser.setUpwd(MD5Util.MD5(myUser.getUpwd()));
		if(userMapper.register(myUser) > 0)
			return "login";
		return "register";
	}
	/**
	 * 实现登录功能
	 */
	@Override
	public String login(MyUser myUser, Model model, HttpSession session) {
		//ValidateCodeController中的rand
		String code = (String)session.getAttribute("rand");
		if(code == null || !code.equalsIgnoreCase(myUser.getCode())) {
			model.addAttribute("errorMessage", "验证码错误！");
			return "login";
		}else {
			//将明文变成密文
			myUser.setUpwd(MD5Util.MD5(myUser.getUpwd()));
			List<MyUser> list = userMapper.login(myUser);
			if(list.size() > 0){
				session.setAttribute("userLogin", list.get(0));
				return "redirect:/card/selectAllCardsByPage?currentPage=1";
			}else {
				model.addAttribute("errorMessage", "用户名或密码错误！");
				return "login";
			}
		}
	}
	/**
	 * 修改密码：加密后按主键更新，成功后销毁会话要求重新登录
	 */
	@Override
	public String updatePwd(MyUser myUser, HttpSession session) {
		if (myUser == null || myUser.getUpwd() == null || myUser.getUpwd().isEmpty()) {
			return "updatePwd";
		}
		myUser.setUpwd(MD5Util.MD5(myUser.getUpwd()));
		if (userMapper.updatePwd(myUser) > 0) {
			session.invalidate();
			return "redirect:/user/toLogin";
		}
		return "updatePwd";
	}
}
