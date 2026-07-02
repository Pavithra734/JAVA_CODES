package com.java.codegnan;
import java.util.Scanner;
public class CharArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i;
		int vowels=0;
		int consonants=0;
		char [] str= {'a','b','c','d','e'};
		for(i=0;i<str.length;i++)
		{
			System.out.println(str[i]);
		}
		for(i=0;i<str.length;i++)
		{
			
			switch(str[i])
			{
			case 'a':
			case 'e':
			case 'i':
			case 'o':
			case 'u':
			{
				vowels++;
				break;
			}
			default:
			{
				consonants++;
				break;
			}
			}
			
		}
		System.out.println("Vowels: "+vowels);
		System.out.println("Consonants : "+consonants);
		
	}

}
