package com.java.inheritance;

public class ParentClass extends GrandParent {
	
	protected String companyname;
	
	
	ParentClass()
	{
		companyname="Codegnan";
		System.out.println("This is a PARENT CLASS Constructor");
	}
	
	void displayValues()
	{
		System.out.println("The company Name is "+companyname);
		
	}
	
	

}
