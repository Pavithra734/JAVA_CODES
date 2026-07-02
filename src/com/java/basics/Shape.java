package com.java.basics;

public class Shape {
	private int side;
	
	public Shape()
	{
		side=100;
		System.out.println("This is a Shape Constructor");
	}
	
	void area()
	{
		int res=side*side;
		System.out.println("The area of Square is "+res);
	}
	
	int area(int len,int bre)
	{
		int res=len*bre;
		return res;
	}
	
	void area(float radius)
	{
		float res=3.14f*radius*radius;
		System.out.println("The area of circle is "+res);
	}
	
}
