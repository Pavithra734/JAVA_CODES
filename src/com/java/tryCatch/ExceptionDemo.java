package com.java.tryCatch;
import java.util.Scanner;
public class ExceptionDemo {
	void retriveValues()
	{
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		
		try
		{
			int res=a/b;
			System.out.println("The value of res is "+res);
			
		}
		catch(Exception e) //e is the object which consists name of the exception & type of the exception
		{
			System.out.println(e);//Name of the exception
			System.out.println(e.getMessage());//Reason of the exception
			e.printStackTrace();//It gives the complete info of the error
			System.out.println("Exception raises");
			
		}
		System.out.println("After exception raise");
	}	
}
