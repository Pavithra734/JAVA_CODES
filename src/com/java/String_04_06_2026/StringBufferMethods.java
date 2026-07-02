package com.java.String_04_06_2026;

public class StringBufferMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StringBuffer str=new StringBuffer();
		str.append("Codegnan");
		System.out.println(str);
		str.append("IT Solutions");
		System.out.println(str);
		
		System.out.println(str.delete(9,11));
		
		System.out.println(str.deleteCharAt(5));
		
		str.insert(2, "degn");
		System.out.println(str);
		str.reverse();
		System.out.println(str);
		
		str.replace(0, 4, "Ing");
		System.out.println(str);
		str.setCharAt(0,'D');
		System.out.println(str);
		

	}

}
