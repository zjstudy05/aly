package com.example.ssm.controller;

import com.example.ssm.model.MyUser;
import com.example.ssm.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


@Controller
@RequestMapping("/user")
@SuppressWarnings("all")
public class UserController {
	@Autowired
	private UserService userService;
	@GetMapping("/toLogin")
	public String toLogin(@ModelAttribute MyUser myUser) {
		return "login";
	}
	@GetMapping("/toRegister")
	public String toRegister(@ModelAttribute MyUser myUser) {
		return "register";
	}
	@PostMapping("/checkUname")
	@ResponseBody
	public String checkUname(@RequestBody MyUser myUser) {
		return userService.checkUname(myUser);
	}
	@PostMapping("/register")
	public String register(@ModelAttribute MyUser myUser, Model model) {
		return userService.register(myUser);
	}
	@PostMapping("/login")
	public String login(@ModelAttribute MyUser myUser, Model model, HttpSession session) {
		return userService.login(myUser, model, session);
	}
}
