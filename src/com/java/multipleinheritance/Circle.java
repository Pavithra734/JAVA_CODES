package com.java.multipleinheritance;

public class Circle extends Shape {
	Circle()
	{
		
		System.out.println("This is CIRCLE Sub class Constructor");
	}
	void circleArea()
	{
		float a=3.14f*radius*radius;
		System.out.println("Area of circle is "+a);
	}

}
