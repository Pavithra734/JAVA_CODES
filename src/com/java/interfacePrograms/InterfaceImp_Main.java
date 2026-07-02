package com.java.interfacePrograms;

public class InterfaceImp_Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		InterfaceImp i=new InterfaceImp();
		i.area();
		i.perimeter();
		
		Shape s1;  //reference of interface
		s1=new InterfaceImp();
		s1.area();
		s1.perimeter();
		

	}

}
