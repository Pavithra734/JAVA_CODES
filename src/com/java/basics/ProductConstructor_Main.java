package com.java.basics;

public class ProductConstructor_Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*
		 * ProductConstructor p1=new ProductConstructor();
		 
		System.out.println(p1.getPid());
		System.out.println(p1.getPname());
		System.out.println(p1.getPrice());
		*/
		
		ProductConstructor p2=new ProductConstructor(101,"AVI REDDY", 240.9f); 
		System.out.println(p2.getPid());
		System.out.println(p2.getPname());
		System.out.println(p2.getPrice());
		
		ProductConstructor p3=new ProductConstructor(p2); //Calling copy constructor
		
	

	}

}
