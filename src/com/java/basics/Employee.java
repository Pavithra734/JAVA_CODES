package com.java.basics;

public class Employee {
	int empId;
	public int getEmpId() {
		return empId;
	}
	public void setEmpId(int empId) {
		this.empId = empId;
	}
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public int getEmpSalary() {
		return empSalary;
	}
	public void setEmpSalary(int empSalary) {
		this.empSalary = empSalary;
	}
	String empName;
	int empSalary;
	
	public void calculateSalary()
	{
		if(empSalary>20000)
			System.out.println("Manager");
		else if(empSalary<20000 && empSalary>10000)
			System.out.println("Assistant Manager");
		else
			System.out.println("Clerk");
	}
	
}
