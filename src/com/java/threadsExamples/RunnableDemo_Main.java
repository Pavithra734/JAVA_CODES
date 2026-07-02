package com.java.threadsExamples;

public class RunnableDemo_Main {

	public static void main(String[] args) {
		RunnableDemo r=new RunnableDemo();
		
		Thread t=new Thread(r);
		t.start();
		
		Thread t2=new Thread(r);
		t2.start();

		

	}

}
