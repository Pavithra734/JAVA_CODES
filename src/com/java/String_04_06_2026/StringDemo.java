package com.java.String_04_06_2026;

public class StringDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str1="Codegnan";//It is stored in the string constant pool
		
		String str2=new String("Codegnan");//It is stored in the HEAP Area
		
		String str3="Codegnan";
		if(str1==str2)//It checks the object reference/address
		{
			System.out.println("Equal");
		}
		else
		{
			System.out.println("Not Equals");
		}
		if(str1.equals(str2))//It checks the values 
		{
			System.out.println("Equal");
		}
		else
		{
			System.out.println("Not Equals");
		}
		/*In string constant pool duplicate values are not allowed
		if(str1==str3)
		{
			System.out.println("Equal");
		}
		else
		{
			System.out.println("Not Equals");
		}
		*/

	}

}
