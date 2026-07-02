package com.java.finalKeyWord;

public final class FinalDemo {
	private int num1,num2;
	FinalDemo()
	{
		num1=100;
		num2=200;
	}
	
	void dispaly()
	{
		System.out.println("The value of num1 is "+num1);
		System.out.println("The value of num2 is "+num2);
	}
	final void addition()
	{
		int res=num1+num2;
		System.out.println("The aadition of two numbers is "+res);
	}

}
