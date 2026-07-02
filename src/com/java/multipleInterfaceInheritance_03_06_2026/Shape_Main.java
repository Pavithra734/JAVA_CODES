package com.java.multipleInterfaceInheritance_03_06_2026;

public class Shape_Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Shape s=new Shape();
		s.areaR();
		s.areaS();
		s.display();
		s.perimeter();
		
		Rectangle r;
		r=new Shape();
		r.areaR();
		//r.display(); 
		/*
		 * it throws error because display() method is there in the 
		 * Shape class.
		 * But r is the reference variable to the Rectangle, 
		 */
		
				

	}

}
