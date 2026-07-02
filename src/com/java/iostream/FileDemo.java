package com.java.iostream;

import java.io.File;

public class FileDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		File f1=new File("abc.txt");
		System.out.println(f1.exists());
		try
		{
			System.out.println(f1.createNewFile());
		}
		catch(Exception e)
		{
			
		}
		System.out.println(f1.exists());
		System.out.println(f1.isFile());
		System.out.println(f1.isDirectory());

	}

}
