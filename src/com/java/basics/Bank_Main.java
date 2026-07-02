package com.java.basics;

public class Bank_Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bank.name="HDFC";
		
		Bank b=new Bank();
		/*
		System.out.println(b.getLoanNum());
		System.out.println(b.getLoanType());
		System.out.println(b.getIntrest());
		*/
		b.display();
		
		
		
		Bank b1=new Bank(1002,"Vehicle",30);
		/*
		System.out.println(b1.getLoanNum());
		System.out.println(b1.getLoanType());
		System.out.println(b1.getIntrest());
		*/
		b1.display();		
		

	}

}
