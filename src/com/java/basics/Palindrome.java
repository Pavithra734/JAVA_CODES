package com.java.basics;

public class Palindrome {
	int rev=0;
	int palindromeFunction(int n)
	{
		int temp;
		if(n!=0)
		{
			temp=n%10;
			rev=rev*10+temp;
			return palindromeFunction(n/10);
		}
		else
		{
			return rev;
		}
		
	}

}
