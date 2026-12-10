package com.example.spring.demo;

public class Student {
	private int id;
	private String name;
	private Grade grade;	

	public Student(int id, String name, Grade grade) {
		super();
		this.id = id;
		this.name = name;
		this.grade = grade;
	}
	
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", grade=" + grade + "]";
	}	
}
