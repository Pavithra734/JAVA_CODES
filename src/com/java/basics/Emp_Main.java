package com.java.basics;

public class Emp_Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
				
		
		Emp e=new Emp();
		
		e.readValues();
		e.calculateSalary();
		e.calculateSalary(3000,5000);
		e.calculateSalary(2000, 4000, 3000);
	}

}
