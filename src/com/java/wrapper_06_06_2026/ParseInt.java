package com.java.wrapper_06_06_2026;

public class ParseInt {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Integer a1=100;
		String str="100";
		
		int num1=Integer.parseInt(str);
		
		System.out.println(num1);
		String str2=a1.toString();
		System.out.println(str2);
		
		System.out.println("Binary "+Integer.toBinaryString(num1));
		
		System.out.println(Integer.toOctalString(num1));
		System.out.println(Integer.toHexString(num1));
	}

}
