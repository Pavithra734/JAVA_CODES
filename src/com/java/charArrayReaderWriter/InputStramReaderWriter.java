package com.java.charArrayReaderWriter;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class InputStramReaderWriter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
			
		try
		{
			BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
			int a=Integer.parseInt(br.readLine());
			int b=Integer.parseInt(br.readLine());
			int res=a+b;
			System.out.println(res);
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		

	}

}
