package com.java.basics;

public class Department_Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Department d1=new Department();
		System.out.println(d1.getdId());
		System.out.println(d1.getdName());
		
		Department d2=new Department(102,"Pavithra");
		
		Department d3=new Department(d2);
	}

}
