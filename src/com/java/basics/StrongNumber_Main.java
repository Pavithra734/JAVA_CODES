package com.java.basics;
import java.util.Scanner;
public class StrongNumber_Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		StrongNumber s=new StrongNumber();
		int sn=n;
		int sum1=s.strFun(n);
		if(sn==sum1)
		{
			System.out.println("Strong Number");
		}
		else
		{
			System.out.println("Not a Strong Number");
		}

	}

}
