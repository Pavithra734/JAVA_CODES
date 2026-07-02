package com.java.codegnan;

public class ArrayDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]	= {1,3,4,32,33,76};
		int sum =0;
		
		for(int i=0;i<a.length;i++)//for normal     i<6
		//for(int i=a.length-1;i>=0;i--)//for reverse order  i=5
		{
			System.out.println(a[i]);
			
			sum +=a[i];
		
		}
		System.out.println("Sum is : "+sum);
		for(int j:a)
		{
			System.out.println(j);
		}
	}

}
