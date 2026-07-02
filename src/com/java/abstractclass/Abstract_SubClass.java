package com.java.abstractclass;

public class Abstract_SubClass extends AbstractDemo {
	
	Abstract_SubClass()
	{
		System.out.println("Statement from Sub Class Constructor");
	}

	@Override
	void addition() {
		// TODO Auto-generated method stub
		int res=num1+num2;
		System.out.println(res);

	}

}
