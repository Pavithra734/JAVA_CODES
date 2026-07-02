package com.java.codegnan;
import java.util.Scanner;
public class Patterns {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		for(int i=5;i>=1;i--)
		{
			for(int j=i;j>=1;j--)
			
			{
				System.out.print(j);
				System.out.print(" ");
			}
			System.out.println();
		}
	}

}
