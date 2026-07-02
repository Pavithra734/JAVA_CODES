package com.java.inheritance;

class Rectangle extends Shape{
	
	Rectangle()
	{
		System.out.println("Statement from sub class Constructor");
	}
	public Rectangle(int l,int b)
	{
		super(60,70);
		len=l;
		bre=b;
		System.out.println("This is child class parameterized constructor");
	}
	void area()
	{
		int res=len*bre;
		System.out.println("The area is "+res);
	}
	
}


