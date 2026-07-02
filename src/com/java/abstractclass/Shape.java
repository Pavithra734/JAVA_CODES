package com.java.abstractclass;

public abstract class Shape {
	protected int len,bre;
	Shape()
	{
		len=10;
		bre=20;
		System.out.println("Statement from Super Class Shape");
	}
	
	void displayValues()
	{
		System.out.println("The value of len is "+len);
		System.out.println("The value of bre is "+bre);
	}
	abstract void area();
	abstract void perimeter();

}
