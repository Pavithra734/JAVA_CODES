package com.java.NestedTryCatch;

public class Throw_Demo {
	
	int a,b;
	Throw_Demo()
	{
		a=10;
		b=20;
		System.out.println("This is throw example");
	}
	
	void display()
	{
		System.out.println("The value of a is "+a);
		System.out.println("The value of b is "+b);
		throw new NullPointerException();
	}

	

}
