package com.example.spring.demo;

public class Grade {
	private int year;
	private String remark;
	
	public Grade(int year, String remark) {
		this.year = year; 
		this.remark = remark; 
	}

	@Override
	public String toString() {
		return "Grade [year=" + year + ", remark=" + remark + "]";
	}	
}
