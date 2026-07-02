package com.java.NestedTryCatch;
import java.util.Scanner;
public class FinallyBlock {
	Scanner sc=new Scanner(System.in);
	public void display()
	{
		try
		{
			int a=sc.nextInt();
			int b=sc.nextInt();
			int res=a/b;
			System.exit(a);
			System.out.println("The value of res is  "+res);
		}
		/*catch(ArithmeticException e)
		{
			//e.printStackTrace();
			System.out.println("Arithmetic Exception raises");
		}*/
		finally
		{
			System.out.println("This is a finally block statement");
		}
	}

}
