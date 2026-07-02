package com.java.iostream;

import java.io.FileInputStream;

public class FileInputDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try
		{
			FileInputStream fis=new FileInputStream("src/a1.txt");
			int n;
			while((n=fis.read())!=-1)
			{
				//System.out.println(n);
				System.out.print((char)n);
			}
			fis.close();
		}
		catch(Exception e)
		{
			//System.out.println("Exception raised");
			e.printStackTrace();
		}

	}

}
