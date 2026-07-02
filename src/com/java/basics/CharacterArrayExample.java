package com.java.codegnan;

public class CharacterArrayExample {

	public static void main(String[] args) {

		int i;
		int vowels = 0;
		int consonants = 0;

		char[] str = {'a','b','c','d','e'};

		// Print all characters
		for(i = 0; i < str.length; i++)
		{
			System.out.println(str[i]);
		}

		// Count vowels and consonants
		for(i = 0; i < str.length; i++)
		{
			if(str[i]=='a' || str[i]=='e' || str[i]=='i' || str[i]=='o' || str[i]=='u')
			{
				vowels++;
			}
			else
			{
				consonants++;
			}
		}

		// Print counts
		System.out.println("Vowels count is : " + vowels);
		System.out.println("Consonants count is : " + consonants);
	}
}