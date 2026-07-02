package com.java.codegnan;
import java.util.Scanner;

public class SecondBiggest
{
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int a[]=new int[5];
		
		for(int i=0;i<a.length;i++)
		{
			a[i]=sc.nextInt();
			
		}
		int max=a[0];
		int max2=a[0];
		for(int i=0;i<a.length;i++)
		{
			if (a[i]>max)
			{
				max=a[i];
			}
			
			
		}
		for(int j=0;j<a.length;j++)
		{
			if (a[j]>max2 && max>a[j])
			{
				max2=a[j];
			}
			
			
		}
		System.out.println(max2);

	}

}
