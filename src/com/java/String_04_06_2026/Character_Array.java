package com.java.String_04_06_2026;

public class Character_Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		char []str1= {'c','o','d','e','g','n','a','n'};
		String str2="Codegnan";
		
		//if(str1==str2) Character array and string are not same in java
		
		String str3=str1.toString();//Converting Character array to String
		
		char []str4=str2.toCharArray();//Converting string to character array
		
		System.out.println(str1);
		System.out.println(str2);
		System.out.println(str3);
		System.out.println(str4);
		/*
		 * 
		 *
		@Override
		public String toString()
		{
			return str3;
		}
		*/
		
		if(str1==str4)
			System.out.println("Equal");
		
		if(str2==str3)
			System.out.println("Equal");
	}

}
