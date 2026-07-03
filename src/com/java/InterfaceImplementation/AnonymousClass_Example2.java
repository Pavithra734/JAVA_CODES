package com.java.InterfaceImplementation;

public class AnonymousClass_Example2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Shape s1=new Shape()
		{
			@Override
			public void area()
			{
				int res=len*bre;
				System.out.println("The res value is "+res);
			}
		};
		s1.area();			

	}

}
