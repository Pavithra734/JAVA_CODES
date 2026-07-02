package com.java.basics;

public class Dept {
	private int dno;
	private String dname;
	private int eno;
	
	public Dept()
	{
		System.out.println("Constructor with zero parameters");
		
	}
	
	public Dept(int dno)
	{
		this.dno=dno;
		System.out.println("Constructor with 1 parameter");
		System.out.println("Dept Number is "+dno);
	}
	
	public Dept(int dno, String dname)
	{
		System.out.println("Constructor with 2 parameters");
		this.dno=dno;
		this.dname=dname;
		System.out.println("Dept Number is "+dno);
		System.out.println("Department Name is "+dname);
	}
	
	public Dept(int dno,String dname,int eno)
	{
		this.dno=dno;
		this.dname=dname;
		this.eno=eno;
		System.out.println("Constructor with 3 parameters");
		System.out.println("Dept Number is "+dno);
		System.out.println("Department Name is "+dname);
		System.out.println("Employee Number is "+eno);
		
	}
	
	
}
