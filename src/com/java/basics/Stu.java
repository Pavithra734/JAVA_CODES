package com.java.basics;
import java.util.Scanner;
public class Stu {
	private int stuno;
	private String stuname;
	private float m1,m2,m3;
	
	
	public Stu()
	{
		stuno=100;
		stuname="Pavithra";
		m1=80;
		m2=90;
		m3=85;
	}
	
	public Stu(int stuno,String stuname,float m1,float m2,float m3)
	{
		this.stuno=stuno;
		this.stuname=stuname;
		this.m1=m1;
		this.m2=m2;
		this.m3=m3;
	}
	
	void display()
	{
		System.out.println("Student number is "+stuno);
		System.out.println("Student name is "+stuname);
		System.out.println("Student marks is "+m1+","+m2+","+m3);
	}
	void result()
	{
		if(m1>35 && m2>35 && m3>35)
		{
			System.out.println("Pass");
		}
		else
		{
			System.out.println("Fail");
		}
	}
}
