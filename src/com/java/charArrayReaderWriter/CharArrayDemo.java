package com.java.charArrayReaderWriter;

import java.io.CharArrayReader;
import java.io.CharArrayWriter;
import java.io.IOException;

public class CharArrayDemo {

	public static void main(String[] args) throws IOException {
		
		char str[]= {'a','b','c','d','e','f'};
		CharArrayReader ch1=new CharArrayReader(str);
		CharArrayWriter cw=new CharArrayWriter();
		int n;
		while((n=ch1.read())!=-1)
		{                                                                                                                          
			System.out.println((char)n);
			cw.write(n);
		}
		System.out.println(cw);

	}

}
