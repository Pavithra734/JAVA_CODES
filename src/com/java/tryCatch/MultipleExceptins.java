package com.java.tryCatch;
import java.util.Scanner;
public class MultipleExceptins {
	void retrive()
	{
		Scanner sc=new Scanner(System.in);
		try
		{
			int a=sc.nextInt();
			int b=sc.nextInt();
			int res=a/b;
			System.out.println("The value of res is : "+res);
			
			int arr[]= {1,2,3,4,5};
			//arr[100]=120;
			
			Integer i=null;
			Integer i3=i+100;
					
		}
		/*
		 * if we write it in the first then next exception will throw error
		 * as the exception was already caught
		catch(Exception e)
		{
			System.out.println("Exception raises");
		}
		*/
		catch(ArithmeticException e)
		{
			e.printStackTrace();
			
		}
		catch(NullPointerException e)
		{
			System.out.println("Null Pointer Exception raises");
		}
		catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println("Array Index Out of Bounds Exception");
		}
		/*
		 *We write this at last only  wherever we don't know the name of exception
		 *apart from the existing one
		 *
		catch(Exception e)
		{
			System.out.println("Exception raises");
		}
		*/
	}

}
