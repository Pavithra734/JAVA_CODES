package com.java.wrapper_06_06_2026;

public class FloatWrapperClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		float f1=100.23f;
		float f2=234.900f;
		Float obj1=new Float(f1);
		Float obj2=new Float(f2);
		
		System.out.println(obj1);
		System.out.println(obj2);
		
		System.out.println(Float.NEGATIVE_INFINITY);
		System.out.println(Float.POSITIVE_INFINITY);
		
		//Now we are using this without the new keyword that is called as the literals
		
		/*
		 * Float obj3=123.43f;
		 * Float obj4=1145.42f;
		 * System.out.println(obj3);
		 * System.out.println(obj4);
		 * 
		 */
	}

}
