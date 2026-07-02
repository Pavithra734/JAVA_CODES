package com.java.inheritance;

public class ChildClass extends ParentClass{
	private String firstname;
	private String lastname;
	
	ChildClass()
	{
		firstname="Pavithra";
		lastname="Mekala";
		System.out.println("This is a child class constructor");
	}
	void display_Child()
	{
		System.out.println(age);
		System.out.println(name);
		System.out.println(companyname);
		System.out.println(firstname);
		System.out.println(lastname);
	}

}
