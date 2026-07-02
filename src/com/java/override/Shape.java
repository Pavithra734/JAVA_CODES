package com.java.override;

public class Shape {
	int len,bre;
	Shape()
	{
		len=100;
		bre=200;
		System.out.println("This a SUPER CLASS Constructor");
	}
	void area()//over ridden method
	{
		System.out.println("Area method from Super class");
	}

}
