package com.java.abstractclass;

public class Abstract_Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Abstract_SubClass a1=new Abstract_SubClass();
		/*
		 * AbstractDemo ad=new AbstractDemo();
		 * Can't create object for this.
		 */
		
		AbstractDemo ad;  //This is a reference variable  where ad=null
		
		//ad.displayValues(); // It throws the error
		ad=new Abstract_SubClass();
		ad.addition();
		a1.displayValues();
		a1.addition();
		

	}

}
