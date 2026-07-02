package com.java.multipleinheritance;

public class Rectangle extends Shape {
	Rectangle()
	{
		System.out.println("This is RECTANGLE CLASS Constructor");
	}
	void rectangleArea()
	{
		int a=len*bre;
		System.out.println("Area of Rectangle is : "+a);
	}

}
