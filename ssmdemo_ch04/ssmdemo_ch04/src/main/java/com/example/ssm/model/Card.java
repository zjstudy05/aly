package com.example.ssm.model;

import lombok.Data;

/**
 * 名片实体
 */
@Data
public class Card {
	/** 主键 */
	private int id;
	/** 姓名 */
	private String name;
	/** 电话号码 */
	private String telephone;
	/** 电子邮箱 */
	private String email;
	/** 单位 */
	private String company;
	/** 职位 */
	private String post;
	/** 地址 */
	private String address;
	/** 照片文件名（存放于 static/images 下） */
	private String logoName;
}
