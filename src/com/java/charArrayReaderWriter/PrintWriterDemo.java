package com.java.charArrayReaderWriter;
import java.io.PrintStream;
import java.io.PrintWriter;
public class PrintWriterDemo {

	public static void main(String[] args) {
		
		PrintWriter pw=new PrintWriter(System.out,true);		
		boolean b1=false;
		int n=100;
		pw.println("Hello");
		pw.println(b1);
		pw.println(n);
		
		System.out.println();		
		
		PrintStream ps=new PrintStream(System.out,true);		
		boolean b2=false;
		int n1=100;
		ps.println("Hello");
		ps.println(b2);
		ps.println(n1);
	}
}
