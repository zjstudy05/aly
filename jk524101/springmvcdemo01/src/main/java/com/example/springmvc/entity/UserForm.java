package com.example.springmvc.entity;
import lombok.Data;
/**
 * 使用@Data注解实体属性无需Setter和Getter方法，需要给Eclipse安装lombok插件
*/
@Data
public class UserForm {
	private String uname;//与请求参数名称相同
	private String upass;
	private String reupass;
}
