package com.java.basics;
import java.util.Scanner;
public class Palindrome_Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		Palindrome p=new Palindrome();
	
		int pali=n;
		int rev1=p.palindromeFunction(n);
		System.out.println(rev1);
		if(rev1==pali)
		{
			System.out.println("Palindrome");
		}
		else
		{
			System.out.println("Not palindrome");
		}
		
	}

}
