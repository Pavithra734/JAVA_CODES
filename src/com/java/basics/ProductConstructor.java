package com.java.basics;

public class ProductConstructor {
	private int pid;         //instance variables
	public int getPid() {
		return pid;
	}

	public String getPname() {
		return pname;
	}

	public float getPrice() {
		return price;
	}

	private String pname;	//instance variables
	private float price;		//instance variables
	
	private ProductConstructor()	//Non-Parameterized Constructor
	{
		pid=100;
		pname="shirts";
		price=120.30f;
		System.out.println("Statement from non-parameterized");
	}
	
	public ProductConstructor(int pid, String pname, float price)		//parameterized constructor 
	{
		this(); //calling private constructor
		this.pid = pid;
		this.pname = pname;
		this.price = price;
		
		System.out.println("Statement from Parameterised Constructor");
	}
	
	/*
	 * when we want create the private constructor then we 
	 * don't need to create the object in the main method.
	 * 
	 * this() is written in the another constructor, that constructor object is
	 * enough for the private constructor.
	 */
	
	public ProductConstructor(ProductConstructor p) //p is reference object
	{
		pid = p.pid;
		pname = p.pname;
		price = p.price;
		
		System.out.println("Statement from Copy Constructor");
	}
	
	
	
		


}
