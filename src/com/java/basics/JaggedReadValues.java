package com.java.codegnan;

import java.util.Scanner;

public class JaggedReadValues {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int [][]num=new int[3][];
		
		num[0]=new int[3];
		num[1]=new int[2];
		num[2]=new int[3];
		int i,j;
		
		for(i=0;i<num.length;i++)
		{
			for(j=0;j<num[i].length;j++)
			{
				System.out.println("Enter the values of an Array ");
				System.out.println("num["+i+"]["+j+"]=");
				num[i][j]=sc.nextInt();
				
			}
		}
		
		for(i=0;i<num.length;i++)
		{
			for(j=0;j<num[i].length;j++)
			{
				System.out.println("num["+i+"]["+j+"]="+num[i][j]);
			}
		}
	}	
}
