package com.java.codegnan;
import java.util.Scanner;
public class ArrangeValuesInSortedArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int [] a=new int[10];
		int i,j,temp;
		for(i=0;i<a.length;i++) 
		{
			a[i]=sc.nextInt();
		}
		for(i=0;i<a.length;i++)
		{
			for(j=0;j<i;j++)
			{
				if(a[i]<a[j])
				{
					temp=a[i];
					a[i]=a[j];
					a[j]=temp;
				} 
			}
			
		}
		System.out.println("Sorted order is : ");
		for( i=0;i<a.length;i++)
		{
			System.out.println(a[i]);
		}
		
	}

}
