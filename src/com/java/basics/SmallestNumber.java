package com.java.codegnan;
import java.util.Scanner;
public class SmallestNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int a[]=new int[5];
		for(int i=0;i<a.length;i++)
		{
			a[i]=sc.nextInt();
		}
		int small=a[0];
		for(int j=0;j<a.length;j++)
		{
			if(small>a[j])
			{
				small=a[j];
			}
		}
		System.out.println(small);

	}

}
