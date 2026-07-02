package com.java.codegnan;
import java.util.Scanner;
public class StringPalindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		char [] str= {'m','a','d','a','m'};
		char [] str2= null;
		int flag=0;
		int i,j;
		
		for(i=str.length-1,j=0;i>=0&& j<=str.length-1;i--,j++)
		{
			if(str[i]==str[j])
			{
				flag=1;
				continue;
			}
			else
			{
				flag=0;
				break;
			}
			
		}
		if(flag==1)
		{
			System.out.println("Given String is Palindrome");
		}
		else
		{
			System.out.println("Given String is not Palindrome");
		}
		
		
	}

}
