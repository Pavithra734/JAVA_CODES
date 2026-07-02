package com.java.basics;

public class Department {
	private int dId;
	public int getdId() {
		return dId;
	}
	public String getdName() {
		return dName;
	}
	private String dName;
	
	public Department()
	{
		dId=100;
		dName="AVI";
		System.out.println("Details from non-parameterized");
	}
	
	public Department(int dId, String dName) {
		
		this.dId = dId;
		this.dName = dName;
		System.out.println("Details from parameterized");
	}
	
	public Department(Department d)
	{
		dId=d.dId;
		dName=d.dName;
		System.out.println("Details from Copy Constructor");
	}
	
}
