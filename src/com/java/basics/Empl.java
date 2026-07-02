package com.java.basics;

public class Empl {

	private int empno;
	private float empsal;
	
	public Empl(int empno,float empsal)
	{
		this.empno=empno;
		this.empsal=empsal;
		System.out.println("Employee number is "+empno);
		System.out.println("Salary of Employee is :"+empsal);	
	}
	
	void calculateSalary()
	{
		float ta,da;
		if(empsal>20000)
		{
			ta=(empsal*(0.20f));
			da=(empsal*(0.15f));
			empsal=empsal+ta+da;
			System.out.println("Employee ta is "+ta);
			System.out.println("Employee da is "+da);
			System.out.println("Salary of Employee after adding ta,da is :"+empsal);	
			
		}
		if(empsal>10000 && empsal<20000)
		{
			ta=(empsal*(0.15f));
			da=(empsal*(0.10f));
			empsal=empsal+ta+da;
			//System.out.println("Employee number is "+empno);
			System.out.println("Employee ta is "+ta);
			System.out.println("Employee da is "+da);
			System.out.println("Salary of Employee is after adding ta,da is :"+empsal);	
			
		}
		if(empsal<10000)
		{
			ta=(empsal*(0.10f));
			da=(empsal*(0.05f));
			empsal=empsal+ta+da;
			//System.out.println("Employee number is "+empno);
			System.out.println("Employee ta is "+ta);
			System.out.println("Employee da is "+da);
			System.out.println("Salary of Employee is after adding ta,da is :"+empsal);	
			
		}
		
	}
}
