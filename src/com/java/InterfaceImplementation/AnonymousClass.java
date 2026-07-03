package com.java.InterfaceImplementation;

public class AnonymousClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Rectanglr r1=new Rectanglr()
		{
			void display()
			{
				System.out.println("Method from anonymous class");
			}
			
		};
		r1.display();

	}

}
