package com.java.collectionFramework;

import com.java.collectionFramework.OuterClass.InnerClass;

public class OuterClass_Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		OuterClass o1=new OuterClass();
		o1.display();//Calling outer class method
		
		InnerClass li=new OuterClass().new InnerClass();
		/*
		 * OuterClass.InnerClass ic1=o1.new InnerClass();
		 * This is the another method for creating object to the inner class
		 */
		li.showValues();//Calling the inner class method

	}

}
