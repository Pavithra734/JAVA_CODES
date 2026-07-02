package com.java.String_04_06_2026;

public class StringBufferDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StringBuffer str=new StringBuffer();
		System.out.println("Capacity = "+str.capacity());
		System.out.println("Length = "+str.length());
		
		str.append("computereducation");
		System.out.println("Capacity after append "+ str.capacity());
		System.out.println("Length after append = "+str.length());

	}

}
