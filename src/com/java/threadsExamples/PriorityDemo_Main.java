package com.java.threadsExamples;

public class PriorityDemo_Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PriorityDemo p1=new PriorityDemo();
		PriorityDemo p2=new PriorityDemo();
		
		p1.setName("Thread 1");
		p2.setName("Thread 2");
		
		p1.setPriority(1);
		
		p2.setPriority(10);
		
		p1.start();
		p2.start();

	}

}
