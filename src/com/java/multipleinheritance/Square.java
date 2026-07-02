package com.java.multipleinheritance;

public class Square extends Shape {
	Square()
	{
		System.out.println("This is a SQUARE CLASS COnstructor");
	}
	void squareArea()
	{
		int a=side*side;
		System.out.println("Area of Square is "+a);
	}
}
