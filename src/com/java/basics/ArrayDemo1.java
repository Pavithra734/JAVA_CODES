package com.java.codegnan;

import java.util.Scanner;

public class ArrayDemo1 {
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		//int n;
		int a[]=new int[5];
		System.out.println("Size of array is: ");
		//n=sc.nextInt();
		
		for(int i=0;i<a.length;i++)
		{
			System.out.println("Enter the value of a["+i+"]=");
			a[i]=sc.nextInt();
		}
	}
	
}
