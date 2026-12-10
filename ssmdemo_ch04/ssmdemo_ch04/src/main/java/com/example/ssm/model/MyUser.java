package com.example.ssm.model;

import lombok.Data;

@Data
@SuppressWarnings("all")
public class MyUser {
	private int id;
	private String uname;
	private String upwd;
	private String reupwd;
	private String code;
}
