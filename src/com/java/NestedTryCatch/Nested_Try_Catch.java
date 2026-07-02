package com.java.NestedTryCatch;
import java.util.Scanner;
public class Nested_Try_Catch {
	Scanner sc=new Scanner(System.in);
	public void display()
	{
		try
		{
			int arr[]= {1,2,3,4};
			//arr[100]=256;
			try
			{
				int a=sc.nextInt();
				int b=sc.nextInt();
				int res=a/b;
				System.out.println("The value of res is  "+res);
			}
			catch(Exception e)
			{
				//e.printStackTrace();
				System.out.println("Arithmetic Exception raises");
			}
		}
		catch(Exception e)
		{
			System.out.println("Array Index Out Of Bounds Exception");
		}
			
	}
}
