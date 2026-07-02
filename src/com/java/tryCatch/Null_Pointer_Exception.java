package com.java.tryCatch;

public class Null_Pointer_Exception {
	void retrive()
	{
		try
		{
			Integer i=null;
			Integer i2=i+i;
			//int i2=i+i;
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}

}
