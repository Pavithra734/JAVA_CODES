package com.java.iostream;

import java.io.FileInputStream;
import java.io.FileOutputStream;

public class FileOutStreamDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try
		{
			FileInputStream fis=new FileInputStream("src/a1.txt");
			FileOutputStream fos=new FileOutputStream("src/a2.txt",true);
			int n;
			while((n=fis.read())!=-1)
			{
				//System.out.println(n);
				//System.out.print((char)n);
				fos.write(n);
			}
			fis.close();
			fos.close();
		}
		catch(Exception e)
		{
			//System.out.println("Exception raised");
			e.printStackTrace();
		}

	}

}
