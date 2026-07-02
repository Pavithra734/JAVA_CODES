package com.java.multipleinheritance;


public class Shape {
	protected int len,bre,side;
	protected float radius;
	
	Shape()
	{
		len=10;
		bre=20;
		side=30;
		radius=5;
		System.out.println("This is the SUPER CLASS Constructor");
	}
	
	void ShapeDisplay()
	{
		System.out.println("The value of len is : "+len);
		System.out.println("The value of bre is : "+bre);
		System.out.println("The value of side is : "+side);
		System.out.println("The value of radius is : "+radius);
	}

}
