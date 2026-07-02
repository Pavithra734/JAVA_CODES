package com.java.inheritance;

public class Shape {
	int len,bre;
	Shape()
	{
		len=10;
		bre=20;
		System.out.println("This is a shape class non parameterized constructor ");
	}
	Shape(int l,int b)
	 
	{
		len=l;
		bre=b;
		System.out.println("This is super class parameterized constructor");
		System.out.println("The value of len is "+len+" bre is "+bre);
	}
	void displayValues()
	{
		System.out.println("The value of len is "+len+" bre is "+bre);
	}

}
