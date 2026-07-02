package com.java.basics;
//esi, pf, professinal tax
//calculate tax
import java.util.Scanner;
public class Emp {
	//name,num,sal
	private int empId;
	private String name;
	private int salary;
	Emp()
	{
		System.out.println("Statement from Constructor");
	}
	void readValues()
	{
		Scanner sc=new Scanner(System.in);
		empId=sc.nextInt();
		name=sc.next();
		salary=sc.nextInt()
;	}
	
	void calculateSalary()
	{
		int sal=salary;
		System.out.println("Id is "+empId);
		System.out.println("Name is "+name);
		System.out.println("Salary is "+salary);
		System.out.println("Salary with out argumnets "+sal);
	}
	
	
	void calculateSalary(int esi,int pf)
	{
		int sal=salary-(esi+pf);
		System.out.println("Id is "+empId);
		System.out.println("Name is "+name);
		System.out.println("Salary is "+salary);
		System.out.println("Salary using two arguments "+sal);
	}
	
	void calculateSalary(int esi,int pf,int proffTax)
	{
		int sal=salary-(esi+pf+proffTax);
		System.out.println("Id is "+empId);
		System.out.println("Name is "+name);
		System.out.println("Salary is "+salary);
		System.out.println("salary using three arguments "+sal);
	}
	
	void calculateTax()
	{
		
	}
	
}
