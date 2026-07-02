package com.java.InterfaceImplementation;

import com.java.InterfaceImplementation.ShapeImpl.InterfaceImpl;

public class ShapeImpl_Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ShapeImpl.InterfaceImpl li1=new ShapeImpl().new InterfaceImpl();
		li1.area();
				
		InterfaceImpl li=new ShapeImpl().new InterfaceImpl();
		li.area();//Calling inner class method
		

	}

}
