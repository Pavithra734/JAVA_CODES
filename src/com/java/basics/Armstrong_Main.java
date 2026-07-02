package com.java.basics;
import java.util.Scanner;
public class Armstrong_Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		Armstrong a=new Armstrong();
		int arm=n;
		int sum1=a.armFun(n);
		if(sum1==arm)
		{
			System.out.println("Armstrong number");
		}
		else
		{
			System.out.println("Not armstrong number");
		}
		
	}

}
