package com.java.inheritance;

public class GrandParent {
	protected int age;
	protected String name;
	
	GrandParent()
	{
		age=80;
		name="Robin";
		System.out.println("Statement from the grand Parent class");
	}
	
	void displayGrandParent()
	{
		System.out.println("Age of GRAND PARENT is : "+age);
		System.out.println("Name of the GRAND PARENT is : "+name);
	}

}
