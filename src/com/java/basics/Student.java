package com.java.basics;

public class Student {
	private int stuid;
	public int getStuid() {
		return stuid;
	}
	public void setStuid(int stuid) {
		this.stuid = stuid;
	}
	public String getStuname() {
		return stuname;
	}
	public void setStuname(String stuname) {
		this.stuname = stuname;
	}
	public int getStumarks() {
		return stumarks;
	}
	public void setStumarks(int stumarks) {
		this.stumarks = stumarks;
	}
	private String stuname;
	private int stumarks;
	
	public void result()
	{
		if(stumarks>35)
			System.out.println("PASS");
		else
			System.out.println("FAIL");
	}
}
