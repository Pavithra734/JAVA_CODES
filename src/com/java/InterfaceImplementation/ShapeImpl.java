package com.java.InterfaceImplementation;

public class ShapeImpl //OUTER CLASS
{
	class InterfaceImpl implements Shape	//INNER CLASS
	{
		@Override
		public void area() {
			// TODO Auto-generated method stub
			int res=len*bre;
			System.out.println("The value of res is "+res);		
		}
	}

}
