package com.java.iostream;

import java.io.FileReader;


public class FileReaderDemo {

	public static void main(String[] args) {
		try
		{
			FileReader fr=new FileReader("src/xyz.txt");
			
			
			int n;
			while((n=fr.read())!=-1)
			{
				System.out.print((char)n);
				
				//System.out.println(n);
			}
			fr.close();
		}
		catch(Exception e)
		{
			System.out.println(e);
		}

	}

}
