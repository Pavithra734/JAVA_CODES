package com.java.abstractclass;

public abstract class AbstractDemo {
	protected int num1,num2;
	AbstractDemo()	//constructor
	{
		num1=100;
		num2=200;
		System.out.println("Statement from Demo Super Class Constructor");
	}
	void displayValues() //concrete method
	{
		System.out.println("The value of num1 is : "+num1);
		System.out.println("The value of num2 is : "+num2);
	}
	
	abstract void addition();//abstract method
}
