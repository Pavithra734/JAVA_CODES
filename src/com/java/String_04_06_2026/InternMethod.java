package com.java.String_04_06_2026;

public class InternMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str1=new String("Codegnan");//Heap area
		String str2="CODEGNAN"; //String constant pool
		String str3=str1.intern();// heap area ---> String constant pool
		if(str2==str3)
		{
			System.out.println("Equal");
		}
		else
			System.out.println("Not Equal");
		System.out.println(str1.charAt(4));
		System.out.println(str1.indexOf('n'));
		System.out.println(str1.lastIndexOf('n'));
		System.out.println(str1.codePointAt(4));
		System.out.println("Compare to "+str1.compareTo(str2));
		System.out.println("Compare to ignore case "+str1.compareToIgnoreCase(str2));
		System.out.println(str1.length());
		System.out.println(str1.replace('e', 'p'));
		System.out.println(str1.subSequence(2, 5));
		
		String str4=String.valueOf(1000);
		System.out.println(str4);
		
		String fruits= "apple,orange,pineapple,mango";
		String []str=fruits.split(",");
		for(String str12:str)
		{
			System.out.println(str12);
		}
		

	}

}
