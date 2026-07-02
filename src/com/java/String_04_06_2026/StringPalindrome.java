package com.java.String_04_06_2026;
import java.util.*;
public class StringPalindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String str=sc.next();
		//char ch[]=str.toCharArray();
		//System.out.println(ch);
		boolean isPalindrome=true;
		for (int i = 0; i < str.length() / 2; i++) 
		{
            if (str.charAt(i) != str.charAt(str.length() - 1 - i)) 
            {
                isPalindrome = false;
                break;
            }
        }
		if(isPalindrome==false)
		{
			System.out.println("Not Palindrome");
		}
		else
		{
			System.out.println("Palindrome");
		}
		
	}

}