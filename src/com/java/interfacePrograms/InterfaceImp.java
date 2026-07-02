package com.java.interfacePrograms;

public class InterfaceImp implements Shape {

	@Override
	public void area() {
		// TODO Auto-generated method stub
		System.out.println("Area is : "+(len*bre));
	}

	@Override
	public void perimeter() {
		// TODO Auto-generated method stub
		System.out.println("Perimeter is : "+(2*(len+bre)));
	}

}
