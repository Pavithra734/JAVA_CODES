package com.java.iostream;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.BufferedWriter;

public class FileWriterDemo {

	public static void main(String[] args) {
		try
		{
			FileReader fr=new FileReader("src/xyz.txt");
			BufferedReader br=new BufferedReader(fr);
			FileWriter fw=new FileWriter("src/xyz22.txt");
			BufferedWriter bw=new BufferedWriter(fw);							
			int n;
			long t1=System.currentTimeMillis();
			System.out.println("t1 : "+t1);
			while((n=br.read())!=-1)
			{
				//System.out.print((char)n);
				bw.write(n);	
			}
			long t2=System.currentTimeMillis();
			System.out.println("t2 : "+t2);
			System.out.println("Difference between t1 and t2 :"+(t2-t1));
			fr.close();
			fw.close();
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
}
