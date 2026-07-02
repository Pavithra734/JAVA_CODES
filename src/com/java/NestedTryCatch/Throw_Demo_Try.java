package com.java.NestedTryCatch;

public class Throw_Demo_Try {

	
		int a,b;
		Throw_Demo_Try()
		{
			a=10;
			b=20;
			System.out.println("This is throw example");
		}
		
		void display()
		{
			System.out.println("The value of a is "+a);
			System.out.println("The value of b is "+b);
			try
			{
				throw new NullPointerException();
			}
			catch(Exception e)
			{
				System.out.println("Exception raises");
			}	
		}

		

	

}
