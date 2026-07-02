package com.java.exam;

public class Student extends Person {
	protected int stuid;
	protected String branch;
	Student(int stuid,String branch)
	{
		super();
		this.stuid=stuid;
		this.branch=branch;
	}
	public void display()
	{
		System.out.println("Name is :"+name);
		System.out.println("Age is : "+age);
		System.out.println("Student id is : "+stuid);
		System.out.println("Branch is : "+branch);
	}

}
