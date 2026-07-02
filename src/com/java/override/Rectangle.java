package com.java.override;

public class Rectangle extends Shape {
	Rectangle()
	{
		System.out.println("This is a SUB CLASS Constructor");
	}
	
	void area()//overriding method
	{
		super.area();
		int res=len*bre;
		System.out.println("The area is "+res);
	}

}
