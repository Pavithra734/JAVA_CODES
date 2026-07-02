package com.java.tryCatch;
import java.util.Scanner;
public class ArrayIndexOut {
	void retriveValues()
	{
		Scanner sc=new Scanner(System.in);
		try
		{
			int arr[]= {1,2,3,4,5};
			arr[100]=45;
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}

}
