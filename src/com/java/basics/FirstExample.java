package com.java.basics;
import java.util.Scanner;
public class FirstExample {
	
	int num1,num2;//instance variable 

	public int getNum1() {
		return num1;
	}

	public void setNum1(int num1) {
		this.num1 = num1;
	}

	public int getNum2() {
		return num2;
	}

	public void setNum2(int num2) {
		this.num2 = num2;
	}
	
	public void addition()
	{
		int result=num1+num2;
		System.out.println(result);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FirstExample sc=new FirstExample();
		sc.setNum1(50);
		sc.setNum2(40);
		System.out.println(sc.getNum1());
		System.out.println(sc.getNum2());
		sc.addition();
		
		FirstExample sc2=new FirstExample();
		sc2.setNum1(30);
		sc2.setNum2(70);
		System.out.println(sc2.getNum1());
		System.out.println(sc2.getNum2());
		sc2.addition();
		
	
	}

}
