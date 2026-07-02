package com.java.multipleInterfaceInheritance_03_06_2026;

public class Shape implements Rectangle, Square {
	Shape()
	{
		System.out.println("This is sub class Constructor");
	}
	@Override
	public void areaS()
	{
		int r=side*side;
		System.out.println("Area of Square is : "+r);
	}
	@Override
	public void areaR()
	{
		int r=len*bre;
		System.out.println("Area of Rectangle is : "+r);
		
	}
	public void display()
	{
		System.out.println("Areas of Square, Rectangle");
	}
	@Override
	public void perimeter()
	{
		Rectangle.super.perimeter();
		Square.super.perimeter();
	}
	

}
