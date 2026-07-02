package com.java.Serialization_Deserialization;
import java.util.Scanner;
import java.io.Serializable;

public class Employee implements Serializable{
	
	private int eno;
	private float esal;
	transient String ename;
	
	Employee(int eno,float esal,String ename)
	{
		this.eno=eno;
		this.esal=esal;
		this.ename=ename;
	}
	
	static Employee getValues()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the value of Eno");
		int eno=sc.nextInt();
		System.out.println("Enter the value of Ename");
		String ename=sc.next();
		System.out.println("Enter the value of Esal");
		float esal=sc.nextFloat();
		
		Employee e1=new Employee(eno,esal,ename);
		return e1;
		
	}

	@Override
	public String toString() {
		return "Employee [eno=" + eno + ", esal=" + esal + ", ename=" + ename + "]";
	}

}
